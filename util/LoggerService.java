// util/LoggerService.java
package util;
import view.DashboardAdminFrame;
import java.sql.*;

public class LoggerService {
    public static DashboardAdminFrame dashboard;
    private static int totalAtaques = 0, totalBloqueos = 0, totalAlertas = 0;

    public void logEvent(String evento) {
        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement("INSERT INTO logs(evento, fecha) VALUES (?, NOW())")) {
            ps.setString(1, evento);
            ps.executeUpdate();

            // Lógica de contadores PRO
            if(evento.contains("Intento")) totalAtaques++;
            if(evento.contains("BLOQUEADA")) totalBloqueos++;
            if(evento.contains("ALERTA")) totalAlertas++;

            // Actualizar Interfaz en tiempo real
            if (dashboard != null) {
                dashboard.addLog(evento);
                dashboard.updateMetrics(totalAtaques, totalBloqueos, totalAlertas);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}