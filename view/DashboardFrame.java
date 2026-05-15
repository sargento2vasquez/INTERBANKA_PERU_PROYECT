package view;

import controller.AttackSimulator;
import controller.AppSecurityManager;
import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private JTextArea area;
    // Declaramos los objetos aquí para que persistan
    private AppSecurityManager manager;
    private AttackSimulator simulator;

    public DashboardFrame() {
        // Inicializamos los componentes lógicos una sola vez
        manager = new AppSecurityManager();
        simulator = new AttackSimulator(manager);

        setTitle("SOC DASHBOARD");
        setSize(600, 400);
        setLayout(new BorderLayout());

        area = new JTextArea();
        area.setBackground(Color.BLACK);
        area.setForeground(Color.GREEN);
        add(new JScrollPane(area), BorderLayout.CENTER);

        JButton btn = new JButton("INICIAR ATAQUES");
        add(btn, BorderLayout.SOUTH);

        btn.addActionListener(e -> iniciar());
    }

    public void iniciar() {
        // Ahora el método existe y no saldrá en rojo
        simulator.stopSimulation();

        // Nota: Como attackThread corre en un hilo separado, 
        // este mensaje saldrá inmediatamente.
        area.append(">>> SIMULACIÓN INICIADA (Revisando logs...)\n");
    }
    
    // Método para que el LoggerService pueda escribir aquí
    public void escribirLog(String texto) {
        area.append(texto + "\n");
    }
}