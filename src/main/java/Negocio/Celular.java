/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Negocio;

/**
 *
 * @author anaco
 */
public class Celular {
    public String nombreCelular;
    public String procesador;
    public String ram;
    public String modelo;

    public Celular() {
    }

    public Celular(String nombreCelular, String procesador, String ram, String modelo) {
        this.nombreCelular = nombreCelular;
        this.procesador = procesador;
        this.ram = ram;
        this.modelo = modelo;
    }

    public String getNombreCelular() {
        return nombreCelular;
    }

    public void setNombreCelular(String nombreCelular) {
        this.nombreCelular = nombreCelular;
    }

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public String getRam() {
        return ram;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    
    
    
    
}
