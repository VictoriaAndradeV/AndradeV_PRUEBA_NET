package Decorador;

/**
 *
 * @author victo
 */
public class DecCrema extends DecoradorBebida {
    
    public DecCrema(Bebida bebida) {
        super(bebida);
    }
    
    @Override
    public double getCosto() {
        double costo = super.getCosto() + 2.0;
        return costo;
    }
    
    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Crema";
    }
    
}
