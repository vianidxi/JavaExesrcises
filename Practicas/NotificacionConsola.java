package Practicas;

public class NotificacionConsola implements Notificacion {
    @Override
    public String enviar(String mensaje) {
        String salida = "Consola: " + mensaje;
        System.out.println(salida);
        return salida;
    }
}
