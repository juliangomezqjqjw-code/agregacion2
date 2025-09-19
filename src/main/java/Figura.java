import javax.swing.JOptionPane;
import java.util.Scanner;
 public abstract class Figura {
     
    protected double x;
    protected double y;

    protected Figura() {
    }

    protected Figura(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    
    
    public abstract double CalcularArea(); // declaro el metodo abstract 
    
    
    
    
    
}
