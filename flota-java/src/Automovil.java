// Subclase que representa un automóvil y demuestra herencia y polimorfismo.
// Hereda de Vehiculo y redefine el comportamiento de mantenimiento.
public class Automovil extends Vehiculo {
    // Atributo propio de esta clase.
    private int numeroPuertas;

    // Constructor que recibe los datos del automóvil y los pasa a la clase base.
    public Automovil(String placa, String marca, String modelo, int numeroPuertas) {
        super(placa, marca, modelo, "Gasolina");
        this.numeroPuertas = numeroPuertas;
    }

    // Implementación del método abstracto heredado de Vehiculo.
    @Override
    public void realizarMantenimiento() {
        System.out.println(getMarca() + " " + getModelo() + " revisa frenos, aceite y " + numeroPuertas + " puertas.");
    }

    // Getter para consultar la cantidad de puertas.
    public int getNumeroPuertas() {
        return numeroPuertas;
    }
}
