import view.LoginFrame;

import javax.swing.UIManager;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // LOOK AND FEEL
        try {

            UIManager.setLookAndFeel(

                UIManager
                .getSystemLookAndFeelClassName()
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        // INICIAR INTERFAZ
        SwingUtilities.invokeLater(() -> {

            // MOSTRAR LOGIN
            LoginFrame login =
                new LoginFrame();

            // CENTRAR
            login.setLocationRelativeTo(null);

            // VISIBLE
            login.setVisible(true);

            System.out.println(
                "--- BLACKGUARD SOC INICIADO ---"
            );
        });
    }
}