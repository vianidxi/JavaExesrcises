package Exercises;

public class EspirituSanto extends Hijo {
    String apellidoReal;
    public EspirituSanto(String nombre, String apellido, String apellidoReal){
        super(nombre, apellido);
        this.apellidoReal = apellidoReal;
    }
    public Boolean pruebaParternidad(){
        // Las cadenas se comparan con equals, no con ==
        return this.apellido.equals(this.apellidoReal);
    }
}
