package app.dao;

import java.sql.*;
import java.util.ArrayList;

import app.model.Receta;
import app.model.Solicitud;

public class SolicitudDAO {

    public void insertar(Solicitud s) throws SQLException {
        Connection conn = ConexionMySQL.getConexion();
        String sql = "INSERT INTO solicitudes (dni_paciente, medicamento, estado) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, s.getDniPaciente());
        ps.setString(2, s.getMedicamento());
        ps.setString(3, s.getEstado());
        ps.executeUpdate();
    }

    public ArrayList<Solicitud> listarPorEstado(String estado) throws SQLException {
        Connection conn = ConexionMySQL.getConexion();
        String sql = "SELECT * FROM solicitudes WHERE estado = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, estado);
        ResultSet rs = ps.executeQuery();

        ArrayList<Solicitud> lista = new ArrayList<>();
        while (rs.next()) {
            Solicitud s = new Solicitud();
            s.setId(rs.getInt("id"));
            s.setDniPaciente(rs.getString("dni_paciente"));
            s.setMedicamento(rs.getString("medicamento"));
            s.setEstado(rs.getString("estado"));
            s.setRecetaTexto(rs.getString("receta_texto"));
            lista.add(s);
        }
        return lista;
    }

    public ArrayList<Solicitud> listarTodas() throws SQLException {
        Connection conn = ConexionMySQL.getConexion();
        String sql = "SELECT * FROM solicitudes";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        ArrayList<Solicitud> lista = new ArrayList<>();
        while (rs.next()) {
            Solicitud s = new Solicitud();
            s.setId(rs.getInt("id"));
            s.setDniPaciente(rs.getString("dni_paciente"));
            s.setMedicamento(rs.getString("medicamento"));
            s.setEstado(rs.getString("estado"));
            s.setRecetaTexto(rs.getString("receta_texto"));
            lista.add(s);
        }
        return lista;
    }

    public ArrayList<Solicitud> listarPorDni(String dni) throws SQLException {
        Connection conn = ConexionMySQL.getConexion();
        String sql = "SELECT * FROM solicitudes WHERE dni_paciente = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, dni);
        ResultSet rs = ps.executeQuery();

        ArrayList<Solicitud> lista = new ArrayList<>();
        while (rs.next()) {
            Solicitud s = new Solicitud();
            s.setId(rs.getInt("id"));
            s.setDniPaciente(rs.getString("dni_paciente"));
            s.setMedicamento(rs.getString("medicamento"));
            s.setEstado(rs.getString("estado"));
            s.setRecetaTexto(rs.getString("receta_texto"));
            lista.add(s);
        }
        return lista;
    }

    public Solicitud buscarPorId(int id) throws SQLException {
        Connection conn = ConexionMySQL.getConexion();
        String sql = "SELECT * FROM solicitudes WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Solicitud s = new Solicitud();
            s.setId(rs.getInt("id"));
            s.setDniPaciente(rs.getString("dni_paciente"));
            s.setMedicamento(rs.getString("medicamento"));
            s.setEstado(rs.getString("estado"));
            s.setRecetaTexto(rs.getString("receta_texto"));
            return s;
        }
        return null;
    }

    public void actualizarReceta(Receta r) throws SQLException {
        Connection conn = ConexionMySQL.getConexion();
        String sql = "UPDATE solicitudes SET receta_texto = ?, estado = 'EMITIDA' WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, r.getTexto());
        ps.setInt(2, r.getIdSolicitud());
        ps.executeUpdate();
    }
}
