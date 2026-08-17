package mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegresionPolinomialRequest {
    private int numeroPuntos;
    private double[] xi;
    private double[] yi;
    private int grado;
    private double xEstimar;
}