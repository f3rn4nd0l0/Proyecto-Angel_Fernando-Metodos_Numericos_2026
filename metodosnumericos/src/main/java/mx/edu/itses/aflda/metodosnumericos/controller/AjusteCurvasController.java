package mx.edu.itses.aflda.metodosnumericos.controller;
import java.util.Arrays;
import lombok.extern.slf4j.Slf4j;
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
import mx.edu.itses.aflda.metodosnumericos.service.AjustesFunciones;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Slf4j
@Controller
@RequestMapping("/ajustes")
public class AjusteCurvasController {


    @Autowired
    private AjustesFunciones ajustesFuncionesService;

    @GetMapping
public String index(Model model) {
    model.addAttribute("titulo", "Ajuste de Funciones");
    model.addAttribute("seccion", "Unidad IV.- Sistema de Ajustes de funciones");
    return "views/ajustes/index"; 
}

   
    @GetMapping("/newton-divididas")
    public String metodoNewtonDivididas(Model model) {
        log.info("Accediendo al formulario de Diferencias Divididas de Newton");
        NewtonDivididasRequest request = new NewtonDivididasRequest();
        request.setNumeroPuntos(2); 
        
        model.addAttribute("request", request);
        return "views/ajustes/newtondivididas/form";
    }

    @PostMapping("/newton-divididas")
    public String algoritmoNewtonDivididas(@ModelAttribute("request") NewtonDivididasRequest request, Model model) {
        log.info("Procesando algoritmo de Diferencias Divididas de Newton...");
        
        NewtonDivididasRespuesta respuesta = ajustesFuncionesService.newtonDivididas(request);
        model.addAttribute("respuesta", respuesta);
        
        return "views/ajustes/newtondivididas/solucion";
    }


    @GetMapping("/lagrange")
    public String metodoLagrange(Model model) {
        model.addAttribute("lagrangeRequest", new LagrangeRequest());
        return "views/ajustes/lagrange/form";
    }

    @PostMapping("/lagrange")
public String algoritmoLagrange(@ModelAttribute("lagrangeRequest") LagrangeRequest request, Model model) {
    log.info("--- Recibiendo petición de Lagrange ---");
    log.info("NumeroPuntos: {}", request.getNumeroPuntos());
    log.info("Xi: {}", Arrays.toString(request.getXi()));
    log.info("FXi: {}", Arrays.toString(request.getFxi()));
    log.info("XEstimar: {}", request.getXEstimar());

    LagrangeRespuesta respuesta = ajustesFuncionesService.lagrange(request);
    model.addAttribute("resultado", respuesta);

    return "views/ajustes/lagrange/solucion"; 
}

    /**
     * Endpoint temporal para Regresión Lineal.
     */
    @GetMapping("/regresion-lineal")
    public String metodoRegresionLineal(Model model) {
        log.info("Accediendo al formulario de Regresión Lineal");
        RegresionLinealRequest request = new RegresionLinealRequest();
        request.setNumeroPuntos(2); // Valor por defecto
        
        model.addAttribute("request", request);
        return "views/ajustes/regresionlineal/form";
    }

    @PostMapping("/regresion-lineal")
    public String algoritmoRegresionLineal(@ModelAttribute("request") RegresionLinealRequest request, Model model) {
        log.info("Procesando algoritmo de Regresión Lineal...");
        
        try {
            // Se envía a la capa de servicio para el cálculo matemático
            RegresionLinealRespuesta respuesta = ajustesFuncionesService.regresionLineal(request);
            model.addAttribute("respuesta", respuesta);
            return "views/ajustes/regresionlineal/solucion"; // Redirección correcta según Fase 36.2
        } catch (ArithmeticException e) {
            log.error("Error en regresión: {}", e.getMessage());
            model.addAttribute("error", e.getMessage());
            return "views/ajustes/regresionlineal/form";
        }
    }

    @GetMapping("/regresion-polinomial")
    public String metodoRegresionPolinomial(Model model) {
        log.info("Accediendo al formulario de Regresión Polinomial");
        RegresionPolinomialRequest request = new RegresionPolinomialRequest();
        request.setGrado(1); 
        request.setNumeroPuntos(2); 
        
        model.addAttribute("request", request);
        return "views/ajustes/regresionpolinomial/form";
    }

    @PostMapping("/regresion-polinomial")
    public String algoritmoRegresionPolinomial(@ModelAttribute("request") RegresionPolinomialRequest request, Model model) {
        log.info("Procesando algoritmo de Regresión Polinomial...");
        log.info("Grado: {}, Puntos: {}", request.getGrado(), request.getNumeroPuntos());
        
        RegresionPolinomialRespuesta respuesta = ajustesFuncionesService.regresionPolinomial(request);
        model.addAttribute("respuesta", respuesta);
        
        return "views/ajustes/regresionpolinomial/solucion";
    }

    @GetMapping("/regresion-multiple")
    public String metodoRegresionMultiple(Model model) {
        log.info("Accediendo al formulario de Regresión Lineal Múltiple");
        RegresionMultipleRequest request = new RegresionMultipleRequest();
        request.setNumeroPuntos(3); // Valor por defecto exigido (mínimo 3)[cite: 3]
        
        model.addAttribute("request", request);
        return "views/ajustes/regresionmultiple/form"; 
    }

    @PostMapping("/regresion-multiple")
    public String algoritmoRegresionMultiple(@ModelAttribute("request") RegresionMultipleRequest request, Model model) {
        log.info("Procesando algoritmo de Regresión Lineal Múltiple...");
        
        try {
            RegresionMultipleRespuesta respuesta = ajustesFuncionesService.regresionMultiple(request);
            model.addAttribute("respuesta", respuesta);
            
            return "views/ajustes/regresionmultiple/solucion"; 
        } catch (ArithmeticException e) {
            log.error("Error en regresión múltiple: {}", e.getMessage());
            model.addAttribute("error", e.getMessage());
            return "views/ajustes/regresionmultiple/form";
        }
    }
}
