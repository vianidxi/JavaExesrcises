package Practicas;

public class Motocicleta extends Vehiculo {
    private int cilindrada;

    public Motocicleta(String marca, String modelo, int cilindrada) {
        super(marca, modelo);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    @Override
    public String mostrarInformacion() {
        return "Motocicleta: " + super.mostrarInformacion() + " (" + cilindrada + " cc)";
    }
}
