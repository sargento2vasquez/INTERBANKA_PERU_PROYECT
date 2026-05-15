package dao;

import util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlertaDAO {

    public void insertarAlerta(String ip, String mensaje, String severidad) {
        String sql = "INSERT INTO alertas(ipAddress, mensaje, severidad, fecha) VALUES (?, ?, ?, NOW())";
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, ip);
            ps.setString(2, mensaje);
            ps.setString(3, severidad);
            ps.executeUpdate();
            System.out.println("[DB SUCCESS] Alerta insertada para IP: " + ip);

        } catch (SQLException e) {
            System.err.println("[DB ERROR - INSERT] Código: " + e.getErrorCode() + " | " + e.getMessage());
        }
    }

    public List<Object[]> listarAlertas() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT * FROM alertas ORDER BY fecha DESC";

        try (Connection cn = ConexionBD.conectar();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
               
                lista.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("ipAddress"), 
                    rs.getString("mensaje"),
                    rs.getString("severidad"),
                    rs.getTimestamp("fecha")
                });
            }
            System.out.println("[DB INFO] Se cargaron " + lista.size() + " alertas correctamente.");

        } catch (SQLException e) {
            System.err.println("------ ERROR CRÍTICO EN ALERTA DAO ------");
            System.err.println("MENSAJE: " + e.getMessage());
            System.err.println("ESTADO SQL: " + e.getSQLState());
            // Si el error es "Unknown column", te dirá cuál es la que no existe
            if (e.getMessage().contains("ipAddress")) {
                System.err.println("CONSEJO: Revisa si tu columna se llama 'ipAddress' o 'ip_address' en MySQL.");
            }
            e.printStackTrace();
        }
        return lista;
    }
}