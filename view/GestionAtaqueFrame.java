package view;

import dao.PaisDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import java.util.Random;

public class GestionAtaqueFrame extends JFrame {
    private JTable tblPaises, tblIps;
    private DefaultTableModel modPaises, modIps;
    private JTextField txtPaisNom, txtPaisCod;
    private PaisDAO paisDAO = new PaisDAO();
    private int selectedPaisId = -1;

    // Colores VS CODE
    private final Color VS_BG = new Color(30, 30, 30);
    private final Color VS_PANEL = new Color(37, 37, 38);
   // private final Color VS_BTN = new Color(61, 61, 61);
    private final Color MATRIX_GREEN = new Color(0, 255, 65);

    public GestionAtaqueFrame() {
        setTitle("CONFIGURACIÓN DE ORIGEN DE ATAQUES - SOC");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(VS_BG);
        setLayout(new BorderLayout());

        // --- PANEL SUPERIOR: AGREGAR PAÍS ---
        JPanel pnlTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        pnlTop.setBackground(VS_PANEL);
        pnlTop.setBorder(BorderFactory.createTitledBorder(null, "REGISTRAR NUEVO PAÍS", 0, 0, null, Color.WHITE));

        txtPaisNom = createField(12);
        txtPaisCod = createField(5);
        JButton btnAddPais = createBtn("GUARDAR PAÍS",(Color.GREEN) );

        pnlTop.add(new JLabel("Nombre:")).setForeground(Color.BLACK);
        pnlTop.add(txtPaisNom);
        pnlTop.add(new JLabel("Código ISO:")).setForeground(Color.BLACK);
        pnlTop.add(txtPaisCod);
        pnlTop.add(btnAddPais);

        add(pnlTop, BorderLayout.NORTH);

        // --- PANEL CENTRAL: MASTER-DETAIL ---
        JPanel pnlCenter = new JPanel(new GridLayout(1, 2, 10, 0));
        pnlCenter.setBackground(VS_BG);
        pnlCenter.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Maestro: Países
        modPaises = new DefaultTableModel(new String[]{"ID", "PAÍS", "ISO"}, 0);
        tblPaises = createTable(modPaises);
        JPanel pnlMaster = wrapTable(tblPaises, "LISTA DE PAÍSES");
        
        // Detalle: IPs
        modIps = new DefaultTableModel(new String[]{"ID", "DIRECCIÓN IP"}, 0);
        tblIps = createTable(modIps);
        JPanel pnlDetail = wrapTable(tblIps, "IPS DEL PAÍS SELECCIONADO");

        // Botones Detalle
        JPanel pnlDetBtns = new JPanel(new FlowLayout());
        pnlDetBtns.setBackground(Color.BLACK);
        JButton btnGenIp = createBtn("GENERAR IP ALEATORIA", Color.GREEN);
        JButton btnDelIp = createBtn("ELIMINAR IP",Color.RED);
        pnlDetBtns.add(btnGenIp);
        pnlDetBtns.add(btnDelIp);
        pnlDetail.add(pnlDetBtns, BorderLayout.SOUTH);

        pnlCenter.add(pnlMaster);
        pnlCenter.add(pnlDetail);
        add(pnlCenter, BorderLayout.CENTER);

        // --- LÓGICA ---
        
        // Al seleccionar un país, cargar sus IPs
        tblPaises.getSelectionModel().addListSelectionListener(e -> {
            int row = tblPaises.getSelectedRow();
            if (row != -1) {
                selectedPaisId = (int) modPaises.getValueAt(row, 0);
                cargarIps();
            }
        });

        btnAddPais.addActionListener(e -> {
            paisDAO.insertarPais(txtPaisNom.getText(), txtPaisCod.getText());
            cargarPaises();
            txtPaisNom.setText(""); txtPaisCod.setText("");
        });

        btnGenIp.addActionListener(e -> {
            if (selectedPaisId == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona un país primero");
                return;
            }
            String nuevaIp = new Random().nextInt(255) + "." + new Random().nextInt(255) + "." + new Random().nextInt(255) + "." + new Random().nextInt(255);
            paisDAO.insertarIP(nuevaIp, selectedPaisId);
            cargarIps();
        });

        btnDelIp.addActionListener(e -> {
            int row = tblIps.getSelectedRow();
            if (row != -1) {
                paisDAO.eliminarIP((int) modIps.getValueAt(row, 0));
                cargarIps();
            }
        });

        cargarPaises();
    }

    private void cargarPaises() {
        modPaises.setRowCount(0);
        for (Object[] p : paisDAO.listarPaises()) modPaises.addRow(p);
    }

    private void cargarIps() {
        modIps.setRowCount(0);
        for (Object[] i : paisDAO.listarIpsPorPais(selectedPaisId)) modIps.addRow(i);
    }

    // --- HELPERS UI ---
    private JTextField createField(int cols) {
        JTextField f = new JTextField(cols);
        f.setBackground(new Color(61, 61, 61));
        f.setForeground(Color.WHITE);
        f.setCaretColor(Color.WHITE);
        f.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        return f;
    }

    private JButton createBtn(String t, Color c) {
        JButton b = new JButton(t);
        b.setBackground(c);
        b.setForeground(Color.BLACK);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        return b;
    }

    private JTable createTable(DefaultTableModel m) {
        JTable t = new JTable(m);
        t.setBackground(Color.BLACK);
        t.setForeground(MATRIX_GREEN);
        t.setGridColor(Color.DARK_GRAY);
        t.setSelectionBackground(new Color(50, 50, 50));
        return t;
    }

    private JPanel wrapTable(JTable t, String title) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(VS_PANEL);
        JScrollPane sp = new JScrollPane(t);
        sp.getViewport().setBackground(Color.BLACK);
        p.setBorder(BorderFactory.createTitledBorder(null, title, 0, 0, null, Color.GRAY));
        p.add(sp, BorderLayout.CENTER);
        return p;
    }
}