package view;

import controller.AppSecurityManager;
import controller.AttackSimulator;
import util.LoggerService;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class DashboardAdminFrame extends JFrame {

    private JTextArea txtConsole;
   
    private JLabel lblAtk;
    private JLabel lblBlk;
    private JLabel lblAlt;
    private TitledBorder consoleBorder;
    private AttackSimulator simulator;

    // ===== COLORES CYBER SECURITY =====
    private final Color BG_MAIN = new Color(5, 8, 15);

    private final Color SIDEBAR = new Color(8, 12, 20);

    private final Color CARD = new Color(12, 18, 30);

    private final Color CYAN = new Color(0, 255, 20);

    private final Color GREEN = new Color(57, 255, 20);

    private final Color RED = new Color(255, 70, 70);

    private final Color YELLOW = new Color(255, 196, 0);
    private final Color BUTTON_BG = new Color(20, 20, 20);

    public DashboardAdminFrame() {

        LoggerService.dashboard = this;

        AppSecurityManager securityCore = new AppSecurityManager();

        simulator = new AttackSimulator(securityCore);

        initUI();
    }

    private void initUI() {

        setTitle(" ☠ INTERBANKA CYBER DEFENSE SYSTEM ☠");

        setSize(1450, 850);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(BG_MAIN);

        setLayout(new BorderLayout());

        // =========================================================
        // TOP BAR
        // =========================================================

        JPanel topBar = new JPanel(new BorderLayout());

        topBar.setBackground(new Color(2, 5, 10));

        topBar.setPreferredSize(new Dimension(100, 55));

        topBar.setBorder(
                new MatteBorder(0, 0, 1, 0, CYAN)
        );

        JLabel title = new JLabel(
                "  ☠ INTERBANKA PERU - CYBER DEFENSE CENTER ☠"
        );

        title.setForeground(CYAN);

        title.setFont(new Font("Consolas", Font.BOLD, 20));

        JLabel status = new JLabel(
                "🟢 SECURE NETWORK ACTIVE  "
        );

        status.setForeground(GREEN);

        status.setFont(new Font("Consolas", Font.BOLD, 12));

        topBar.add(title, BorderLayout.WEST);

        topBar.add(status, BorderLayout.EAST);

        add(topBar, BorderLayout.NORTH);

        // =========================================================
        // SIDEBAR
        // =========================================================

        JPanel sidebar = new JPanel();

        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        sidebar.setPreferredSize(new Dimension(220, 0));

        sidebar.setBackground(SIDEBAR);

        sidebar.setBorder(
                new MatteBorder(0, 0, 0, 1, CYAN)
        );

        sidebar.add(Box.createVerticalStrut(20));

        JLabel logo = new JLabel("☠ CYBER CORE");

        logo.setForeground(CYAN);

        logo.setFont(new Font("Consolas", Font.BOLD, 22));

        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("ADVANCED SECURITY");

        subtitle.setForeground(new Color(120, 120, 120));

        subtitle.setFont(new Font("Consolas", Font.PLAIN, 11));

        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logo);

        sidebar.add(Box.createVerticalStrut(5));

        sidebar.add(subtitle);

        sidebar.add(Box.createVerticalStrut(30));

        JButton btnVector = createMenuButton(" VECTOR");

        JButton btnAttack = createMenuButton("ATAQUE");

        JButton btnUsers = createMenuButton("USERS");

        JButton btnBlacklist = createMenuButton("BLACKLIST");

        JButton btnAlerts = createMenuButton("ALERTAS");

        JButton btnReports = createMenuButton(" REPORTES");

        sidebar.add(btnVector);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(btnAttack);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(btnUsers);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(btnBlacklist);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(btnAlerts);
        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(btnReports);

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("🟢 SYSTEM ONLINE");

        footer.setForeground(GREEN);

        footer.setFont(new Font("Consolas", Font.BOLD, 11));

        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(footer);

        sidebar.add(Box.createVerticalStrut(20));

        add(sidebar, BorderLayout.WEST);

        // =========================================================
        // PANEL CENTRAL
        // =========================================================

        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.setBackground(BG_MAIN);

        // =========================================================
        // METRICAS
        // =========================================================

        JPanel metricsPanel = new JPanel(
                new GridLayout(1, 3, 15, 0)
        );

        metricsPanel.setBackground(BG_MAIN);

        metricsPanel.setBorder(
                new EmptyBorder(15, 15, 10, 15)
        );

        lblAtk = createMetricCard(
                "☠ ATTACKS",
                "0",
                CYAN
        );

        lblBlk = createMetricCard(
                "⛔ BLOCKED",
                "0",
                CYAN
        );

        lblAlt = createMetricCard(
                "🚨 ALERTS",
                "0",
                CYAN
        );

        metricsPanel.add(lblAtk);

        metricsPanel.add(lblBlk);

        metricsPanel.add(lblAlt);

        centerPanel.add(metricsPanel, BorderLayout.NORTH);

        // =========================================================
        // CONSOLA
        // =========================================================

        txtConsole = new JTextArea();

        txtConsole.setBackground(Color.BLACK);

        txtConsole.setForeground(GREEN);

        txtConsole.setCaretColor(GREEN);

        txtConsole.setFont(
                new Font("Consolas", Font.PLAIN, 14)
        );

        txtConsole.setEditable(false);

        txtConsole.setMargin(
                new Insets(15, 15, 15, 15)
        );

        JScrollPane scroll = new JScrollPane(txtConsole);

        consoleBorder = new TitledBorder(
        new LineBorder(RED, 1),
        " LIVE NETWORK TRAFFIC ",
        TitledBorder.LEFT,
        TitledBorder.TOP,
        new Font("Consolas", Font.BOLD, 13),
        RED
        );

        scroll.setBorder(consoleBorder);

        scroll.getViewport().setBackground(Color.BLACK);

        JPanel consolePanel = new JPanel(new BorderLayout());

        consolePanel.setBackground(BG_MAIN);

        consolePanel.setBorder(
                new EmptyBorder(10, 15, 15, 15)
        );

        consolePanel.add(scroll);

        centerPanel.add(consolePanel, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
        // ===== EFECTO PARPADEO =====

            Timer blinkTimer = new Timer(500, e -> {

            if (consoleBorder.getTitleColor().equals(RED)) {

                consoleBorder.setTitleColor(Color.BLACK);

            } else {

                consoleBorder.setTitleColor(RED);
            }

            repaint();
        });

        blinkTimer.start();

        // =========================================================
        // EVENTOS
        // =========================================================

        btnVector.addActionListener(
                e -> new GestionAtaqueFrame().setVisible(true)
        );

        btnUsers.addActionListener(
                e -> new UsuariosFrame().setVisible(true)
        );

        btnBlacklist.addActionListener(
                e -> new BlacklistFrame().setVisible(true)
        );

        btnAlerts.addActionListener(
                e -> new AlertasFrame().setVisible(true)
        );

        btnReports.addActionListener(
                e -> new ReportesFrame().setVisible(true)
        );

        btnAttack.addActionListener(e -> {

            if (btnAttack.getText().contains("ATAQUE")) {

                simulator.startSimulation();

                btnAttack.setText("🛑 DETENER");

                btnAttack.setBackground(RED);

                addLog("SIMULACIÓN DE ATAQUE INICIADA");

            } else {

                simulator.stopSimulation();

                btnAttack.setText("☠ ATAQUE");

                btnAttack.setBackground(new Color(15, 23, 42));

                addLog("SIMULACIÓN DETENIDA");
            }
        });
            
    }

    // =========================================================
    // LOGS
    // =========================================================

    public void addLog(String msg) {

        SwingUtilities.invokeLater(() -> {

            txtConsole.append(
                    "➜ root@interbanka :~$ "
                            + msg + "\n"
            );

            txtConsole.setCaretPosition(
                    txtConsole.getDocument().getLength()
            );
        });
    }

    // =========================================================
    // UPDATE METRICAS
    // =========================================================

    public void updateMetrics(int atk, int blk, int alt) {

        SwingUtilities.invokeLater(() -> {

            lblAtk.setText(
                    createMetricHTML(
                            "☠ ATTACKS",
                            atk + "",
                            RED
                    )
            );

            lblBlk.setText(
                    createMetricHTML(
                            "⛔ BLOCKED",
                            blk + "",
                            GREEN
                    )
            );

            lblAlt.setText(
                    createMetricHTML(
                            "🚨 ALERTS",
                            alt + "",
                            YELLOW
                    )
            );
        });
    }

    // =========================================================
    // BOTONES
    // =========================================================
private JButton createMenuButton(String text) {

    JButton btn = new JButton(text);

   // Color normalBg = new Color(40, 40, 40);

    Color hoverBg = new Color(0, 255, 120);

    btn.setMaximumSize(new Dimension(180, 42));

    btn.setMinimumSize(new Dimension(180, 42));

    btn.setPreferredSize(new Dimension(180, 42));

    // COLOR NORMAL
    btn.setBackground(BUTTON_BG);

    btn.setForeground(Color.black);

    btn.setFont(new Font("Consolas", Font.BOLD, 13));

    btn.setFocusPainted(false);

    btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

    btn.setContentAreaFilled(true);

    btn.setOpaque(true);

    btn.setBorder(
            new CompoundBorder(
                    new LineBorder(CYAN, 1, true),
                    new EmptyBorder(5, 10, 5, 10)
            )
    );

    btn.setAlignmentX(Component.CENTER_ALIGNMENT);

    // ===== HOVER =====
    btn.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {

            btn.setBackground(hoverBg);

            // TEXTO NEGRO
            btn.setForeground(Color.BLACK);

            btn.setBorder(
                    new LineBorder(
                            new Color(0,255,180),
                            2,
                            true
                    )
            );
        }

        
    });

    return btn;
}

    // =========================================================
    // TARJETAS
    // =========================================================

    private JLabel createMetricCard(
            String title,
            String value,
            Color color
    ) {

        JLabel lbl = new JLabel(
                createMetricHTML(title, value, color)
        );

        lbl.setHorizontalAlignment(SwingConstants.CENTER);

        lbl.setOpaque(true);

        lbl.setBackground(CARD);

        lbl.setBorder(
                new CompoundBorder(
                        new LineBorder(color, 1, true),
                        new EmptyBorder(10, 10, 10, 10)
                )
        );

        return lbl;
    }

    // =========================================================
    // HTML METRICAS
    // =========================================================

    private String createMetricHTML(
            String title,
            String value,
            Color color
    ) {

        return "<html><center>"
                + "<div style='font-size:12px;"
                + "color:" + toHex(color) + ";"
                + "font-family:Consolas;'>"
                + title
                + "</div>"

                + "<div style='font-size:28px;"
                + "font-weight:bold;"
                + "color:white;'>"
                + value
                + "</div>"

                + "</center></html>";
    }

    // =========================================================
    // COLOR HEX
    // =========================================================

    private String toHex(Color c) {

        return String.format(
                "#%02x%02x%02x",
                c.getRed(),
                c.getGreen(),
                c.getBlue()
        );
    }
}