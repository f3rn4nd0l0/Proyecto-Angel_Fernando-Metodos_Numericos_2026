package mx.edu.itses.aflda.metodosnumericos.service.impl;

import lombok.extern.slf4j.Slf4j;
import mx.edu.itses.aflda.metodosnumericos.dto.request.derivacion.Derivada;
import mx.edu.itses.aflda.metodosnumericos.dto.request.derivacion.DerivadaPunto;
import mx.edu.itses.aflda.metodosnumericos.dto.request.derivacion.DerivadaRespuesta;
import mx.edu.itses.aflda.metodosnumericos.service.Derivacion;
import mx.edu.itses.aflda.metodosnumericos.service.util.CoeficientesDerivada;

import org.matheclipse.core.eval.ExprEvaluator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// 42.9 Implementación[cite: 3]
@Slf4j
@Service
public class DerivacionImplementacion implements Derivacion {

    // Inyección del componente de coeficientes (Fase 42.4)
    @Autowired
    private CoeficientesDerivada coeficientesDerivada;

    @Override
    public DerivadaRespuesta calcularDerivada(Derivada request) {
        // 43.2 Paso 0: Inicialización de variables y lista de puntos.
        List<DerivadaPunto> puntos = new ArrayList<>();

        // 43.2 Paso 1: Consultar coeficientes.
        CoeficientesDerivada.FormulaDerivada formula = coeficientesDerivada.obtenerCoeficientes(
                request.getOrden(), request.getDireccion(), request.getExactitud());

        // 43.2 Paso 2: Manejo defensivo[cite: 3].
        if (formula == null) {
            throw new IllegalArgumentException("La combinación de Orden, Dirección y Exactitud no está soportada.");
        }

        ExprEvaluator evaluator = new ExprEvaluator();
        double numerador = 0.0;
        StringBuilder formulaTextoBuilder = new StringBuilder("(");

        // 43.2 Paso 3 y 4: Cálculo de puntos y combinación lineal[cite: 3].
        for (int i = 0; i < formula.getOffsets().length; i++) {
            int k = formula.getOffsets()[i];
            double coef = formula.getCoeficientes()[i];

            // a) y b) Cálculo de Xk y evaluación de F(x)[cite: 3].
            double xk = request.getXi() + (k * request.getH());
            String expresion = request.getFx().toLowerCase().replace("x", "(" + xk + ")");
            double fXk = evaluator.evalf(expresion);

            // c) Almacenamiento en DerivadaPunto[cite: 3].
            puntos.add(DerivadaPunto.builder().offset(k).xk(xk).fXk(fXk).build());

            // Acumulación del numerador[cite: 3].
            numerador += (coef * fXk);

            // 43.2 Paso 5: Construcción de la fórmula en texto[cite: 3].
            String signo = (coef > 0 && i > 0) ? "+" : "";
            String termOffset = (k == 0) ? "Xi" : (k > 0 ? "Xi+" + k : "Xi" + k);
            formulaTextoBuilder.append(String.format("%s%.0ff(%s)", signo, coef, termOffset));
        }

        // Extracción y cálculo del divisor dinámico (ej. "12*h" -> 12 * h^orden).
        double divisorValor = extraerDivisorNumerico(formula.getDivisor()) * Math.pow(request.getH(), request.getOrden());
        double resultado = numerador / divisorValor;
        formulaTextoBuilder.append(")/(").append(formula.getDivisor()).append(")");

        // 43.2 Paso 6: Cálculo del error relativo si hay ValorExacto[cite: 3].
        Double errorRelativo = null;
        if (request.getValorExacto() != null) {
            errorRelativo = Math.abs((request.getValorExacto() - resultado) / request.getValorExacto()) * 100;
        }

        // 43.2 Paso 7: Construcción y retorno de la respuesta[cite: 3].
        return DerivadaRespuesta.builder()
                .xi(request.getXi())
                .fx(request.getFx())
                .h(request.getH())
                .orden(request.getOrden())
                .direccion(request.getDireccion())
                .exactitud(request.getExactitud())
                .puntos(puntos)
                .formulaTexto(formulaTextoBuilder.toString())
                .resultado(resultado)
                .valorExacto(request.getValorExacto())
                .errorRelativo(errorRelativo)
                .build();
    }

    private double extraerDivisorNumerico(String divisorStr) {
        try {
            return Double.parseDouble(divisorStr.split("\\*")[0]);
        } catch (Exception e) {
            return 1.0;
        }
    }
}