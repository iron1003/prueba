package com.rnec_inv.main.repository;

import com.rnec_inv.main.model.Articulos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ArticulosRepository extends JpaRepository<Articulos, String> {
	List<Articulos> findAllByOrderByCodigoArticuloAsc();
	List<Articulos> findByCodigoArticuloContainingIgnoreCaseOrDescripcionArticuloContainingIgnoreCase(String codigo, String descripcion);
}
