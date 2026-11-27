package Practicas;

public class Circulo extends Figura {
    private final double radio;

    public Circulo(double radio) {
        validarPositivo(radio, "El radio");
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}
