package com.rnec_inv.main.controller;
	
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.rnec_inv.main.model.Articulos;
import com.rnec_inv.main.model.Terceros;
import com.rnec_inv.main.model.TransaccionEntrada;
import com.rnec_inv.main.model.TransaccionSalida;
import com.rnec_inv.main.repository.ArticulosRepository;
import com.rnec_inv.main.repository.TercerosRepository;
import com.rnec_inv.main.repository.TransaccionEntradaRepository;
import com.rnec_inv.main.repository.TransaccionSalidaRepository;
	
@Controller
@RequestMapping("/operaciones")
public class OperacionesController {
	
    @Autowired
    private ArticulosRepository articuloRepo;
    
    @Autowired
    private TercerosRepository tercerosRepo;
    
    @Autowired
    private TransaccionEntradaRepository transaccionEntradaRepo;
    
    @GetMapping("")
    public String mostrarOperaciones(Model model) {
        return "operaciones";
    }
    
    //TRANSACCIONES
    
    @GetMapping("/transacciones")
    public String mostrarTransacciones(Model model) {
        return "transacciones";
    }
    
    @GetMapping("/transacciones/entradas")
    public String mostrarEntradas(Model model) {
        model.addAttribute("articulos", articuloRepo.findAllByOrderByCodigoArticuloAsc());
        model.addAttribute("terceros", tercerosRepo.findAll());
        model.addAttribute("entradasGuardadas", transaccionEntradaRepo.findAll());
        model.addAttribute("transaccion", new TransaccionEntrada());
        return "transacciones_entradas";
    }

    
    @PostMapping("/transacciones/entradas/guardar")
    public String guardarEntrada(
            @RequestParam String codigoTercero,
            @RequestParam String numeroActa,
            @RequestParam String fecha,
            @RequestParam(required = false) String observaciones,
            @RequestParam(value = "codigoArticulo", required = false) List<String> codigosArticulos,
            @RequestParam(value = "serieInicial", required = false) List<String> seriesIniciales,
            @RequestParam(value = "serieFinal", required = false) List<String> seriesFinales,
            @RequestParam(value = "cantidad", required = false) List<Integer> cantidades,
            RedirectAttributes redirectAttributes
    ) {
        if (codigosArticulos == null || codigosArticulos.isEmpty() ||
            cantidades == null || cantidades.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Debe agregar al menos un artículo con cantidad.");
            return "redirect:/operaciones/transacciones/entradas";
        }

        LocalDate fechaParsed;
        try {
            fechaParsed = LocalDate.parse(fecha);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Formato de fecha inválido.");
            return "redirect:/operaciones/transacciones/entradas";
        }

        int n = codigosArticulos.size();

        for (int i = 0; i < n; i++) {
            String serieInicial = (seriesIniciales != null && seriesIniciales.size() > i) ? seriesIniciales.get(i) : null;
            String serieFinal   = (seriesFinales != null && seriesFinales.size() > i) ? seriesFinales.get(i) : null;
            Integer cantidad = (cantidades != null && cantidades.size() > i && cantidades.get(i) != null) 
            	    ? cantidades.get(i) 
            	    : 0;

            	if (cantidad <= 0) {
            	    continue;
            	}


            TransaccionEntrada entrada = new TransaccionEntrada();
            entrada.setNumeroActa(numeroActa);
            entrada.setFecha(fechaParsed);
            entrada.setCantidad(cantidad);
            entrada.setSerieInicial(serieInicial);
            entrada.setSerieFinal(serieFinal);
            entrada.setObservacion(observaciones);

            Articulos articulo = articuloRepo.findById(codigosArticulos.get(i)).orElse(null);
            entrada.setArticulo(articulo);

            Terceros tercero = tercerosRepo.findById(codigoTercero).orElse(null);
            entrada.setTercero(tercero);

            // ✅ Guardar transacción
            transaccionEntradaRepo.save(entrada);

            // ✅ Actualizar stock disponible en Articulos
            if (articulo != null) {
                int stockActual = (articulo.getStockDisponible() == null) ? 0 : articulo.getStockDisponible();
                articulo.setStockDisponible(stockActual + cantidad);
                articuloRepo.save(articulo);
            }
        }

        redirectAttributes.addFlashAttribute("mensaje", "Entradas guardadas correctamente.");
        return "redirect:/operaciones/transacciones/entradas";
    }


    
    
