package mx.edu.itses.electricidad.ybee.vehiculos;

public class Aereo extends Vehiculo{
    public String nombreAereo;
    
    public void volar(){
        System.out.println("El vehiculo aereo "+nombreAereo+" está volando");
    }
}
