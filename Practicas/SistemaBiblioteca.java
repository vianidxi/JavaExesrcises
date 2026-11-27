package Practicas;

// Integra los cuatro pilares: encapsulamiento (Libro, Usuario), herencia (Estudiante, Profesor),
// abstracción (Usuario) y polimorfismo (cada usuario tiene sus propias reglas de préstamo)
public class SistemaBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Libro l1 = new Libro("Cien años de soledad", "Gabriel García Márquez");
        Libro l2 = new Libro("Pedro Páramo", "Juan Rulfo");
        Libro l3 = new Libro("El laberinto de la soledad", "Octavio Paz");
        biblioteca.agregarLibro(l1);
        biblioteca.agregarLibro(l2);
        biblioteca.agregarLibro(l3);

        Usuario[] usuarios = { new Estudiante("Ana"), new Profesor("Luis") };
        for (Usuario u : usuarios) {
            System.out.println(u.getNombre() + " puede pedir " + u.limitePrestamos()
                    + " libros por " + u.diasPrestamo() + " días");
        }
        System.out.println("Préstamo a Ana: " + biblioteca.prestar(l1, usuarios[0]));
        System.out.println("Disponibles: " + biblioteca.librosDisponibles());
    }
}
