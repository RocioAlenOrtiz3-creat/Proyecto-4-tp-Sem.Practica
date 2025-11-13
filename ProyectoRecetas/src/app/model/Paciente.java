package app.model;

import app.exception.DataValidationException;

public class Paciente {
    private String dni;
    private String nombre;
    private String apellido;

    public Paciente() {}

    public Paciente(String dni, String nombre, String apellido) throws DataValidationException {
        if (dni == null || dni.isEmpty() || nombre == null || nombre.isEmpty() || apellido == null || apellido.isEmpty()) {
            throw new DataValidationException("Los campos DNI, nombre y apellido son obligatorios.");
        }
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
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

    @Override
    public String toString() {
        return "Paciente [DNI=" + dni + ", Nombre=" + nombre + ", Apellido=" + apellido + "]";
    }
}
