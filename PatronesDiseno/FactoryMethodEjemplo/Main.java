public class Main {

    public static void main(String[] args) {

        Vehiculo vehiculo1 = FabricaVehiculo.crearVehiculo("carro");
        vehiculo1.conducir();

        Vehiculo vehiculo2 = FabricaVehiculo.crearVehiculo("moto");
        vehiculo2.conducir();
    }
}
