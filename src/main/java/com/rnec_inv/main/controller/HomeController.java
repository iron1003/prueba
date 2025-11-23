package com.rnec_inv.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {

    @GetMapping("/")
    public String mostrarPaginaPrincipal(Model model) {
    	return "inicio";
    }
    
    @GetMapping("/contacto")
    public String mostrarContacto(Model model) {
    	return "contacto";
    }
}
