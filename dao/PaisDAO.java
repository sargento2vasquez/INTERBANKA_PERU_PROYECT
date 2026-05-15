package dao;

import util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaisDAO {

    public void insertarPais(String nombre, String codigo) {
        String sql = "INSERT INTO paises (nombre, codigo_iso) VALUES (?, ?)";
        try (Connection cn = ConexionBD.conectar();
        PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, codigo);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Object[]> listarPaises() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT * FROM paises";
        try (Connection cn = ConexionBD.conectar(); Statement st = cn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Object[]{rs.getInt("id"), rs.getString("nombre"), rs.getString("codigo_iso")});
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    public void insertarIP(String ip, int paisId) {
        String sql = "INSERT INTO ips_simulador (direccion_ip, pais_id) VALUES (?, ?)";
        try (Connection cn = ConexionBD.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, ip);
            ps.setInt(2, paisId);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Object[]> listarIpsPorPais(int paisId) {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id, direccion_ip FROM ips_simulador WHERE pais_id = ?";
        try (Connection cn = ConexionBD.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, paisId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Object[]{rs.getInt("id"), rs.getString("direccion_ip")});
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }
    
    public void eliminarIP(int id) {
        try (Connection cn = ConexionBD.conectar(); PreparedStatement ps = cn.prepareStatement("DELETE FROM ips_simulador WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
    public List<String[]> obtenerIpsParaSimulacion() {
    List<String[]> lista = new ArrayList<>();
    String sql = "SELECT p.nombre, i.direccion_ip FROM ips_simulador i " +
                 "JOIN paises p ON i.pais_id = p.id";
    try (Connection cn = util.ConexionBD.conectar();
         Statement st = cn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {
        while (rs.next()) {
            lista.add(new String[]{ rs.getString("nombre"), rs.getString("direccion_ip") });
        }
    } catch (Exception e) { e.printStackTrace(); }
    return lista;
}
}