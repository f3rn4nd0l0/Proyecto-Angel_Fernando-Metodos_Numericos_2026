package mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegresionPolinomialRespuesta {
    private double[] puntosX;
    private double[] puntosY;
    private int grado;
    private double[] sumasX;
    private double[] sumasXY;
    private double[][] matrizA;
    private double[] vectorB;
    private double[] coeficientes;
    private double sumSr;
    private double sumSt;
    private double syx;
    private double r2;
    private double r;
    private double xEstimado;
    private double yEstimado;
    private boolean esSingular;
}