package com.rnec_inv.main.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.rnec_inv.main.model.TransaccionSalida;

public interface TransaccionSalidaRepository extends JpaRepository<TransaccionSalida, Long> {
    
    TransaccionSalida findTopByOrderByIdDesc();
    List<TransaccionSalida> findByNumeroActa(String numeroActa);


    @Query("SELECT s FROM TransaccionSalida s " +
    	      "WHERE (:numeroActa IS NULL OR :numeroActa = '' OR s.numeroActa = :numeroActa) " +
    	       "AND (:fecha IS NULL OR s.fecha = :fecha) " +
    	       "AND (:tercero IS NULL OR :tercero = '' OR s.tercero.codigoTercero = :tercero) " +
    	       "AND (:articulo IS NULL OR :articulo = '' OR s.articulo.codigoArticulo = :articulo) " +
    	       "AND (:cantidad IS NULL OR s.cantidad = :cantidad)")
     List<TransaccionSalida> filtrarSalidas(
    	        @Param("numeroActa") String numeroActa,
    	        @Param("fecha") LocalDate fecha,
    	        @Param("tercero") String tercero,
    	        @Param("articulo") String articulo,
    	        @Param("cantidad") Integer cantidad
     );
    
    
    
    @Query("""
    	    SELECT t FROM TransaccionSalida t
    	    LEFT JOIN t.articulo a
    	    LEFT JOIN t.tercero te
    	    WHERE (:numeroActa IS NULL OR t.numeroActa LIKE %:numeroActa%)
    	      AND (:fechaMovimiento IS NULL OR t.fecha = :fechaMovimiento)
    	      AND (:responsable IS NULL OR te.responsable LIKE %:responsable%)
    	      AND (:codigoTercero IS NULL OR t.codigoTercero LIKE %:codigoTercero%)
    	      AND (:municipio IS NULL OR te.dependencia LIKE %:municipio%)
    	      AND (:articulo IS NULL OR a.codigoArticulo LIKE %:articulo% OR a.descripcionArticulo LIKE %:articulo%)
    	""")
    	List<TransaccionSalida> buscarActas(
    	    @Param("numeroActa") String numeroActa,
    	    @Param("fechaMovimiento") LocalDate fechaMovimiento,
    	    @Param("responsable") String responsable,
    	    @Param("codigoTercero") String codigoTercero,
    	    @Param("municipio") String municipio,
    	    @Param("articulo") String articulo
    	);



}
