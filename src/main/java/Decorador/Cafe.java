package Decorador;

/**
 *
 * @author victo
 */
public class Cafe implements Bebida {
    
    //no puedo colocar private porq otras clases
    //necesitan usar esos datos
    //protected permite el uso cuando se hereda
    double costo;//varible global
    String descripcion;
    
    //siempre inicializo datos en el constructor 
    //o a traves de setters
    public Cafe() {
        costo = 5.0;
        descripcion = "Cafe ";
    }

    @Override
    public String getDescripcion() {
        return descripcion + costo;
    }

    @Override
    public double getCosto() {
        return costo;
    }
    
}
