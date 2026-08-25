package mx.edu.itses.aflda.metodosnumericos.dto.request.derivacion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DerivadaPunto {
    private int offset;
    private double xk;
    private double fXk;
}