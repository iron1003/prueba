package com.rnec_inv.main.service;

import java.time.LocalDate;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rnec_inv.main.dto.ActaEntregaDTO;
import com.rnec_inv.main.model.TransaccionSalida;
import com.rnec_inv.main.repository.TransaccionSalidaRepository;

@Service
public class ActaService {

    @Autowired
    private TransaccionSalidaRepository repository;

    public List<ActaEntregaDTO> buscarActas(
            String numeroActa, LocalDate fechaMovimiento, String responsable,
            String codigoTercero, String municipio, String articulo) {

        List<TransaccionSalida> transacciones = repository.buscarActas(
                numeroActa, fechaMovimiento, responsable, codigoTercero, municipio, articulo
        );

        // Agrupar por numeroActa
        Map<String, ActaEntregaDTO> actasMap = new LinkedHashMap<>();

        for (TransaccionSalida t : transacciones) {
            ActaEntregaDTO acta = actasMap.computeIfAbsent(
                t.getNumeroActa(),
                k -> {
                    ActaEntregaDTO dto = new ActaEntregaDTO();
                    dto.setNumero(t.getNumeroActa());
                    dto.setFechaMovimiento(t.getFecha());
                    dto.setMunicipio(t.getTercero().getDependencia()); // O municipio real si existe
                    dto.setResponsable(t.getTercero().getResponsable());
                    dto.setNit(t.getTercero().getNit_cc());
                    dto.setCodigoTercero(t.getCodigoTercero());
                    dto.setArticulos(new ArrayList<>());
                    return dto;
                }
            );

            // Agregar detalle del artículo
            ActaEntregaDTO.DetalleArticuloDTO detalle = new ActaEntregaDTO.DetalleArticuloDTO();
            detalle.setCodigo(t.getCodigoArticulo());
            detalle.setDescripcion(t.getArticulo().getDescripcionArticulo());
            detalle.setMaterialInicial(t.getSerieInicial());
            detalle.setMaterialFinal(t.getSerieFinal());
            detalle.setCantidadEntregada(t.getCantidad());

            acta.getArticulos().add(detalle);
        }

        return new ArrayList<>(actasMap.values());
    }

    public TransaccionSalida obtenerPorId(Long id) {
        return repository.findById(id).orElse(null);
    }
}
