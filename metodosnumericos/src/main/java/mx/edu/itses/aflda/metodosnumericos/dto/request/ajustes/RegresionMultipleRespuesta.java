package mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegresionMultipleRespuesta {
    private double[] puntosX1;
    private double[] puntosX2;
    private double[] puntosY;
    
    private double sumX1i;
    private double sumX2i;
    private double sumYi;
    private double sumX1i2;
    private double sumX2i2;
    private double sumX1iYi;
    private double sumX2iYi;
    private double sumX1iX2i;
    
    private double[][] matrizA;
    private double[] vectorB;
    
    private double a0;
    private double a1;
    private double a2;
    
    private double sumSr;
    private double sumSt;
    private double syx;
    private double r2;
    private double r;
    
    private double x1Estimado;
    private double x2Estimado;
    private double yEstimado;
}