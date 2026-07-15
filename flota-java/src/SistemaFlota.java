// Clase principal que ejecuta el ejemplo completo de la flota.
// Aquí se demuestra el uso conjunto de los pilares de la POO.
public class SistemaFlota {
    // Método principal que inicia la ejecución del programa.
    public static void main(String[] args) {
        // Crear un automóvil y un camión.
        Automovil auto = new Automovil("ABC-123", "Toyota", "Corolla", 4);
        Camion camion = new Camion("XYZ-789", "Volvo", "FH16", 18.5);

        // Crear un conductor y asignarlo al automóvil.
        Conductor lucia = new Conductor("Lucía Fernández", "LIC-00451");
        auto.asignarConductor(lucia);

        // Crear un arreglo de tipo Vehiculo para demostrar polimorfismo.
        Vehiculo[] flota = { auto, camion };

        // Recorremos la flota y ejecutamos el mismo método sobre distintos tipos.
        for (Vehiculo vehiculo : flota) {
            vehiculo.realizarMantenimiento();
        }

        // Mostrar información del conductor y del motor del automóvil.
        System.out.println(auto.getInfoConductor());
        System.out.println("Combustible del automóvil: " + auto.getMotor().getTipoCombustible());
    }
}
