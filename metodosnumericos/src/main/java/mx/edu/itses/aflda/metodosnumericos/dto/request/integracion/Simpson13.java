package mx.edu.itses.aflda.metodosnumericos.dto.request.integracion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// 47.1 Modelo de entrada
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Simpson13 {
    private double a;
    private double b;
    private String fx;
}


