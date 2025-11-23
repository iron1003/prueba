package com.rnec_inv.main.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import jakarta.persistence.Table;

@Entity
@Table(name="Terceros")

public class Terceros {

    @Id
    private String codigoTercero;
    private String dependencia;
    private String responsable;
    private String direccion;
    private String telefono;
    private int nit_cc;
    private String correo;
    
	
	public String getCodigoTercero() {
		return codigoTercero;
	}

	public void setCodigoTercero(String codigoTercero) {
		this.codigoTercero = codigoTercero;
	}

	public String getDependencia() {
		return dependencia;
	}
	
	public void setDependencia(String dependencia) {
		this.dependencia = dependencia;
	}
	public String getResponsable() {
		return responsable;
	}
	public void setResponsable(String responsable) {
		this.responsable = responsable;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public int getNit_cc() {
		return nit_cc;
	}
	public void setNit_cc(int nit_cc) {
		this.nit_cc = nit_cc;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}


    
}
