package app.model;

// Clase abstracta base para los distintos tipos de usuario del sistema
public abstract class Usuario {
    protected String nombre;
    protected String apellido;

    public Usuario() {}

    public Usuario(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    // Método abstracto que será implementado por las subclases
    public abstract void saludar();
}