    //TRANSACCIONES SALIDAS
    
    @Autowired
    private TransaccionSalidaRepository transaccionSalidaRepo;

    @GetMapping("/transacciones/salidas")
    public String mostrarSalidas(Model model) {
        model.addAttribute("articulos", articuloRepo.findAllByOrderByCodigoArticuloAsc());
        model.addAttribute("terceros", tercerosRepo.findAll());
        model.addAttribute("salidasGuardadas", transaccionSalidaRepo.findAll());
        model.addAttribute("transaccionSalida", new TransaccionSalida());
        return "transacciones_salidas";
    }

    @PostMapping("/transacciones/salidas/guardar")
    public String guardarSalida(
            @RequestParam String codigoTercero,
            @RequestParam String fecha,
            @RequestParam(required = false) String observaciones,
            @RequestParam(value = "codigoArticulo", required = false) List<String> codigosArticulos,
            @RequestParam(value = "serieInicial", required = false) List<String> seriesIniciales,
            @RequestParam(value = "serieFinal", required = false) List<String> seriesFinales,
            @RequestParam(value = "cantidad", required = false) List<Integer> cantidades,
            RedirectAttributes redirectAttributes
    ) {
        if (codigosArticulos == null || codigosArticulos.isEmpty() ||
            cantidades == null || cantidades.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Debe agregar al menos un artículo con cantidad.");
            return "redirect:/operaciones/transacciones/salidas";
        }

        LocalDate fechaParsed;
        try {
            fechaParsed = LocalDate.parse(fecha);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Formato de fecha inválido.");
            return "redirect:/operaciones/transacciones/salidas";
        }

        // ✅ Generar número de acta UNA SOLA VEZ
        TransaccionSalida ultimaSalida = transaccionSalidaRepo.findTopByOrderByIdDesc();
        long numeroActa;
        if (ultimaSalida != null && ultimaSalida.getNumeroActa() != null) {
            try {
                numeroActa = Long.parseLong(ultimaSalida.getNumeroActa()) + 1;
            } catch (NumberFormatException e) {
                numeroActa = 1;
            }
        } else {
            numeroActa = 1;
        }

        if (numeroActa > 999999999) {
            redirectAttributes.addFlashAttribute("error", "Se alcanzó el límite máximo de números de acta.");
            return "redirect:/operaciones/transacciones/salidas";
        }

        // ✅ Convertir número de acta a String para reusar en TODOS los artículos
        String numeroActaStr = String.valueOf(numeroActa);

        int n = codigosArticulos.size();

        for (int i = 0; i < n; i++) {
            String serieInicial = (seriesIniciales != null && seriesIniciales.size() > i) ? seriesIniciales.get(i) : null;
            String serieFinal   = (seriesFinales != null && seriesFinales.size() > i) ? seriesFinales.get(i) : null;
            Integer cantidad    = (cantidades != null && cantidades.size() > i) ? cantidades.get(i) : 0;

            Articulos articulo = articuloRepo.findById(codigosArticulos.get(i)).orElse(null);

            if (articulo == null) {
                redirectAttributes.addFlashAttribute("error", "Artículo no encontrado: " + codigosArticulos.get(i));
                return "redirect:/operaciones/transacciones/salidas";
            }

            int stockActual = (articulo.getStockDisponible() == null) ? 0 : articulo.getStockDisponible();

            if (cantidad > stockActual) {
                redirectAttributes.addFlashAttribute("error", 
                    "No hay suficiente stock para el artículo: " + articulo.getDescripcionArticulo() +
                    ". Disponible: " + stockActual + ". Solicitado: " + cantidad);
                return "redirect:/operaciones/transacciones/salidas";
            }

            TransaccionSalida salida = new TransaccionSalida();
            salida.setFecha(fechaParsed);
            salida.setCantidad(cantidad);
            salida.setSerieInicial(serieInicial);
            salida.setSerieFinal(serieFinal);
            salida.setObservacion(observaciones);
            salida.setArticulo(articulo);

            Terceros tercero = tercerosRepo.findById(codigoTercero).orElse(null);
            salida.setTercero(tercero);

            // ✅ Usar siempre el mismo numeroActa
            salida.setNumeroActa(numeroActaStr);

            transaccionSalidaRepo.save(salida);

            articulo.setStockDisponible(stockActual - cantidad);
            articuloRepo.save(articulo);
        }

        redirectAttributes.addFlashAttribute("mensaje", "Salida(s) guardadas correctamente. Acta N° " + numeroActaStr);
        return "redirect:/operaciones/transacciones/salidas";
    }






    
    
    
    
    
    //ARTICULOS
    
