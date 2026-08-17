package mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewtonDivididasRespuesta {
    private double[] puntosX;
    private double[] puntosFX;
    private List<NewtonDivididasTabla> tablaDiferencias;
    private double[] coeficientes;
    private double xEstimado;
    private double resultadoFX;
}