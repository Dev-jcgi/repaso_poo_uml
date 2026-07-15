// Clase abstracta que representa la abstracción del concepto general de vehículo.
// Sirve como base para todas las clases específicas, como Automovil y Camion.
public abstract class Vehiculo {
    // Atributos privados para proteger la información interna del objeto.
    private String placa;
    private String marca;
    private String modelo;
    private final Motor motor; // Composición: cada vehículo tiene un motor propio.
    private Conductor conductorAsignado; // Asociación: un conductor puede estar asignado al vehículo.

    // Constructor protegido para que solo las clases hijas puedan invocarlo.
    protected Vehiculo(String placa, String marca, String modelo, String tipoCombustible) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.motor = new Motor(tipoCombustible);
    }

    // Método abstracto: cada subclase debe implementarlo a su manera.
    public abstract void realizarMantenimiento();

    // Método que permite asignar un conductor al vehículo.
    public void asignarConductor(Conductor conductor) {
        this.conductorAsignado = conductor;
    }

    // Método que devuelve información sobre el conductor asignado.
    public String getInfoConductor() {
        if (conductorAsignado == null) {
            return marca + " " + modelo + " no tiene conductor asignado.";
        }
        return marca + " " + modelo + " es conducido por " + conductorAsignado.getNombre();
    }

    // Métodos getter para consultar los datos del vehículo.
    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public Motor getMotor() {
        return motor;
    }
}
