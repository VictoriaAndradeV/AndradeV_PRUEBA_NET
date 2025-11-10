package Decorador;

/**
 *
 * @author victo
 */
public class DecAzucar extends DecoradorBebida{

    public DecAzucar(Bebida bebida) {
        super(bebida);
    }
    
    @Override
    public double getCosto() {
        double costo = super.getCosto() + 1.0;
        return costo;
    }
    
    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Azucar";
    }
    
}
