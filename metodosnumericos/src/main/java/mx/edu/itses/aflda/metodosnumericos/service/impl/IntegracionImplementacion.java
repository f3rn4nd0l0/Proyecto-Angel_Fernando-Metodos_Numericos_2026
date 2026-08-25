package mx.edu.itses.aflda.metodosnumericos.service.impl;

import lombok.extern.slf4j.Slf4j;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.IntegracionDoble;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.IntegracionDobleFila;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.IntegracionDobleRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson13;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson13Iteracion;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson13Multiple;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson13MultipleRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson13Respuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson38;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson38Iteracion;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson38Respuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Trapecio;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.TrapecioIteracion;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.TrapecioRespuesta;
import mx.edu.itses.aflda.metodosnumericos.service.Integracion;

import org.matheclipse.core.eval.ExprEvaluator;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class IntegracionImplementacion implements Integracion {


    private Double calcularSolucionAnalitica(String fx, double a, double b) {
        try {
            ExprEvaluator evaluator = new ExprEvaluator();
            String fxNormalizado = fx.toLowerCase();
            String expresion = String.format(
                    "N(Integrate(%s, {x, %s, %s}))",
                    fxNormalizado, a, b
            );
            double resultado = evaluator.evalf(expresion);
            if (Double.isNaN(resultado) || Double.isInfinite(resultado)) {
                return null;
            }
            return resultado;
        } catch (Exception e) {
            log.warn("No fue posible calcular la solución analítica de forma simbólica para FX={}: {}", fx, e.getMessage());
            return null;
        }
    }

    @Override
    public TrapecioRespuesta trapecio(Trapecio request) {
        log.info("Ejecutando algoritmo del Método del Trapecio...");
        
        double a = request.getA();
        double b = request.getB();
        String fx = request.getFx();
        int n = request.getN();
        List<TrapecioIteracion> puntos = new ArrayList<>();
        
        ExprEvaluator evaluator = new ExprEvaluator();

        double h = (b - a) / n;

        for (int i = 0; i <= n; i++) {
            double xi = a + (i * h);
            
            String expresionEvaluada = fx.toLowerCase().replace("x", "(" + xi + ")");
            double fxi = evaluator.evalf(expresionEvaluada);
            
            puntos.add(TrapecioIteracion.builder()
                    .i(i)
                    .xi(xi)
                    .fxi(fxi)
                    .build());
        }

        double sumaIntermedios = 0;
        for (int i = 1; i < n; i++) {
            sumaIntermedios += puntos.get(i).getFxi();
        }
        
        double integralTrapecio = h * ((puntos.get(0).getFxi() + puntos.get(n).getFxi()) / 2.0 + sumaIntermedios);

        return TrapecioRespuesta.builder()
                .a(a)
                .b(b)
                .fx(fx)
                .n(n)
                .h(h)
                .puntos(puntos)
                .integralTrapecio(integralTrapecio)
                .build();
    }

    @Override
    public Simpson38Respuesta simpson38(Simpson38 request) {
        // Paso 0: Inicialización de variables
        double a = request.getA();
        double b = request.getB();
        String fx = request.getFx();
        List<Simpson38Iteracion> puntos = new ArrayList<>();
        
        ExprEvaluator evaluator = new ExprEvaluator();

        double h = (b - a) / 3.0;

        for (int i = 0; i <= 3; i++) {
            double xi = a + (i * h);
            
            String expresion = fx.toLowerCase().replace("x", "(" + xi + ")");
            double fxi = evaluator.evalf(expresion);
            
            puntos.add(Simpson38Iteracion.builder()
                    .i(i)
                    .xi(xi)
                    .fxi(fxi)
                    .build());
        }

        double fx0 = puntos.get(0).getFxi();
        double fx1 = puntos.get(1).getFxi();
        double fx2 = puntos.get(2).getFxi();
        double fx3 = puntos.get(3).getFxi();
        
        double integral = (b - a) * (fx0 + 3 * fx1 + 3 * fx2 + fx3) / 8.0;

        Double valorExacto = calcularSolucionAnalitica(fx, a, b);
        Double errorT = null;
        if (valorExacto != null && valorExacto != 0.0) {
            errorT = Math.abs((valorExacto - integral) / valorExacto) * 100.0;
        }

        return Simpson38Respuesta.builder()
                .a(a)
                .b(b)
                .fx(fx)
                .h(h)
                .puntos(puntos)
                .integral(integral)
                .valorExacto(valorExacto)
                .errorT(errorT)
                .build();
    }

    @Override
    public Simpson13Respuesta simpson13(Simpson13 request) {
        // Paso 0: Inicialización
        double a = request.getA();
        double b = request.getB();
        String fx = request.getFx();
        List<Simpson13Iteracion> puntos = new ArrayList<>();
        
        ExprEvaluator evaluator = new ExprEvaluator();

        double h = (b - a) / 2.0;

        for (int i = 0; i <= 2; i++) {
            double xi = a + (i * h);
            String expresion = fx.toLowerCase().replace("x", "(" + xi + ")");
            double fxi = evaluator.evalf(expresion);
            
            puntos.add(Simpson13Iteracion.builder()
                    .i(i).xi(xi).fxi(fxi)
                    .build());
        }

        double fx0 = puntos.get(0).getFxi();
        double fx1 = puntos.get(1).getFxi();
        double fx2 = puntos.get(2).getFxi();
        
        double integral = (b - a) * (fx0 + 4 * fx1 + fx2) / 6.0;

        Double valorExacto = calcularSolucionAnalitica(fx, a, b);
        Double errorT = null;
        if (valorExacto != null && valorExacto != 0.0) {
            errorT = Math.abs((valorExacto - integral) / valorExacto) * 100.0;
        }

        return Simpson13Respuesta.builder()
                .a(a).b(b).fx(fx).h(h).puntos(puntos)
                .integral(integral).valorExacto(valorExacto).errorT(errorT)
                .build();
    }

    @Override
    public Simpson13MultipleRespuesta simpson13Multiple(Simpson13Multiple request) {
        double a = request.getA();
        double b = request.getB();
        String fx = request.getFx();
        int n = request.getN();
        
        if (n < 2 || n % 2 != 0) {
            log.error("Violación de restricción: N debe ser par. Valor recibido: {}", n);
            throw new IllegalArgumentException("Simpson 1/3 múltiple requiere un número par de segmentos.");
        }
        
        List<Simpson13Iteracion> puntos = new ArrayList<>();
        ExprEvaluator evaluator = new ExprEvaluator();

        double h = (b - a) / n;

        for (int i = 0; i <= n; i++) {
            double xi = a + (i * h);
            String expresion = fx.toLowerCase().replace("x", "(" + xi + ")");
            double fxi = evaluator.evalf(expresion);
            
            puntos.add(Simpson13Iteracion.builder().i(i).xi(xi).fxi(fxi).build());
        }

        double sumaImpares = 0;
        for (int i = 1; i <= n - 1; i += 2) {
            sumaImpares += puntos.get(i).getFxi();
        }
        
        double sumaPares = 0;
        for (int i = 2; i <= n - 2; i += 2) {
            sumaPares += puntos.get(i).getFxi();
        }
        
        double integral = (h / 3.0) * (puntos.get(0).getFxi() + 4 * sumaImpares + 2 * sumaPares + puntos.get(n).getFxi());

        Double valorExacto = calcularSolucionAnalitica(fx, a, b);
        Double errorT = null;
        if (valorExacto != null && valorExacto != 0.0) {
            errorT = Math.abs((valorExacto - integral) / valorExacto) * 100.0;
        }

        return Simpson13MultipleRespuesta.builder()
                .a(a).b(b).fx(fx).n(n).h(h).puntos(puntos)
                .integral(integral).valorExacto(valorExacto).errorT(errorT)
                .build();
    }

    @Override
    public IntegracionDobleRespuesta integracionDoble(IntegracionDoble request) {
        double a = request.getA(); double b = request.getB();
        double c = request.getC(); double d = request.getD();
        int n = request.getN();
        String fxy = request.getFxy(); String metodo = request.getMetodo();
        
        List<IntegracionDobleFila> filas = new ArrayList<>();
        double[] valoresX = new double[n + 1];

        if ("SIMPSON13".equals(metodo) && (n < 2 || n % 2 != 0)) {
            log.error("Violación: N={} no es válido para Simpson 1/3.", n);
            throw new IllegalArgumentException("Simpson 1/3 requiere un número par de segmentos.");
        }

        double hx = (b - a) / n;
        double hy = (d - c) / n;

        for (int i = 0; i <= n; i++) {
            valoresX[i] = a + (i * hx);
        }

        ExprEvaluator evaluator = new ExprEvaluator();

        for (int j = 0; j <= n; j++) {
            double yj = c + (j * hy);
            double[] valoresFila = new double[n + 1];
            
            for (int i = 0; i <= n; i++) {
                String expresion = fxy.toLowerCase()
                                      .replace("x", "(" + valoresX[i] + ")")
                                      .replace("y", "(" + yj + ")");
                valoresFila[i] = evaluator.evalf(expresion);
            }
            
            double resultadoParcial = 0;
            if ("TRAPECIO".equals(metodo)) {
                double sumaIntermedios = 0;
                for (int i = 1; i < n; i++) { sumaIntermedios += valoresFila[i]; }
                resultadoParcial = hx * ((valoresFila[0] + valoresFila[n]) / 2.0 + sumaIntermedios);
            } else if ("SIMPSON13".equals(metodo)) {
                double sumaImpares = 0;
                for (int i = 1; i < n; i += 2) { sumaImpares += valoresFila[i]; }
                double sumaPares = 0;
                for (int i = 2; i < n - 1; i += 2) { sumaPares += valoresFila[i]; }
                resultadoParcial = (hx / 3.0) * (valoresFila[0] + 4 * sumaImpares + 2 * sumaPares + valoresFila[n]);
            }
            
            filas.add(IntegracionDobleFila.builder().j(j).yj(yj).valoresFila(valoresFila).resultadoParcial(resultadoParcial).build());
        }

        double integralFinal = 0;
        if ("TRAPECIO".equals(metodo)) {
            double sumaIntermediosY = 0;
            for (int j = 1; j < n; j++) { sumaIntermediosY += filas.get(j).getResultadoParcial(); }
            integralFinal = hy * ((filas.get(0).getResultadoParcial() + filas.get(n).getResultadoParcial()) / 2.0 + sumaIntermediosY);
        } else if ("SIMPSON13".equals(metodo)) {
            double sumaImparesY = 0;
            for (int j = 1; j < n; j += 2) { sumaImparesY += filas.get(j).getResultadoParcial(); }
            double sumaParesY = 0;
            for (int j = 2; j < n - 1; j += 2) { sumaParesY += filas.get(j).getResultadoParcial(); }
            integralFinal = (hy / 3.0) * (filas.get(0).getResultadoParcial() + 4 * sumaImparesY + 2 * sumaParesY + filas.get(n).getResultadoParcial());
        }

        return IntegracionDobleRespuesta.builder()
                .a(a).b(b).c(c).d(d).n(n).fxy(fxy).metodo(metodo)
                .hx(hx).hy(hy).valoresX(valoresX).filas(filas)
                .integralFinal(integralFinal).build();
    }

}