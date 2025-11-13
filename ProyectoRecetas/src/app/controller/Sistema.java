package app.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

import app.dao.ConexionMySQL;
import app.dao.PacienteDAO;
import app.dao.SolicitudDAO;
import app.exception.DataValidationException;
import app.exception.NotFoundException;
import app.model.Medica;
import app.model.Paciente;
import app.model.Receta;
import app.model.Secretaria;
import app.model.Solicitud;

public class Sistema {

    private Scanner sc;
    private PacienteDAO pacienteDAO;
    private SolicitudDAO solicitudDAO;

    public Sistema() {
        sc = new Scanner(System.in);
        pacienteDAO = new PacienteDAO();
        solicitudDAO = new SolicitudDAO();
    }

    public void iniciar() {
        System.out.println("\n--- SISTEMA DE GESTION DE RECETAS ---");
        int opcion = -1;
        while (opcion != 0) {
            try {
                System.out.println("\n1. Menu Secretaria");
                System.out.println("2. Menu Medica");
                System.out.println("3. Consultas");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1 -> menuSecretaria();
                    case 2 -> menuMedica();
                    case 3 -> menuConsultas();
                    case 0 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("Opción inválida.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void menuSecretaria() throws SQLException {
        Secretaria sec = new Secretaria("Laura", "Sosa");
        System.out.println("\n--- MENU SECRETARIA ---");
        sec.saludar();

        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n1. Registrar paciente");
            System.out.println("2. Registrar solicitud");
            System.out.println("3. Listar solicitudes pendientes");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> registrarPaciente();
                case 2 -> registrarSolicitud();
                case 3 -> listarSolicitudes("PENDIENTE");
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void menuMedica() throws SQLException {
        Medica medica = new Medica("Carolina", "Pérez");
        System.out.println("\n--- MENU MEDICA ---");
        medica.saludar();

        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n1. Ver solicitudes pendientes");
            System.out.println("2. Confeccionar receta");
            System.out.println("0. Volver");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1 -> listarSolicitudes("PENDIENTE");
                case 2 -> confeccionarReceta();
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private void menuConsultas() throws SQLException {
        System.out.println("\n--- MENU CONSULTAS ---");
        System.out.println("1. Ver todas las solicitudes");
        System.out.println("2. Buscar solicitudes por paciente");
        System.out.println("0. Volver");
        System.out.print("Seleccione una opción: ");
        int opcion = Integer.parseInt(sc.nextLine());

        switch (opcion) {
            case 1 -> listarSolicitudes(null);
            case 2 -> buscarSolicitudesPorPaciente();
            case 0 -> System.out.println("Volviendo al menú principal...");
            default -> System.out.println("Opción inválida.");
        }
    }

    // ==== Métodos funcionales ====

    private void registrarPaciente() throws SQLException {
        System.out.print("Ingrese DNI: ");
        String dni = sc.nextLine();
        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese apellido: ");
        String apellido = sc.nextLine();

        try {
            Paciente paciente = new Paciente(dni, nombre, apellido);
            pacienteDAO.insertar(paciente);
            System.out.println("Paciente registrado correctamente.");
        } catch (DataValidationException e) {
            System.out.println("Error de validación: " + e.getMessage());
        }
    }

    private void registrarSolicitud() throws SQLException {
        System.out.print("Ingrese DNI del paciente: ");
        String dni = sc.nextLine();

        Paciente paciente = pacienteDAO.buscarPorDni(dni);
        if (paciente == null) {
            System.out.println("Paciente no registrado. Regístrelo primero.");
            return;
        }

        System.out.print("Ingrese medicamento: ");
        String medicamento = sc.nextLine();

        Solicitud s = new Solicitud();
        s.setDniPaciente(dni);
        s.setMedicamento(medicamento);
        s.setEstado("PENDIENTE");

        solicitudDAO.insertar(s);
        System.out.println("Solicitud registrada en la base de datos.");
    }

    private void listarSolicitudes(String estado) throws SQLException {
        ArrayList<Solicitud> lista;
        if (estado == null)
            lista = solicitudDAO.listarTodas();
        else
            lista = solicitudDAO.listarPorEstado(estado);

        if (lista.isEmpty()) {
            System.out.println("No hay solicitudes para mostrar.");
        } else {
            for (Solicitud s : lista) {
                System.out.println(s);
            }
        }
    }

    private void buscarSolicitudesPorPaciente() throws SQLException {
        System.out.print("Ingrese DNI del paciente: ");
        String dni = sc.nextLine();

        ArrayList<Solicitud> lista = solicitudDAO.listarPorDni(dni);
        if (lista.isEmpty()) {
            System.out.println("No hay solicitudes para este paciente.");
        } else {
            for (Solicitud s : lista) {
                System.out.println(s);
            }
        }
    }

    private void confeccionarReceta() throws SQLException {
        System.out.print("Ingrese ID de la solicitud: ");
        int id = Integer.parseInt(sc.nextLine());

        Solicitud solicitud = solicitudDAO.buscarPorId(id);
        if (solicitud == null) {
            System.out.println("Solicitud no encontrada.");
            return;
        }

        System.out.print("Ingrese texto de la receta: ");
        String texto = sc.nextLine();

        Receta receta = new Receta(id, texto);
        solicitudDAO.actualizarReceta(receta);
        System.out.println("Receta emitida y estado actualizado a 'EMITIDA'.");
    }
}
