/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.math.BigDecimal;

/**
 *
 * @author Jonatan and Gabo
 */
public class Persona {

    private BigDecimal altura;
    private String nombre;
    private String genero;
    private BigDecimal peso;
    private String dpi;
    private String telefono;

    public Persona(BigDecimal altura, String nombre, String genero, BigDecimal peso, String dpi, String telefono) {
        this.altura = altura;
        this.nombre = nombre;
        this.genero = genero;
        this.peso = peso;
        this.dpi = dpi;
        this.telefono = telefono;
    }

    public Persona() {
    }

    /**
     * @return the altura
     */
    public BigDecimal getAltura() {
        return altura;
    }

    /**
     * @param altura the altura to set
     */
    public void setAltura(BigDecimal altura) {
        this.altura = altura;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the genero
     */
    public String getGenero() {
        return genero;
    }

    /**
     * @param genero the genero to set
     */
    public void setGenero(String genero) {
        this.genero = genero;
    }

    /**
     * @return the peso
     */
    public BigDecimal getPeso() {
        return peso;
    }

    /**
     * @param peso the peso to set
     */
    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    /**
     * @return the dpi
     */
    public String getDpi() {
        return dpi;
    }

    /**
     * @param dpi the dpi to set
     */
    public void setDpi(String dpi) {
        this.dpi = dpi;
    }

    /**
     * @return the telefono
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * @param telefono the telefono to set
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
