package mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// 33.2: Detalle de cada término del polinomio
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LagrangeTermino {
    private int indice;
    private double xi;
    private double fxi;
    private double valorLi;
    private String numerador;
    private String denominador;
}