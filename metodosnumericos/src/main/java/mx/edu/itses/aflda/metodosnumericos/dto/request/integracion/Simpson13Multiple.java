package mx.edu.itses.aflda.metodosnumericos.dto.request.integracion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Simpson13Multiple {
    private double a;
    private double b;
    private String fx;
    private int n;
}
