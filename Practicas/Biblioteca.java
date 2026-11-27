package Practicas;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private final List<Libro> libros = new ArrayList<>();

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public boolean prestar(Libro libro, Usuario usuario) {
        if (!libros.contains(libro) || libro.isPrestado() || !usuario.puedePedirPrestado()) {
            return false;
        }
        libro.marcarPrestado();
        usuario.agregarPrestamo(libro);
        return true;
    }

    public boolean devolver(Libro libro, Usuario usuario) {
        if (!usuario.quitarPrestamo(libro)) {
            return false;
        }
        libro.marcarDevuelto();
        return true;
    }

    public long librosDisponibles() {
        return libros.stream().filter(l -> !l.isPrestado()).count();
    }
}
