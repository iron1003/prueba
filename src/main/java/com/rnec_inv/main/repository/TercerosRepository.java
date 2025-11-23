package com.rnec_inv.main.repository;

import com.rnec_inv.main.model.Terceros;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TercerosRepository extends JpaRepository<Terceros, String> {
	List<Terceros> findByCodigoTerceroContainingIgnoreCaseOrResponsableContainingIgnoreCaseOrDependenciaContainingIgnoreCase(String codigo, String responsable, String dependencia);
}
