package org.upiiz.modelo;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Elemento {
    private Long id;
    private String nombre;
    private String ciudad;
    private String pais;
    private String codigo;

    // Constructor por defecto necesario para Jackson
    public Elemento() {}

    public Elemento(String nombre, String ciudad, String pais, String codigo) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.pais = pais;
        this.codigo = codigo;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public String toString() {
        return String.format("%d - %s (%s, %s) - Código: %s",
                id, nombre, ciudad, pais, codigo);
    }
}