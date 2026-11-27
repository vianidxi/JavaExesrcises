package Practicas;

// Abstracción: define qué hace una figura sin decir cómo
public abstract class Figura {
    public abstract double calcularArea();

    protected static void validarPositivo(double valor, String nombre) {
        if (valor <= 0) {
            throw new IllegalArgumentException(nombre + " debe ser mayor que cero");
        }
    }
}
