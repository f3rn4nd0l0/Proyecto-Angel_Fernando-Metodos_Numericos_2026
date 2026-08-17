package mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

// 33.3: Modelo de resultado completo
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LagrangeRespuesta {
    private double[] puntosX;
    private double[] puntosFX;
    private List<LagrangeTermino> terminos;
    private double xEstimado;
    private double resultadoFX;
}