package mx.edu.itses.electricidad.ybee.vehiculos;

public class Vehiculos {

    public static void main(String[] args) {
        Barco miBarco = new Barco();
        miBarco.nombreVehiculo = "Titanic";
        miBarco.NombreAcuatico = "Titanic";
        miBarco.transportar();
        miBarco.navegar();
        miBarco.prenderBarco();
        System.out.println("--------------------");

        Avion miAvion = new Avion();
        miAvion.nombreVehiculo = "Boeing 747";
        miAvion.nombreAereo = "Boeing 747";
        miAvion.transportar();
        miAvion.volar();
        miAvion.bajarTrenDeAterrizaje();
    }
}
