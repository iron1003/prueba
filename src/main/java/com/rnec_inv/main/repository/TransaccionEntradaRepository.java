package com.rnec_inv.main.repository;

import com.rnec_inv.main.model.TransaccionEntrada;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TransaccionEntradaRepository extends JpaRepository<TransaccionEntrada, Long> {

    List<TransaccionEntrada> findByFecha(LocalDate fecha);
    List<TransaccionEntrada> findByNumeroActa(String numeroActa);
    List<TransaccionEntrada> findByArticulo_CodigoArticulo(String codigoArticulo);
    List<TransaccionEntrada> findByTercero_CodigoTercero(String codigoTercero);

    @Query("SELECT e FROM TransaccionEntrada e " +
    	       "WHERE (:numeroActa IS NULL OR :numeroActa = '' OR e.numeroActa = :numeroActa) " +
    	       "AND (:fecha IS NULL OR e.fecha = :fecha) " +
    	       "AND (:tercero IS NULL OR :tercero = '' OR e.tercero.codigoTercero = :tercero) " +
    	       "AND (:articulo IS NULL OR :articulo = '' OR e.articulo.codigoArticulo = :articulo) " +
    	       "AND (:cantidad IS NULL OR e.cantidad = :cantidad)")
    	List<TransaccionEntrada> filtrarEntradas(
    	        @Param("numeroActa") String numeroActa,
    	        @Param("fecha") LocalDate fecha,
    	        @Param("tercero") String tercero,
    	        @Param("articulo") String articulo,
    	        @Param("cantidad") Integer cantidad
    	);

}