    @GetMapping("/articulos")
    public String listarArticulos(Model model) {
        model.addAttribute("articulos", articuloRepo.findAllByOrderByCodigoArticuloAsc());
        model.addAttribute("articulo", new Articulos());
        return "actualizar_articulos";
    }
    
    @GetMapping("/articulos/buscar")
    public String buscarArticulos(@RequestParam("filtro") String filtro, Model model) {
        var resultados = articuloRepo.findByCodigoArticuloContainingIgnoreCaseOrDescripcionArticuloContainingIgnoreCase(filtro, filtro);
        model.addAttribute("articulos", resultados);
        model.addAttribute("articulo", new Articulos());
        return "actualizar_articulos";
    }
    
    
    @PostMapping("/articulos/guardar")
    public String guardarArticulo(@ModelAttribute Articulos articulo, @RequestParam("codigoOriginal") String codigoOriginal) {

        if (!codigoOriginal.equals(articulo.getCodigoArticulo())) {

            if (articuloRepo.existsById(articulo.getCodigoArticulo())) {
                articuloRepo.deleteById(articulo.getCodigoArticulo());
            }

            articuloRepo.deleteById(codigoOriginal);
        }

        articuloRepo.save(articulo);
        return "redirect:/operaciones/articulos";
    }
    
    @GetMapping("/articulos/editar/{id}")
    public String editarArticulo(@PathVariable String id, Model model) {
        model.addAttribute("articulo", articuloRepo.findById(id).orElse(new Articulos()));
        model.addAttribute("articulos", articuloRepo.findAllByOrderByCodigoArticuloAsc());
        return "actualizar_articulos";
    }
    
    
    @GetMapping("/articulos/eliminar/{id}")
    public String eliminarArticulo(@PathVariable String id) {
        articuloRepo.deleteById(id);
        return "redirect:/operaciones/articulos";
    }
    
    //TERCEROS
    
    @GetMapping("/terceros")
    public String mostrarTerceros(Model model) {
        model.addAttribute("terceros", tercerosRepo.findAll());
        model.addAttribute("tercero", new Terceros());
        return "actualizar_terceros";
    }
    
    @PostMapping("/terceros/guardar")
    public String guardarTercero(@ModelAttribute Terceros tercero, @RequestParam("codigoOriginal") String codigoOriginal) {
        
        if (!codigoOriginal.equals(tercero.getCodigoTercero())) {
            if (tercerosRepo.existsById(tercero.getCodigoTercero())) {
                tercerosRepo.deleteById(tercero.getCodigoTercero());
            }
            tercerosRepo.deleteById(codigoOriginal);
        }

        tercerosRepo.save(tercero);
        return "redirect:/operaciones/terceros";
    }
    
    @GetMapping("/terceros/buscar")
    public String buscarTerceros(@RequestParam("filtro") String filtro, Model model) {
        var resultados = tercerosRepo.findByCodigoTerceroContainingIgnoreCaseOrResponsableContainingIgnoreCaseOrDependenciaContainingIgnoreCase(filtro, filtro, filtro);
        model.addAttribute("terceros", resultados);
        model.addAttribute("tercero", new Terceros());
        return "actualizar_terceros";
    }
    
    @GetMapping("/terceros/editar/{id}")
    public String editarTercero(@PathVariable("id") String id, Model model) {
        model.addAttribute("tercero", tercerosRepo.findById(id).orElse(new Terceros()));
        model.addAttribute("terceros", tercerosRepo.findAll());
        return "actualizar_terceros";
    }
    
    @GetMapping("/terceros/eliminar/{id}")
    public String eliminarTercero(@PathVariable("id") String id) {
        tercerosRepo.deleteById(id);
        return "redirect:/operaciones/terceros";
    }


}
