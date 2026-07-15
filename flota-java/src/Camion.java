// Subclase que representa un camión y demuestra herencia y polimorfismo.
// Hereda de Vehiculo y redefine el comportamiento de mantenimiento.
public class Camion extends Vehiculo {
    // Atributo propio de esta clase.
    private double capacidadCargaToneladas;

    // Constructor que recibe los datos del camión y los pasa a la clase base.
    public Camion(String placa, String marca, String modelo, double capacidadCargaToneladas) {
        super(placa, marca, modelo, "Diésel");
        this.capacidadCargaToneladas = capacidadCargaToneladas;
    }

    // Implementación del método abstracto heredado de Vehiculo.
    @Override
    public void realizarMantenimiento() {
        System.out.println(getMarca() + " " + getModelo() + " revisa suspensión y frenos de aire.");
    }

    // Getter para consultar la capacidad de carga.
    public double getCapacidadCargaToneladas() {
        return capacidadCargaToneladas;
    }
}
