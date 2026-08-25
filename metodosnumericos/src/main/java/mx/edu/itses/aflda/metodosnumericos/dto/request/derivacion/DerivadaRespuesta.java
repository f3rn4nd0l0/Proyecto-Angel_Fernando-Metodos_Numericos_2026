package mx.edu.itses.aflda.metodosnumericos.dto.request.derivacion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DerivadaRespuesta {
    private double xi;
    private String fx;
    private double h;
    private int orden;
    private String direccion;
    private String exactitud;
    private List<DerivadaPunto> puntos;
    private String formulaTexto;
    private double resultado;
    private Double valorExacto;
    private Double errorRelativo;
}