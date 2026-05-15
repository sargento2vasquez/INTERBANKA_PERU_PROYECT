package view;

import dao.AlertaDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AlertasFrame extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private AlertaDAO alertaDAO;

    public AlertasFrame() {
        alertaDAO = new AlertaDAO();
        setTitle("CENTRO DE ALERTAS SOC");
        setSize(850, 450);
        setLocationRelativeTo(null);

        String columnas[] = {"ID", "IP ORIGEN", "MENSAJE", "SEVERIDAD", "FECHA"};
        
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JButton btnRefrescar = new JButton("REFRESCAR ALERTAS");
        btnRefrescar.addActionListener(e -> {
            System.out.println("[UI] Solicitando recarga de alertas...");
            cargarDatos();
        });
        add(btnRefrescar, BorderLayout.SOUTH);

        cargarDatos();
    }

    public void cargarDatos() {
        try {
            modelo.setRowCount(0); 
            List<Object[]> datos = alertaDAO.listarAlertas();
            
            if (datos.isEmpty()) {
               System.out.println("DEBUG: Se han recuperado " + datos.size() + " alertas de la DB.");
            }

            for (Object[] fila : datos) {
                modelo.addRow(fila);
            }
        } catch (Exception e) {
            System.err.println("[UI ERROR] Error al llenar la tabla: " + e.getMessage());
        }
    }
}