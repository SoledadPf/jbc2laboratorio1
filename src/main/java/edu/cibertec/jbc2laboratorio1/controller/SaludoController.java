package edu.cibertec.jbc2laboratorio1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class SaludoController {
    @RequestMapping("saludoBasico")
    public String saludar() {
        return "saludo"; // -> /views/saludo.jsp
    }
    @RequestMapping("saludoModelAndView")
    public ModelAndView saludar(@RequestParam("nombre") String nombre){
        ModelAndView mv = new ModelAndView("saludo");
        mv.addObject("nombre", nombre);
        return mv;
    }
}
