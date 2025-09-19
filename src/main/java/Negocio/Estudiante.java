/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Negocio;

/**
 *
 * @author anaco
 */
public class Estudiante {
    public String nombreE;
    public String apellido;
    public String direccion;
    public double edadE;
    public Celular cellphone;

    public Estudiante() {
    }
    
  
    public Estudiante(String nombreE, String apellido, String direccion, double edadE, Celular cellphone) {
        this.nombreE = nombreE;
        this.apellido = apellido;
        this.direccion = direccion;
        this.edadE = edadE;
        this.cellphone = cellphone;
    }

    public String getNombreE() {
        return nombreE;
    }

    public void setNombreE(String nombreE) {
        this.nombreE = nombreE;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public double getEdadE() {
        return edadE;
    }

    public void setEdadE(double edadE) {
        this.edadE = edadE;
    }

    public Celular getCellphone() {
        return cellphone;
    }

    public void setCellphone(Celular cellphone) {
        this.cellphone = cellphone;
    }

    
}
