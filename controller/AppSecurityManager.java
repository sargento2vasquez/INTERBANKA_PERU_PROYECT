// package controller;
package controller;

import dao.AlertaDAO;
import dao.BlacklistDAO;
import util.LoggerService;
import java.util.HashMap;
import java.util.Map;

public class AppSecurityManager {
    private Map<String, Integer> attempts = new HashMap<>();
    private final int MAX_ATTEMPTS = 3;

    private LoggerService logger = new LoggerService();
    private BlacklistDAO blacklistDAO = new BlacklistDAO();
    private AlertaDAO alertaDAO = new AlertaDAO();
    // Dentro de AppSecurityManager.java


    public synchronized void validateIP(String ip) {
        // 1. Verificar si ya está en la lista negra (Opcional: consulta rápida a DB)
        
        int total = attempts.getOrDefault(ip, 0) + 1;
        attempts.put(ip, total);

        if (total >= MAX_ATTEMPTS) {
          blacklistDAO.addIP(ip); // Carga a la base de datos
          alertaDAO.insertarAlerta(ip, "Intento de intrusión masivo", "CRITICA");
            logger.logEvent("ALERTA: IP BLOQUEADA DEFINITIVAMENTE: " + ip);
            attempts.put(ip, 0); // Reiniciar contador para esta IP
        } else {
          logger.logEvent("Intento detectado desde IP: " + ip + " [Intento " + total + "]");
        }
    }
}