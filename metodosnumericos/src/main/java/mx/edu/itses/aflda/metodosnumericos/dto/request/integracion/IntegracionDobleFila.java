package mx.edu.itses.aflda.metodosnumericos.dto.request.integracion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IntegracionDobleFila {
    private int j;
    private double yj;
    private double[] valoresFila;
    private double resultadoParcial;
}
