// Clase que representa a un conductor y se asocia con un vehículo.
// Este objeto existe por separado y puede ser asignado a distintos vehículos.
public class Conductor {
    // Atributos privados para mantener la información protegida.
    private String nombre;
    private String numeroLicencia;

    // Constructor que inicializa los datos del conductor.
    public Conductor(String nombre, String numeroLicencia) {
        this.nombre = nombre;
        this.numeroLicencia = numeroLicencia;
    }

    // Getter para obtener el nombre del conductor.
    public String getNombre() {
        return nombre;
    }

    // Getter para obtener el número de licencia.
    public String getNumeroLicencia() {
        return numeroLicencia;
    }
}
