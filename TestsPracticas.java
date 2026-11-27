import java.util.ArrayList;
import java.util.List;

import Practicas.*;

// Pruebas de las prácticas adicionales (Tests.java no se modifica)
public class TestsPracticas {
    static int fallas = 0;

    static void verificar(boolean condicion, String nombre) {
        if (!condicion) {
            fallas++;
            System.out.println("FALLA: " + nombre);
        }
    }

    static boolean lanzaExcepcion(Runnable r) {
        try {
            r.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    public static void main(String[] args) {
        // Encapsulamiento
        CuentaBancaria cuenta = new CuentaBancaria("Ana", 100);
        verificar(cuenta.depositar(50) && cuenta.getSaldo() == 150, "depósito válido");
        verificar(!cuenta.depositar(-10) && cuenta.getSaldo() == 150, "depósito negativo rechazado");
        verificar(!cuenta.retirar(500) && cuenta.getSaldo() == 150, "retiro mayor al saldo rechazado");
        verificar(cuenta.retirar(50) && cuenta.getSaldo() == 100, "retiro válido");

        // Abstracción
        Figura circulo = new Circulo(1);
        Figura rectangulo = new Rectangulo(2, 3);
        verificar(Math.abs(circulo.calcularArea() - Math.PI) < 1e-9, "área del círculo");
        verificar(rectangulo.calcularArea() == 6, "área del rectángulo");
        verificar(lanzaExcepcion(() -> new Circulo(0)), "radio inválido");
        verificar(lanzaExcepcion(() -> new Rectangulo(-1, 2)), "base inválida");

        // Herencia
        Vehiculo auto = new Automovil("Mazda", "2", 4);
        Vehiculo moto = new Motocicleta("Yamaha", "V-Star", 250);
        verificar(auto.mostrarInformacion().contains("Mazda 2"), "información del automóvil");
        verificar(moto.mostrarInformacion().contains("250 cc"), "información de la motocicleta");

        // Polimorfismo
        List<Notificacion> notificaciones = new ArrayList<>();
        notificaciones.add(new NotificacionCorreo("ana@escuela.edu"));
        notificaciones.add(new NotificacionConsola());
        List<String> salidas = new ArrayList<>();
        for (Notificacion n : notificaciones) {
            salidas.add(n.enviar("Hola"));
        }
        verificar(salidas.get(0).startsWith("Correo") && salidas.get(1).startsWith("Consola"), "notificaciones polimórficas");

        // Integración
        Biblioteca biblioteca = new Biblioteca();
        Libro a = new Libro("A", "x"), b = new Libro("B", "y"), c = new Libro("C", "z");
        biblioteca.agregarLibro(a);
        biblioteca.agregarLibro(b);
        biblioteca.agregarLibro(c);
        Usuario estudiante = new Estudiante("Ana");
        Usuario profesor = new Profesor("Luis");
        verificar(biblioteca.prestar(a, estudiante) && biblioteca.prestar(b, estudiante), "estudiante pide 2 libros");
        verificar(!biblioteca.prestar(c, estudiante), "estudiante no puede pedir un tercer libro");
        verificar(!biblioteca.prestar(a, profesor), "un libro prestado no se presta otra vez");
        verificar(biblioteca.prestar(c, profesor), "profesor pide un libro");
        verificar(biblioteca.devolver(a, estudiante) && biblioteca.librosDisponibles() == 1, "devolución");
        verificar(profesor.diasPrestamo() > estudiante.diasPrestamo(), "reglas distintas por tipo de usuario");

        System.out.println(fallas == 0);
    }
}
