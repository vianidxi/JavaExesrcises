package Practicas;

public class NotificacionCorreo implements Notificacion {
    private final String destinatario;

    public NotificacionCorreo(String destinatario) {
        this.destinatario = destinatario;
    }

    @Override
    public String enviar(String mensaje) {
        String salida = "Correo a " + destinatario + ": " + mensaje;
        System.out.println(salida);
        return salida;
    }
}
