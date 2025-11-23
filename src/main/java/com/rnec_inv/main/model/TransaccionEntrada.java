package com.rnec_inv.main.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "transacciones_entradas")
public class TransaccionEntrada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;
    private String numeroActa;
    private String serieInicial;
    private String serieFinal;
    private Integer cantidad;

    @Column(length = 500)
    private String observacion;

    @Column(name = "codigoTercero", insertable = false, updatable = false)
    private String codigoTercero;

    @ManyToOne
    @JoinColumn(name = "codigoTercero", referencedColumnName = "codigoTercero")
    private Terceros tercero;

    @Column(name = "codigoArticulo", insertable = false, updatable = false)
    private String codigoArticulo;

    @ManyToOne
    @JoinColumn(name = "codigoArticulo", referencedColumnName = "codigoArticulo")
    private Articulos articulo;



    // ====== GETTERS & SETTERS ======

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getCodigoTercero() {
        return codigoTercero;
    }

    public void setCodigoTercero(String codigoTercero) {
        this.codigoTercero = codigoTercero;
    }

    public String getNumeroActa() {
        return numeroActa;
    }

    public void setNumeroActa(String numeroActa) {
        this.numeroActa = numeroActa;
    }

    public String getCodigoArticulo() {
        return codigoArticulo;
    }

    public void setCodigoArticulo(String codigoArticulo) {
        this.codigoArticulo = codigoArticulo;
    }

    public String getSerieInicial() {
        return serieInicial;
    }

    public void setSerieInicial(String serieInicial) {
        this.serieInicial = serieInicial;
    }

    public String getSerieFinal() {
        return serieFinal;
    }

    public void setSerieFinal(String serieFinal) {
        this.serieFinal = serieFinal;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Terceros getTercero() {
        return tercero;
    }

    public void setTercero(Terceros tercero) {
        this.tercero = tercero;
    }

    public Articulos getArticulo() {
        return articulo;
    }

    public void setArticulo(Articulos articulo) {
        this.articulo = articulo;
    }
}
