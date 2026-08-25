package mx.edu.itses.aflda.metodosnumericos.dto.request.integracion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IntegracionDoble {
    private double a;
    private double b;
    private double c;
    private double d;
    private int n;
    private String fxy;
    private String metodo;
}
