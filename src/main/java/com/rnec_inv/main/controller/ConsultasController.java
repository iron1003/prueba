package com.rnec_inv.main.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.rnec_inv.main.model.Articulos;
import com.rnec_inv.main.model.Terceros;
import com.rnec_inv.main.model.TransaccionEntrada;
import com.rnec_inv.main.model.TransaccionSalida;
import com.rnec_inv.main.repository.ArticulosRepository;
import com.rnec_inv.main.repository.TercerosRepository;
import com.rnec_inv.main.repository.TransaccionEntradaRepository;
import com.rnec_inv.main.repository.TransaccionSalidaRepository;

@Controller
@RequestMapping("/consultas")
public class ConsultasController {
    
    @Autowired
    private TransaccionEntradaRepository transaccionEntradaRepo;
    
    @Autowired
    private TransaccionSalidaRepository transaccionSalidaRepo;

    @Autowired
    private ArticulosRepository articuloRepo;
    
    @Autowired
    private TercerosRepository tercerosRepo;
    
    @GetMapping("")
    public String mostrarConsultas(Model model) {
        return "consultas";
    }
    
    @GetMapping("/transacciones")
    public String mostrarTransaccionesConsultas(Model model) {
        return "transacciones_consultas";
    }
    
    @GetMapping("/transacciones/entradas")
    public String mostrarEntradas(
            @RequestParam(required = false) String numeroActa,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) String tercero,
            @RequestParam(required = false) String articulo,
            @RequestParam(required = false) Integer cantidad,
            Model model) {

        List<TransaccionEntrada> entradasFiltradas = transaccionEntradaRepo.filtrarEntradas(
                numeroActa, fecha, tercero, articulo, cantidad
        );
        
        model.addAttribute("articulos", articuloRepo.findAllByOrderByCodigoArticuloAsc());
        model.addAttribute("terceros", tercerosRepo.findAll());
        model.addAttribute("entradasGuardadas", transaccionEntradaRepo.findAll());
        model.addAttribute("transaccion", new TransaccionEntrada());

        model.addAttribute("entradasGuardadas", entradasFiltradas);
        return "consultas_transacciones_entradas";
    }


    @GetMapping("/transacciones/salidas")
    public String mostrarSalidas(
            @RequestParam(required = false) String numeroActa,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) String tercero,
            @RequestParam(required = false) String articulo,
            @RequestParam(required = false) Integer cantidad,
            Model model) {

        List<TransaccionSalida> salidasFiltradas = transaccionSalidaRepo.filtrarSalidas(
                numeroActa, fecha, tercero, articulo, cantidad
        );

        model.addAttribute("articulos", articuloRepo.findAllByOrderByCodigoArticuloAsc());
        model.addAttribute("terceros", tercerosRepo.findAll());
        model.addAttribute("salidasGuardadas", salidasFiltradas);
        model.addAttribute("transaccionSalida", new TransaccionSalida());

        return "consultas_transacciones_salidas";
    }
    
    

    
    
    
    @GetMapping("/articulos")
    public String listarArticulos(Model model) {
        model.addAttribute("articulos", articuloRepo.findAllByOrderByCodigoArticuloAsc());
        model.addAttribute("articulo", new Articulos());
        return "consultas_articulos";
    }
    
    @GetMapping("/articulos/buscar")
    public String buscarArticulos(@RequestParam("filtro") String filtro, Model model) {
        var resultados = articuloRepo.findByCodigoArticuloContainingIgnoreCaseOrDescripcionArticuloContainingIgnoreCase(filtro, filtro);
        model.addAttribute("articulos", resultados);
        model.addAttribute("articulo", new Articulos());
        return "consultas_articulos";
    }
    
    
    
    @GetMapping("/terceros")
    public String mostrarTerceros(Model model) {
        model.addAttribute("terceros", tercerosRepo.findAll());
        model.addAttribute("tercero", new Terceros());
        return "consultas_terceros";
    }
    
    @GetMapping("/terceros/buscar")
    public String buscarTerceros(@RequestParam("filtro") String filtro, Model model) {
        var resultados = tercerosRepo.findByCodigoTerceroContainingIgnoreCaseOrResponsableContainingIgnoreCaseOrDependenciaContainingIgnoreCase(filtro, filtro, filtro);
        model.addAttribute("terceros", resultados);
        model.addAttribute("tercero", new Terceros());
        return "consultas_terceros";
    }
}
