package app.model;

public class Secretaria extends Usuario {

    public Secretaria(String nombre, String apellido) {
        super(nombre, apellido);
    }

    @Override
    public void saludar() {
        System.out.println("Hola, soy la secretaria " + nombre + " " + apellido + ".");
    }

    @Override
    public String toString() {
        return "Secretaria: " + nombre + " " + apellido;
    }
}
