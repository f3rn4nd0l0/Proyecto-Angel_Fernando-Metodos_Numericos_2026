package mx.edu.itses.aflda.metodosnumericos.service;

import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.LagrangeRequest;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.LagrangeRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.NewtonDivididasRequest;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.NewtonDivididasRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionLinealRequest;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionLinealRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionMultipleRequest;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionMultipleRespuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionPolinomialRequest;
import mx.edu.itses.aflda.metodosnumericos.dto.request.ajustes.RegresionPolinomialRespuesta;

public interface AjustesFunciones {
    NewtonDivididasRespuesta newtonDivididas(NewtonDivididasRequest request); //[cite: 3]
    LagrangeRespuesta lagrange(LagrangeRequest request);
    RegresionLinealRespuesta regresionLineal(RegresionLinealRequest request);
    RegresionPolinomialRespuesta regresionPolinomial(RegresionPolinomialRequest request);
    RegresionMultipleRespuesta regresionMultiple(RegresionMultipleRequest request); 
}