package mx.edu.itses.aflda.metodosnumericos.controller;

import lombok.extern.slf4j.Slf4j;
import mx.edu.itses.aflda.metodosnumericos.dto.request.derivacion.Derivada;
import mx.edu.itses.aflda.metodosnumericos.service.Derivacion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequestMapping("/derivacion")
public class DerivacionController {

    @Autowired
    private Derivacion derivacionService;

    /**
     * 41.3: Direcciona a la raíz del módulo de derivación.
     */
    @GetMapping
    public String index() {
        log.info("Accediendo al menú de Unidad V.- Derivación");
        return "views/derivacion/index";
    }

    /**
     * 42.6: Direcciona a la plantilla del formulario para el método de diferenciación numérica.
     */
    @GetMapping("/diferenciacion-numerica")
    public String metodoDerivada(Model model) {
        model.addAttribute("derivada", new Derivada());
        return "views/derivacion/derivacion/form";
    }

    /**
     * 42.7 / 43.2: Procesa el cálculo de la derivada.
     */
    @PostMapping("/diferenciacion-numerica")
    public String algoritmoDerivada(@ModelAttribute("derivada") Derivada derivada, Model model) {
        log.info("Calculando derivada para: {}", derivada.getFx());
        log.info("Xi={}, H={}, Orden={}, Direccion={}, Exactitud={}",
                derivada.getXi(), derivada.getH(), derivada.getOrden(),
                derivada.getDireccion(), derivada.getExactitud());

        var respuesta = derivacionService.calcularDerivada(derivada);
        model.addAttribute("respuesta", respuesta);

        return "views/derivacion/derivacion/solucion";
    }
}