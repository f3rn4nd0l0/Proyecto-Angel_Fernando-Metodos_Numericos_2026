package mx.edu.itses.aflda.metodosnumericos.controller;
import mx.edu.itses.aflda.metodosnumericos.service.Integracion;
import lombok.extern.slf4j.Slf4j;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.IntegracionDoble;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson13;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson13Multiple;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson38;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Simpson38Respuesta;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.Trapecio;
import mx.edu.itses.aflda.metodosnumericos.dto.request.integracion.TrapecioRespuesta;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller

@RequestMapping("/integracion")

public class IntegracionController {


    @Autowired
    private Integracion integracionService;

    @GetMapping
    public String index() {
        log.info("Accediendo al menú de Unidad VI.- Integración");
        return "views/integracion/index";
    }

    /**
     * 44.4: Mapeos hacia el template 'empty' para cada método de solución.
     */
    @GetMapping("/trapecio")
    public String metodoTrapecio(Model model) {
        log.info("Accediendo al formulario del Método del Trapecio");
        Trapecio trapecio = new Trapecio();
        trapecio.setN(1); // Valor por defecto sugerido[cite: 3]
        model.addAttribute("trapecio", trapecio);
        return "views/integracion/trapecio/form";
    }

    @PostMapping("/trapecio")
    public String algoritmoTrapecio(@ModelAttribute("trapecio") Trapecio trapecio, Model model) {
        log.info("--- Procesando Método del Trapecio ---");
        
        // Llamada al servicio[cite: 3]
        TrapecioRespuesta respuesta = integracionService.trapecio(trapecio);
        model.addAttribute("respuesta", respuesta);
        
        // Direccionamiento a la vista de solución[cite: 3]
        return "views/integracion/trapecio/solucion";
    }

    @GetMapping("/simpson-1-3")
public String metodoSimpson13(Model model) {
    model.addAttribute("simpson13", new Simpson13());
    return "views/integracion/simpson13/form";
}

@PostMapping("/simpson-1-3")
public String algoritmoSimpson13(@ModelAttribute("simpson13") Simpson13 simpson13, Model model) {
    log.info("--- Procesando Método de Simpson 1/3 (Aplicación Simple) ---");

    var respuesta = integracionService.simpson13(simpson13);
    model.addAttribute("respuesta", respuesta);

    return "views/integracion/simpson13/solucion";
}

   @GetMapping("/simpson-un-tercio-multiple")
    public String metodoSimpson13Multiple(Model model) {
        log.info("Accediendo al formulario de Simpson 1/3 Múltiple");
        Simpson13Multiple simpson = new Simpson13Multiple();
        simpson.setN(2); // Valor por defecto sugerido[cite: 3]
        model.addAttribute("simpson13Multiple", simpson);
        return "views/integracion/simpson13multiple/form";
    }

    @PostMapping("/simpson-1-3-multiple")
    public String algoritmoSimpson13Multiple(@ModelAttribute("simpson13Multiple") Simpson13Multiple simpson, Model model) {
        log.info("--- Procesando Método de Simpson 1/3 (Aplicación Múltiple) ---");
        
        // Delegación a la capa de servicio
        var respuesta = integracionService.simpson13Multiple(simpson);
        model.addAttribute("respuesta", respuesta);
        
        // Redireccionamiento a la plantilla de solución
        return "views/integracion/simpson13multiple/solucion";
    }

   @GetMapping("/simpson-tres-octavos")
    public String metodoSimpson38(Model model) {
        log.info("Accediendo al formulario de Simpson 3/8 Simple");
        model.addAttribute("simpson38", new Simpson38());
        return "views/integracion/simpson38/form";
    }

    @PostMapping("/simpson-3-8")
    public String algoritmoSimpson38(@ModelAttribute("simpson38") Simpson38 simpson38, Model model) {
        log.info("--- Procesando Método de Simpson 3/8 (Aplicación Simple) ---");
        
        // Llamada a la capa de servicio
        Simpson38Respuesta respuesta = integracionService.simpson38(simpson38);
        model.addAttribute("respuesta", respuesta);
        
        // Direccionamiento a la vista de solución
        return "views/integracion/simpson38/solucion";
    }

    @GetMapping("/multiple-dos-variables")
    public String metodoIntegracionDoble(Model model) {
        log.info("Accediendo al formulario de Integración Doble");
        IntegracionDoble integracionDoble = new IntegracionDoble();
        integracionDoble.setN(2); // Valor sugerido para iniciar pruebas[cite: 3]
        model.addAttribute("integracionDoble", integracionDoble);
        return "views/integracion/doble/form";
    }

   @PostMapping("/integracion-doble")
    public String algoritmoIntegracionDoble(@ModelAttribute("integracionDoble") IntegracionDoble request, Model model) {
        log.info("--- Procesando Integración Doble ---");
        
        // Delegamos el procesamiento matemático al servicio
        var respuesta = integracionService.integracionDoble(request);
        model.addAttribute("respuesta", respuesta);
        
        // Redirigimos a la vista de la solución[cite: 3]
        return "views/integracion/doble/solucion";
    }
}