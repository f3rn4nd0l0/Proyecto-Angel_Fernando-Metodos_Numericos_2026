package mx.edu.itses.aflda.metodosnumericos.dto.request.integracion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

// 51.3 Modelo de respuesta final
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IntegracionDobleRespuesta {
    private double a;
    private double b;
    private double c;
    private double d;
    private int n;
    private String fxy;
    private String metodo;
    private double hx;
    private double hy;
    private double[] valoresX;
    private List<IntegracionDobleFila> filas;
    private double integralFinal;
}
