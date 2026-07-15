// Clase que representa el motor del vehículo y muestra encapsulamiento.
// El atributo tipoCombustible está protegido con métodos de acceso.
public class Motor {
    // Atributo privado que solo puede modificarse mediante validaciones controladas.
    private String tipoCombustible;

    // Constructor que inicializa el motor usando el setter para validar datos.
    public Motor(String tipoCombustible) {
        setTipoCombustible(tipoCombustible);
    }

    // Getter que permite leer el tipo de combustible.
    public String getTipoCombustible() {
        return tipoCombustible;
    }

    // Setter que valida que el valor ingresado sea correcto.
    public void setTipoCombustible(String tipoCombustible) {
        if (tipoCombustible == null || tipoCombustible.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de combustible no puede estar vacío.");
        }
        this.tipoCombustible = tipoCombustible.trim();
    }
}
