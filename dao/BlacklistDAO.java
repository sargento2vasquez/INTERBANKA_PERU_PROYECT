// dao/BlacklistDAO.java
package dao;
import util.ConexionBD;
import java.sql.*;
import java.util.*;

public class BlacklistDAO {
    public void addIP(String ip) {
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement("INSERT INTO blacklist(ipAddress, blockedAt) VALUES (?, NOW())")) {
            ps.setString(1, ip);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public List<Object[]> listarParaTabla() {
        List<Object[]> lista = new ArrayList<>();
        try (Connection cn = ConexionBD.conectar();
             ResultSet rs = cn.createStatement().executeQuery("SELECT * FROM blacklist ORDER BY blockedAt DESC")) {
            while(rs.next()) {
                lista.add(new Object[]{ rs.getInt("id"), rs.getString("ipAddress"), rs.getTimestamp("blockedAt") });
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }
}