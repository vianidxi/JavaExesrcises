package Practicas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Abstracción: cada tipo de usuario define su propio límite de préstamos
public abstract class Usuario {
    private final String nombre;
    private final List<Libro> prestamos = new ArrayList<>();

    protected Usuario(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }

    public List<Libro> getPrestamos() {
        return Collections.unmodifiableList(prestamos);
    }

    public abstract int limitePrestamos();
    public abstract int diasPrestamo();

    public boolean puedePedirPrestado() {
        return prestamos.size() < limitePrestamos();
    }

    void agregarPrestamo(Libro libro) { prestamos.add(libro); }
    boolean quitarPrestamo(Libro libro) { return prestamos.remove(libro); }
}
