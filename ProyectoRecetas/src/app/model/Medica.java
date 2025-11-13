package app.model;

public class Medica extends Usuario {

    public Medica(String nombre, String apellido) {
        super(nombre, apellido);
    }

    @Override
    public void saludar() {
        System.out.println("Hola, soy la médica " + nombre + " " + apellido + ".");
    }

    @Override
    public String toString() {
        return "Médica: " + nombre + " " + apellido;
    }
}
