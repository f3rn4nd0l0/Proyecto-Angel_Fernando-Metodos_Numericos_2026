package mx.edu.itses.aflda.metodosnumericos.dto.request.integracion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// 47.2 Fila de iteración
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Simpson13Iteracion {
    private int i;
    private double xi;
    private double fxi;
}