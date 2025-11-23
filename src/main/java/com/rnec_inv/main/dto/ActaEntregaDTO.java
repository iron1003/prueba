package com.rnec_inv.main.dto;

import java.time.LocalDate;
import java.util.List;

public class ActaEntregaDTO {

    private String numero;
    private String municipio;
    private LocalDate fechaMovimiento;
    private String responsable;
    private int nit;
    private String codigoTercero;
    private List<DetalleArticuloDTO> articulos;
    

    public static class TerceroDTO {
        private String codigo;
        private String responsable;
        private int nit;
        private String dependencia;
        
		public String getCodigo() {
			return codigo;
		}
		public void setCodigo(String codigo) {
			this.codigo = codigo;
		}
		public String getResponsable() {
			return responsable;
		}
		public void setResponsable(String responsable) {
			this.responsable = responsable;
		}
		public int getNit() {
			return nit;
		}
		public void setNit(int nit) {
			this.nit = nit;
		}
		public String getDependencia() {
			return dependencia;
		}
		public void setDependencia(String dependencia) {
			this.dependencia = dependencia;
		}

    }

    public static class DetalleArticuloDTO {
        private String codigo;
        private String descripcion;
        private String materialInicial;
        private String materialFinal;
        private Integer cantidadEntregada;
        
        
		public String getCodigo() {
			return codigo;
		}
		public void setCodigo(String codigo) {
			this.codigo = codigo;
		}
		public String getDescripcion() {
			return descripcion;
		}
		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}
		public String getMaterialInicial() {
			return materialInicial;
		}
		public void setMaterialInicial(String materialInicial) {
			this.materialInicial = materialInicial;
		}
		public String getMaterialFinal() {
			return materialFinal;
		}
		public void setMaterialFinal(String materialFinal) {
			this.materialFinal = materialFinal;
		}
		public Integer getCantidadEntregada() {
			return cantidadEntregada;
		}
		public void setCantidadEntregada(Integer cantidadEntregada) {
			this.cantidadEntregada = cantidadEntregada;
		}
        
        
    }

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	public LocalDate getFechaMovimiento() {
		return fechaMovimiento;
	}

	public void setFechaMovimiento(LocalDate fechaMovimiento) {
		this.fechaMovimiento = fechaMovimiento;
	}

	public String getResponsable() {
		return responsable;
	}

	public void setResponsable(String responsable) {
		this.responsable = responsable;
	}

	public int getNit() {
		return nit;
	}

	public void setNit(int nit) {
		this.nit = nit;
	}

	public String getCodigoTercero() {
		return codigoTercero;
	}

	public void setCodigoTercero(String codigoTercero) {
		this.codigoTercero = codigoTercero;
	}

	public List<DetalleArticuloDTO> getArticulos() {
		return articulos;
	}

	public void setArticulos(List<DetalleArticuloDTO> articulos) {
		this.articulos = articulos;
	}


    
    
}