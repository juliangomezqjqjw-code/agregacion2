package Cliente;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import Negocio.Celular;
import Negocio.Estudiante;
import javax.swing.JOptionPane;
import java.util.Scanner;
/**
 *
 * @author anaco
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                Scanner Sc = new Scanner(System.in);
    String nombreE;
    String apellido;
    String direccion;
    double edadE;

    String nombreCelular;
    String procesador;
    String ram;
    String modelo;
    
    nombreE =JOptionPane.showInputDialog("ingrese su nombre");
    apellido =JOptionPane.showInputDialog("ingrese el apellido del estudiante");
    direccion = JOptionPane.showInputDialog("ingrese la direccion");
    edadE = Double.parseDouble(JOptionPane.showInputDialog("ingrese su edad"));
    
    nombreCelular = JOptionPane.showInputDialog("ingrese el nombre del celular ");
    procesador = JOptionPane.showInputDialog("ingrese el procesador del celular");
    ram = JOptionPane.showInputDialog("ingrese la ram del celular ");
    modelo = JOptionPane.showInputDialog("ingrese el modelo del celular ");
    
    
    Celular cellphone = new Celular(nombreCelular, procesador, ram, modelo);
   Estudiante Estudent = new Estudiante(nombreE, apellido, direccion, edadE, cellphone);
   
        System.out.println(" el nombre del estudiante es :"+Estudent.getNombreE());
        System.out.println("el apellido del estudiante es  :"+Estudent.getApellido());
        System.out.println("la direccion del estudiante es "+Estudent.getDireccion());
        System.out.println("la edad del estudiante es :"+Estudent.getEdadE());
        
        System.out.println("el nombre del celular es :"+Estudent.getCellphone().getNombreCelular());
        System.out.println("el procesador del celular es :"+Estudent.getCellphone().getProcesador());
        System.out.println("la ram del celular es :"+Estudent.getCellphone().getRam());
        System.out.println("el modelo del celular es "+Estudent.getCellphone().getModelo());
        
    }
    
}
