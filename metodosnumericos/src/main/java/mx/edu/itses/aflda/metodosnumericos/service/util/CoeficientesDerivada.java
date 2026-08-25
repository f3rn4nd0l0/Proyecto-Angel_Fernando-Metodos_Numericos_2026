package mx.edu.itses.aflda.metodosnumericos.service.util;

import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

// 42.4 Clase auxiliar de coeficientes
@Component
public class CoeficientesDerivada {

    @Data
    @Builder
    public static class FormulaDerivada {
        private int[] offsets;
        private double[] coeficientes;
        private String divisor;
    }

    private final Map<String, FormulaDerivada> mapaFormulas = new HashMap<>();

    public CoeficientesDerivada() {
    // ---------- PRIMERA DERIVADA ----------
    mapaFormulas.put("1_ADELANTE_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{0, 1}).coeficientes(new double[]{-1, 1}).divisor("h").build());
    mapaFormulas.put("1_ADELANTE_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{0, 1, 2}).coeficientes(new double[]{-3, 4, -1}).divisor("2*h").build());
    mapaFormulas.put("1_ATRAS_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{-1, 0}).coeficientes(new double[]{-1, 1}).divisor("h").build());
    mapaFormulas.put("1_ATRAS_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{-2, -1, 0}).coeficientes(new double[]{1, -4, 3}).divisor("2*h").build());
    mapaFormulas.put("1_CENTRADA_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{-1, 1}).coeficientes(new double[]{-1, 1}).divisor("2*h").build());
    mapaFormulas.put("1_CENTRADA_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{-2, -1, 1, 2}).coeficientes(new double[]{1, -8, 8, -1}).divisor("12*h").build());

    // ---------- SEGUNDA DERIVADA ----------
    mapaFormulas.put("2_ADELANTE_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{0, 1, 2}).coeficientes(new double[]{1, -2, 1}).divisor("h^2").build());
    mapaFormulas.put("2_ADELANTE_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{0, 1, 2, 3}).coeficientes(new double[]{2, -5, 4, -1}).divisor("h^2").build());
    mapaFormulas.put("2_ATRAS_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{-2, -1, 0}).coeficientes(new double[]{1, -2, 1}).divisor("h^2").build());
    mapaFormulas.put("2_ATRAS_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{-3, -2, -1, 0}).coeficientes(new double[]{-1, 4, -5, 2}).divisor("h^2").build());
    mapaFormulas.put("2_CENTRADA_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{-1, 0, 1}).coeficientes(new double[]{1, -2, 1}).divisor("h^2").build());
    mapaFormulas.put("2_CENTRADA_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{-2, -1, 0, 1, 2}).coeficientes(new double[]{-1, 16, -30, 16, -1}).divisor("12*h^2").build());

    // ---------- TERCERA DERIVADA ----------
    mapaFormulas.put("3_ADELANTE_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{0, 1, 2, 3}).coeficientes(new double[]{-1, 3, -3, 1}).divisor("h^3").build());
    mapaFormulas.put("3_ADELANTE_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{0, 1, 2, 3, 4}).coeficientes(new double[]{-5, 18, -24, 14, -3}).divisor("2*h^3").build());
    mapaFormulas.put("3_ATRAS_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{-3, -2, -1, 0}).coeficientes(new double[]{-1, 3, -3, 1}).divisor("h^3").build());
    mapaFormulas.put("3_ATRAS_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{-4, -3, -2, -1, 0}).coeficientes(new double[]{3, -14, 24, -18, 5}).divisor("2*h^3").build());
    mapaFormulas.put("3_CENTRADA_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{-2, -1, 1, 2}).coeficientes(new double[]{-1, 2, -2, 1}).divisor("2*h^3").build());
    mapaFormulas.put("3_CENTRADA_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{-3, -2, -1, 1, 2, 3}).coeficientes(new double[]{1, -8, 13, -13, 8, -1}).divisor("8*h^3").build());

    // ---------- CUARTA DERIVADA ----------
    mapaFormulas.put("4_ADELANTE_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{0, 1, 2, 3, 4}).coeficientes(new double[]{1, -4, 6, -4, 1}).divisor("h^4").build());
    mapaFormulas.put("4_ADELANTE_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{0, 1, 2, 3, 4, 5}).coeficientes(new double[]{-2, 11, -24, 26, -14, 3}).divisor("h^4").build());
    mapaFormulas.put("4_ATRAS_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{-4, -3, -2, -1, 0}).coeficientes(new double[]{1, -4, 6, -4, 1}).divisor("h^4").build());
    mapaFormulas.put("4_ATRAS_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{-5, -4, -3, -2, -1, 0}).coeficientes(new double[]{3, -14, 26, -24, 11, -2}).divisor("h^4").build());
    mapaFormulas.put("4_CENTRADA_NORMAL", FormulaDerivada.builder()
            .offsets(new int[]{-2, -1, 0, 1, 2}).coeficientes(new double[]{1, -4, 6, -4, 1}).divisor("h^4").build());
    mapaFormulas.put("4_CENTRADA_ALTA", FormulaDerivada.builder()
            .offsets(new int[]{-3, -2, -1, 0, 1, 2, 3}).coeficientes(new double[]{-1, 12, -39, 56, -39, 12, -1}).divisor("6*h^4").build());
}

    public FormulaDerivada obtenerCoeficientes(int orden, String direccion, String exactitud) {
        String key = orden + "_" + direccion.toUpperCase() + "_" + exactitud.toUpperCase();
        return mapaFormulas.get(key);
    }
}
