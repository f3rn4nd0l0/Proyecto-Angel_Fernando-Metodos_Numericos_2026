package mx.edu.itses.aflda.metodosnumericos.service.impl;

import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.LagrangeRequest;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.LagrangeRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.LagrangeTermino;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.NewtonDivididasRequest;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.NewtonDivididasRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.NewtonDivididasTabla;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionLinealRequest;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionLinealRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionMultipleRequest;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionMultipleRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionPolinomialRequest;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionPolinomialRespuesta;
import mx.edu.itses.aflda.metodosnumericos.service.AjustesFunciones;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AjustesFuncionesImplementacion implements AjustesFunciones {

   @Override
    public NewtonDivididasRespuesta newtonDivididas(NewtonDivididasRequest request) {
        int n = request.getNumeroPuntos();
        double[] xi = request.getXi();
        double[] fXi = request.getFXi();
        double xEstimar = request.getXEstimar();

        List<NewtonDivididasTabla> tablaDiferencias = new ArrayList<>();
        double[] coeficientes = new double[n];

        double[] columnaActual = fXi.clone();
        tablaDiferencias.add(NewtonDivididasTabla.builder()
                .orden(0)
                .valores(columnaActual)
                .build());
        coeficientes[0] = columnaActual[0];

        for (int k = 1; k < n; k++) {
            double[] columnaNueva = new double[n - k];
            for (int i = 0; i < n - k; i++) {
                columnaNueva[i] = (columnaActual[i + 1] - columnaActual[i]) / (xi[i + k] - xi[i]);
            }
            tablaDiferencias.add(NewtonDivididasTabla.builder()
                    .orden(k)
                    .valores(columnaNueva)
                    .build());
            coeficientes[k] = columnaNueva[0];
            columnaActual = columnaNueva;
        }

        double resultadoFX = coeficientes[n - 1];
        for (int k = n - 2; k >= 0; k--) {
            resultadoFX = coeficientes[k] + (xEstimar - xi[k]) * resultadoFX;
        }

        return NewtonDivididasRespuesta.builder()
                .puntosX(xi)
                .puntosFX(fXi)
                .tablaDiferencias(tablaDiferencias)
                .coeficientes(coeficientes)
                .xEstimado(xEstimar)
                .resultadoFX(resultadoFX)
                .build();
    }
   
    @Override
    public LagrangeRespuesta lagrange(LagrangeRequest request) {
        log.info("Iniciando cálculo de Lagrange para {} puntos", request.getNumeroPuntos());
        
        // Paso 0: Inicialización de variables a partir del DTO.
        int n = request.getNumeroPuntos();
        double[] xi = request.getXi();
        double[] fxi = request.getFxi();
        double xEstimar = request.getXEstimar();

        List<LagrangeTermino> terminos = new ArrayList<>();
        double resultadoFX = 0.0;

        // Paso 1 y 4: Ciclo principal para cada término i del polinomio.
        for (int i = 0; i < n; i++) {
            double li = 1.0;
            StringBuilder numerador = new StringBuilder();
            StringBuilder denominador = new StringBuilder();

            // Paso 1c: Ciclo interno para construir el polinomio base Li(x)[cite: 3].
            for (int j = 0; j < n; j++) {
                if (j != i) {
                    double factor = (xEstimar - xi[j]) / (xi[i] - xi[j]);
                    li *= factor;

                    // Concatenación de binomios para la vista paso a paso[cite: 3].
                    numerador.append(String.format("(X - %s)", xi[j]));
                    denominador.append(String.format("(%s - %s)", xi[i], xi[j]));
                }
            }

            // Paso 2: Almacenamiento en el DTO de detalle haciendo uso del patrón Builder de Lombok[cite: 3].
            LagrangeTermino termino = LagrangeTermino.builder()
                    .indice(i)
                    .xi(xi[i])
                    .fxi(fxi[i])
                    .valorLi(li)
                    .numerador(numerador.toString())
                    .denominador(denominador.toString())
                    .build();

            terminos.add(termino);

            // Paso 3: Acumulación de la contribución al resultado final[cite: 3].
            resultadoFX += (fxi[i] * li);
        }

        // Paso 5 y 6: Construcción de la respuesta final y retorno al controlador[cite: 3].
        return LagrangeRespuesta.builder()
                .puntosX(xi.clone()) // Evita mutabilidad de arreglos por referencia
                .puntosFX(fxi.clone())
                .terminos(terminos)
                .xEstimado(xEstimar)
                .resultadoFX(resultadoFX)
                .build();
    }
    @Override
    public RegresionLinealRespuesta regresionLineal(RegresionLinealRequest request) {
        int n = request.getNumeroPuntos(); // Paso 0
        double[] xi = request.getXi();
        double[] yi = request.getYi();

        double sumXi = 0, sumYi = 0, sumX2i = 0, sumXiYi = 0;

        // Paso 1: Cálculo de sumatorias
        for (int i = 0; i < n; i++) {
            sumXi += xi[i];
            sumYi += yi[i];
            sumX2i += Math.pow(xi[i], 2);
            sumXiYi += (xi[i] * yi[i]);
        }

        // Paso 2: Promedios
        double promedioY = sumYi / n;
        double promedioX = sumXi / n;

        // Paso 3: Construcción de matrices del sistema de ecuaciones normales[cite: 3]
        double[][] matrizA = {
            {n, sumXi},
            {sumXi, sumX2i}
        };
        double[] vectorB = {sumYi, sumXiYi};

        // Paso 4: Regla de Cramer[cite: 3]
        double determinante = (n * sumX2i) - (sumXi * sumXi);

        // Paso 5: Manejo defensivo (Determinante cero)[cite: 3]
        if (Math.abs(determinante) < 1e-10) {
            throw new ArithmeticException("El sistema no tiene solución única (los valores de Xi no tienen suficiente variabilidad).");
        }

        double a0 = ((sumYi * sumX2i) - (sumXi * sumXiYi)) / determinante;
        double a1 = ((n * sumXiYi) - (sumXi * sumYi)) / determinante;

        // Paso 6: Sumatorias de errores[cite: 3]
        double sumSt = 0, sumSr = 0;
        for (int i = 0; i < n; i++) {
            sumSt += Math.pow(yi[i] - promedioY, 2);
            double yiEstimadaPunto = a0 + (a1 * xi[i]);
            sumSr += Math.pow(yi[i] - yiEstimadaPunto, 2);
        }

        // Paso 7: Indicadores estadísticos[cite: 3]
        double syx = Math.sqrt(sumSr / (n - 2));
        double r2 = (sumSt - sumSr) / sumSt;
        double r = Math.sqrt(r2);

        // Paso 8: Estimación final[cite: 3]
        double yEstimado = a0 + (a1 * request.getXEstimar());

        // Paso 9 y 10: Construcción y retorno de respuesta[cite: 3]
        return RegresionLinealRespuesta.builder()
                .puntosX(xi)
                .puntosY(yi)
                .sumXi(sumXi)
                .sumYi(sumYi)
                .sumX2i(sumX2i)
                .sumXiYi(sumXiYi)
                .promedioX(promedioX)
                .promedioY(promedioY)
                .matrizA(matrizA)
                .vectorB(vectorB)
                .a0(a0)
                .a1(a1)
                .sumSr(sumSr)
                .sumSt(sumSt)
                .syx(syx)
                .r2(r2)
                .r(r)
                .xEstimado(request.getXEstimar())
                .yEstimado(yEstimado)
                .build();
    }

    @Override
    public RegresionPolinomialRespuesta regresionPolinomial(RegresionPolinomialRequest request) {
        int n = request.getNumeroPuntos();
        int m = request.getGrado();
        double[] xi = request.getXi();
        double[] yi = request.getYi();

        double[] sumasX = new double[2 * m + 1];
        double[] sumasXY = new double[m + 1];

        for (int i = 0; i < n; i++) {
            for (int k = 0; k <= 2 * m; k++) {
                sumasX[k] += Math.pow(xi[i], k);
            }
            for (int k = 0; k <= m; k++) {
                sumasXY[k] += Math.pow(xi[i], k) * yi[i];
            }
        }

        double[][] matrizA = new double[m + 1][m + 1];
        double[] vectorB = new double[m + 1];

        for (int fila = 0; fila <= m; fila++) {
            for (int col = 0; col <= m; col++) {
                matrizA[fila][col] = sumasX[fila + col];
            }
            vectorB[fila] = sumasXY[fila];
        }

        double detA = calcularDeterminanteNxN(matrizA);
        
        if (Math.abs(detA) < 1e-10) {
            return RegresionPolinomialRespuesta.builder()
                    .esSingular(true)
                    .grado(m)
                    .puntosX(xi)
                    .puntosY(yi)
                    .xEstimado(request.getXEstimar())
                    .build();
        }

        double[] coeficientes = new double[m + 1];
        for (int j = 0; j <= m; j++) {
            double[][] matrizAj = reemplazarColumna(matrizA, vectorB, j);
            coeficientes[j] = calcularDeterminanteNxN(matrizAj) / detA;
        }

        double promedioY = sumasXY[0] / n;

        double sumSt = 0, sumSr = 0;
        for (int i = 0; i < n; i++) {
            sumSt += Math.pow(yi[i] - promedioY, 2);
            
            double yiEstimadaPunto = 0;
            for (int j = 0; j <= m; j++) {
                yiEstimadaPunto += coeficientes[j] * Math.pow(xi[i], j);
            }
            sumSr += Math.pow(yi[i] - yiEstimadaPunto, 2);
        }

        double syx = Math.sqrt(sumSr / (n - (m + 1)));
        double r2 = (sumSt - sumSr) / sumSt;
        double r = Math.sqrt(r2);

        double yEstimado = 0;
        for (int j = 0; j <= m; j++) {
            yEstimado += coeficientes[j] * Math.pow(request.getXEstimar(), j);
        }

        return RegresionPolinomialRespuesta.builder()
                .puntosX(xi)
                .puntosY(yi)
                .grado(m)
                .sumasX(sumasX)
                .sumasXY(sumasXY)
                .matrizA(matrizA)
                .vectorB(vectorB)
                .coeficientes(coeficientes)
                .sumSr(sumSr)
                .sumSt(sumSt)
                .syx(syx)
                .r2(r2)
                .r(r)
                .xEstimado(request.getXEstimar())
                .yEstimado(yEstimado)
                .esSingular(false)
                .build();
    }

    
    private double calcularDeterminanteNxN(double[][] matriz) {
        int n = matriz.length;
        if (n == 1) return matriz[0][0];
        if (n == 2) return matriz[0][0] * matriz[1][1] - matriz[0][1] * matriz[1][0];
        
        double det = 0;
        for (int i = 0; i < n; i++) {
            det += Math.pow(-1, i) * matriz[0][i] * calcularDeterminanteNxN(obtenerSubmatriz(matriz, 0, i));
        }
        return det;
    }

    private double[][] obtenerSubmatriz(double[][] matriz, int filaExcluida, int colExcluida) {
        int n = matriz.length;
        double[][] sub = new double[n - 1][n - 1];
        int r = -1;
        for (int i = 0; i < n; i++) {
            if (i == filaExcluida) continue;
            r++;
            int c = -1;
            for (int j = 0; j < n; j++) {
                if (j == colExcluida) continue;
                sub[r][++c] = matriz[i][j];
            }
        }
        return sub;
    }

    private double[][] reemplazarColumna(double[][] original, double[] vector, int colIdx) {
        int n = original.length;
        double[][] nueva = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                nueva[i][j] = (j == colIdx) ? vector[i] : original[i][j];
            }
        }
        return nueva;
    }

    @Override
    public RegresionMultipleRespuesta regresionMultiple(RegresionMultipleRequest request) {
        int k = request.getNumeroPuntos(); 
        double[] x1 = request.getX1i();
        double[] x2 = request.getX2i();
        double[] y = request.getYi();

        double sumX1i = 0, sumX2i = 0, sumYi = 0, sumX1i2 = 0, sumX2i2 = 0;
        double sumX1iYi = 0, sumX2iYi = 0, sumX1iX2i = 0;

        for (int i = 0; i < k; i++) {
            sumX1i += x1[i];
            sumX2i += x2[i];
            sumYi += y[i];
            sumX1i2 += Math.pow(x1[i], 2);
            sumX2i2 += Math.pow(x2[i], 2);
            sumX1iYi += (x1[i] * y[i]);
            sumX2iYi += (x2[i] * y[i]);
            sumX1iX2i += (x1[i] * x2[i]);
        }

        double[][] matrizA = {
            {k, sumX1i, sumX2i},
            {sumX1i, sumX1i2, sumX1iX2i},
            {sumX2i, sumX1iX2i, sumX2i2}
        };
        double[] vectorB = {sumYi, sumX1iYi, sumX2iYi};

        double detA = calcularDeterminante3x3(matrizA);
        
        if (Math.abs(detA) < 1e-10) {
            throw new ArithmeticException("El sistema no tiene solución única (existe dependencia lineal entre las variables X1 y X2, o datos insuficientes).");
        }

        double detA0 = calcularDeterminante3x3(reemplazarColumna(matrizA, vectorB, 0));
        double detA1 = calcularDeterminante3x3(reemplazarColumna(matrizA, vectorB, 1));
        double detA2 = calcularDeterminante3x3(reemplazarColumna(matrizA, vectorB, 2));

        double a0 = detA0 / detA;
        double a1 = detA1 / detA;
        double a2 = detA2 / detA;

        double promedioY = sumYi / k;

        double sumSt = 0, sumSr = 0;
        for (int i = 0; i < k; i++) {
            sumSt += Math.pow(y[i] - promedioY, 2);
            double yiEstimadaPunto = a0 + (a1 * x1[i]) + (a2 * x2[i]);
            sumSr += Math.pow(y[i] - yiEstimadaPunto, 2);
        }

        double syx = Math.sqrt(sumSr / (k - 3));
        double r2 = (sumSt - sumSr) / sumSt;
        double r = Math.sqrt(r2);

        double yEstimado = a0 + (a1 * request.getX1Estimar()) + (a2 * request.getX2Estimar());

        return RegresionMultipleRespuesta.builder()
                .puntosX1(x1).puntosX2(x2).puntosY(y)
                .sumX1i(sumX1i).sumX2i(sumX2i).sumYi(sumYi)
                .sumX1i2(sumX1i2).sumX2i2(sumX2i2)
                .sumX1iYi(sumX1iYi).sumX2iYi(sumX2iYi).sumX1iX2i(sumX1iX2i)
                .matrizA(matrizA).vectorB(vectorB)
                .a0(a0).a1(a1).a2(a2)
                .sumSr(sumSr).sumSt(sumSt).syx(syx).r2(r2).r(r)
                .x1Estimado(request.getX1Estimar()).x2Estimado(request.getX2Estimar()).yEstimado(yEstimado)
                .build();
    }

    
    private double calcularDeterminante3x3(double[][] m) {
        return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
             - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
             + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
    }
}