package app.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import app.exception.DataValidationException;
import app.model.Paciente;

public class PacienteDAO {

    public void insertar(Paciente p) throws SQLException, DataValidationException {
        if (p.getDni() == null || p.getDni().isEmpty() ||
            p.getNombre() == null || p.getNombre().isEmpty() ||
            p.getApellido() == null || p.getApellido().isEmpty()) {
            throw new DataValidationException("Todos los campos son obligatorios.");
        }

        Connection conn = ConexionMySQL.getConexion();
        String sql = "INSERT INTO pacientes (dni, nombre, apellido) VALUES (?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, p.getDni());
        ps.setString(2, p.getNombre());
        ps.setString(3, p.getApellido());
        ps.executeUpdate();
    }

    public Paciente buscarPorDni(String dni) throws SQLException {
        Connection conn = ConexionMySQL.getConexion();
        String sql = "SELECT * FROM pacientes WHERE dni = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, dni);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Paciente p = new Paciente();
            p.setDni(rs.getString("dni"));
            p.setNombre(rs.getString("nombre"));
            p.setApellido(rs.getString("apellido"));
            return p;
        }
        return null;
    }
}
