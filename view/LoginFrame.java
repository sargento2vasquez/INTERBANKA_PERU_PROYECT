package view;

import dao.UsuarioDAO;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnLogin;

    // Paleta de colores "Hacker"
    Color bgBlack = new Color(10, 10, 10);
    Color terminalGreen = new Color(51, 255, 51);
    Font terminalFont = new Font("Monospaced", Font.BOLD, 14);

    public LoginFrame() {
        setTitle("SYSTEM LOGIN :: BLACKGUARD SOC");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla
        
        // Panel principal con fondo negro
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(bgBlack);
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(mainPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;

        // --- Usuario ---
        JLabel lblUser = new JLabel("> ROOT_USER:");
        lblUser.setForeground(terminalGreen);
        lblUser.setFont(terminalFont);
        gbc.gridy = 0;
        mainPanel.add(lblUser, gbc);

        txtUser = new JTextField();
        styleInput(txtUser);
        gbc.gridy = 1;
        mainPanel.add(txtUser, gbc);

        // --- Password ---
        JLabel lblPass = new JLabel("> ACCESS_CODE:");
        lblPass.setForeground(terminalGreen);
        lblPass.setFont(terminalFont);
        gbc.gridy = 2;
        mainPanel.add(lblPass, gbc);

        txtPass = new JPasswordField();
        styleInput(txtPass);
        gbc.gridy = 3;
        mainPanel.add(txtPass, gbc);

        // --- Botón ---
        btnLogin = new JButton("[ EXECUTE LOGIN ]");
        btnLogin.setBackground(bgBlack);
        btnLogin.setForeground(terminalGreen);
        btnLogin.setFont(terminalFont);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(new LineBorder(terminalGreen, 1));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Efecto Hover simple
        btnLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(terminalGreen);
                btnLogin.setForeground(bgBlack);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(bgBlack);
                btnLogin.setForeground(terminalGreen);
            }
        });

        gbc.gridy = 4;
        gbc.insets = new Insets(20, 5, 5, 5);
        mainPanel.add(btnLogin, gbc);

        btnLogin.addActionListener(e -> login());
    }

    private void styleInput(JTextField field) {
        field.setBackground(new Color(20, 20, 20));
        field.setForeground(Color.WHITE);
        field.setCaretColor(terminalGreen); // El palito que parpadea
        field.setFont(terminalFont);
        field.setBorder(new LineBorder(terminalGreen, 1));
    }

    public void login() {
        UsuarioDAO dao = new UsuarioDAO();
        boolean ok = dao.login(txtUser.getText(), new String(txtPass.getPassword()));

        if (ok) {
            JOptionPane.showMessageDialog(this, "ACCESS GRANTED. WELCOME TO THE GRID.");
            new DashboardAdminFrame().setVisible(true);
            dispose();
        } else {
            UIManager.put("OptionPane.background", bgBlack);
            UIManager.put("Panel.background", bgBlack);
            UIManager.put("OptionPane.messageForeground", Color.RED);
            JOptionPane.showMessageDialog(this, "CRITICAL ERROR: ACCESS DENIED", "AUTH_FAILURE", JOptionPane.ERROR_MESSAGE);
        }
    }
}
