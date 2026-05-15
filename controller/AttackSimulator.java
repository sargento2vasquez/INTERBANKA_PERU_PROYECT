package controller;

import dao.PaisDAO;
import java.util.List;
import java.util.Random;
import javax.swing.Timer;

public class AttackSimulator {
    private AppSecurityManager securityCore;
    private Timer timer;
    private PaisDAO paisDAO = new PaisDAO();

    public AttackSimulator(AppSecurityManager core) {
        this.securityCore = core;
    }

    public void startSimulation() {
        // 1. Obtenemos la lista de IPs y Países configurados
        // Necesitas crear este método en tu PaisDAO (te lo pongo abajo)
        List<String[]> poolDeIps = paisDAO.obtenerIpsParaSimulacion();

        if (poolDeIps.isEmpty()) {
            System.out.println("No hay vectores de ataque configurados. Usa el botón VECTOR DE ATAQUE.");
            return;
        }

        timer = new Timer(2000, e -> {
            // 2. Selecciona una combinación IP-País al azar de la DB
            String[] datos = poolDeIps.get(new Random().nextInt(poolDeIps.size()));
            String pais = datos[0];
            String ip = datos[1];

            // 3. Ejecuta la validación y el log
            securityCore.validateIP(ip);
            util.LoggerService.dashboard.addLog("INTRUSIÓN DETECTADA: [" + pais + "] desde " + ip);
        });
        timer.start();
    }

    public void stopSimulation() {
        if (timer != null) timer.stop();
    }
}