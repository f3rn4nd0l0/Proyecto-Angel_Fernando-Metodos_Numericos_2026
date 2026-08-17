package mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

// 33.1: Modelo de entrada de Lagrange
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LagrangeRequest {
    private int numeroPuntos;
    private double[] xi;
    private double[] fxi;
    private double xEstimar;
}