package com.rnec_inv.main.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.rnec_inv.main.dto.ActaEntregaDTO;
import com.rnec_inv.main.model.Articulos;
import com.rnec_inv.main.model.Terceros;
import com.rnec_inv.main.model.TransaccionSalida;
import com.rnec_inv.main.repository.ArticulosRepository;
import com.rnec_inv.main.repository.TercerosRepository;
import com.rnec_inv.main.service.ActaService;


@Controller
@RequestMapping("/informes")
public class InformesController {

    @Autowired
    private ActaService actaService;
    @Autowired
    private ArticulosRepository articulosRepository;
    @Autowired
    private TercerosRepository tercerosRepository;
    
    // Página principal de búsqueda
    @GetMapping
    public String buscarActas(
            @RequestParam(required = false) String numeroActa,
            @RequestParam(required = false) String fechaMovimiento,
            @RequestParam(required = false) String responsable,
            @RequestParam(required = false) String codigoTercero,
            @RequestParam(required = false) String municipio,
            @RequestParam(required = false) String articulo,
            Model model) {

    	List<ActaEntregaDTO> actas = List.of(); 
        try {
            LocalDate fecha = null;
            if (fechaMovimiento != null && !fechaMovimiento.isBlank()) {
                fecha = LocalDate.parse(fechaMovimiento, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            }

            actas = actaService.buscarActas(
                    numeroActa, fecha, responsable, codigoTercero, municipio, articulo
            );
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "No se pudieron cargar los informes.");
        }

        model.addAttribute("actas", actas);
        return "informes";
    }

    // Detalle de un acta
    @GetMapping("/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        TransaccionSalida acta = actaService.obtenerPorId(id);
        model.addAttribute("acta", acta);
        return "acta_entrega";
    }
    
    @GetMapping("/articulos-pdf")
    public String generarArticulosPdf(Model model) {
        List<Articulos> articulos = articulosRepository.findAll();
        model.addAttribute("articulos", articulos);
        return "articulos_pdf";
    }
    
    @GetMapping("/informes-total")
    public String todosLosInformes(Model model) {
    	
    	return "informes_total";
    }
    
    @GetMapping("/terceros-pdf")
    public String generarTercerosPdf(Model model) {
        List<Terceros> terceros = tercerosRepository.findAll();
        model.addAttribute("terceros", terceros);
        return "terceros_pdf";
    }
}
