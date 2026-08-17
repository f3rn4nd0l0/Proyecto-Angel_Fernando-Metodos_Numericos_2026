package mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegresionMultipleRequest {
    private int numeroPuntos; // Mínimo 3
    private double[] x1i;
    private double[] x2i;
    private double[] yi;
    private double x1Estimar;
    private double x2Estimar;
}