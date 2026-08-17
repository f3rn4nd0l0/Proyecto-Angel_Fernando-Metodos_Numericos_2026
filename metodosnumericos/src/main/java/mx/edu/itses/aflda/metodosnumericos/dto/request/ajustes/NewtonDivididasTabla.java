package mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewtonDivididasTabla {
    private int orden; 
    private double[] valores;
}