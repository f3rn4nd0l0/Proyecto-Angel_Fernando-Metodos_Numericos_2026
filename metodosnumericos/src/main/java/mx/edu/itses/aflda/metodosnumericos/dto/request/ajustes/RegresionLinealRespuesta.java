package mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegresionLinealRespuesta {
    private double[] puntosX;
    private double[] puntosY;
    private double sumXi;
    private double sumYi;
    private double sumX2i;
    private double sumXiYi;
    private double promedioX;
    private double promedioY;
    private double[][] matrizA;
    private double[] vectorB;
    private double a0;
    private double a1;
    private double sumSr;
    private double sumSt;
    private double syx;
    private double r2;
    private double r;
    private double xEstimado;
    private double yEstimado;
}