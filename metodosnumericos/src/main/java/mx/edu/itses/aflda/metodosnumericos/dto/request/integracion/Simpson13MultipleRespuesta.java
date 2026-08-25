package mx.edu.itses.aflda.metodosnumericos.dto.request.integracion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Simpson13MultipleRespuesta {
    private double a;
    private double b;
    private String fx;
    private int n;
    private double h;
    private List<Simpson13Iteracion> puntos;
    private double integral;
    private Double valorExacto;
    private Double errorT;
}