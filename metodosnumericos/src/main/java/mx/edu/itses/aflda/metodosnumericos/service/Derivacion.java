package mx.edu.itses.aflda.metodosnumericos.service;

import mx.edu.itses.aflda.metodosnumericos.dto.request.derivacion.Derivada;
import mx.edu.itses.aflda.metodosnumericos.dto.request.derivacion.DerivadaRespuesta;

public interface Derivacion {
    DerivadaRespuesta calcularDerivada(Derivada request);
}
