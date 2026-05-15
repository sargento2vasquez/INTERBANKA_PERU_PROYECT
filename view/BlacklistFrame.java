package view;

import dao.BlacklistDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BlacklistFrame extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private BlacklistDAO blacklistDAO;

    public BlacklistFrame() {
        // Inicializamos el acceso a datos
        blacklistDAO = new BlacklistDAO();

        setTitle("MONITOREO DE BLACKLIST");
        setSize(700, 450);
        setLocationRelativeTo(null);
        
        // Estilo de fondo
        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(new BorderLayout(10, 10));

        // 1. Configurar las columnas
        String columnas[] = {"ID", "DIRECCION IP", "FECHA DE BLOQUEO"};

        // 2. Usar DefaultTableModel para poder manipular los datos
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Evita que el usuario edite la tabla manualmente
            }
        };

        tabla = new JTable(modelo);
        
        // Estética básica para la tabla
        tabla.setRowHeight(25);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // 3. Botón para refrescar manualmente (Opcional pero útil)
        JButton btnRefrescar = new JButton("ACTUALIZAR DATOS");
        btnRefrescar.setBackground(new Color(30, 41, 59));
        btnRefrescar.setForeground(Color.WHITE);
        btnRefrescar.addActionListener(e -> cargarDatos());
        add(btnRefrescar, BorderLayout.SOUTH);

        // 4. Cargar los datos apenas se abra la ventana
        cargarDatos();
    }

    public void cargarDatos() {
        // Limpiar la tabla antes de cargar
        modelo.setRowCount(0);

        // Obtener la lista desde el DAO
        List<Object[]> datos = blacklistDAO.listarParaTabla();

        // Agregar cada fila al modelo de la tabla
        for (Object[] fila : datos) {
            modelo.addRow(fila);
        }
    }
}