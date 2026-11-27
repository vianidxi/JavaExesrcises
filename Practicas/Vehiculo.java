package Practicas;

// Herencia: la clase base guarda los datos comunes
public class Vehiculo {
    protected String marca;
    protected String modelo;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String mostrarInformacion() {
        return marca + " " + modelo;
    }
}
