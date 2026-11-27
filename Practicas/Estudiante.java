package Practicas;

public class Estudiante extends Usuario {
    public Estudiante(String nombre) { super(nombre); }

    @Override
    public int limitePrestamos() { return 2; }

    @Override
    public int diasPrestamo() { return 7; }
}
