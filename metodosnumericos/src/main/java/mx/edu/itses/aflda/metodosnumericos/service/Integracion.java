package mx.edu.itses.aflda.metodosnumericos.service;

import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.IntegracionDoble;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.IntegracionDobleRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson13;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson13Multiple;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson13MultipleRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson13Respuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson38;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson38Respuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Trapecio;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.TrapecioRespuesta;

public interface Integracion {
    TrapecioRespuesta trapecio(Trapecio request);
    Simpson13Respuesta simpson13(Simpson13 request);
    Simpson13MultipleRespuesta simpson13Multiple(Simpson13Multiple request);
    Simpson38Respuesta simpson38(Simpson38 request); 
    IntegracionDobleRespuesta integracionDoble(IntegracionDoble request);
}
