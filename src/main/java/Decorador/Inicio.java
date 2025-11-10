package Decorador;

/**
 *
 * @author victo
 */
public class Inicio {

    public static void main(String[] args) {
        Bebida cafe = testBasico();
        
        Bebida cafeCrema = testCrema(cafe);
        
        Bebida cafeAzucar = testAzucar(cafe);
    }
    
    public static Bebida testBasico(){
        Bebida cafe = new Cafe();
        System.out.println("Bebida: " + cafe.getDescripcion() + " \nCosto -> " + cafe.getCosto());
        return cafe;
    }
    
    public static Bebida testCrema(Bebida cafe){
        Bebida cafeCrema = new DecCrema(cafe);
        System.out.println("Bebida: " + cafeCrema.getDescripcion() + " \nCosto -> " + cafeCrema.getCosto());
        return cafeCrema;
    }
    
    public static Bebida testAzucar(Bebida cafe){
        Bebida cafeAzucar = new DecAzucar(cafe);
        System.out.println("Bebida: " + cafeAzucar.getDescripcion() + " \nCosto -> " + cafeAzucar.getCosto());
        return cafeAzucar;
    }
}
