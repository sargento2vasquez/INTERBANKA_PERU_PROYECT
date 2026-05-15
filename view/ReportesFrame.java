// view/ReportesFrame.java
package view;

import javax.swing.*;
import java.awt.*;

public class ReportesFrame extends JFrame {

    JTable tabla;

    public ReportesFrame(){

        setTitle("REPORTES SOC");

        setSize(700,400);

        setLocationRelativeTo(null);

        String columnas[] = {

            "ID",
            "ATAQUES",
            "BLOQUEOS",
            "FECHA"
        };

        String datos[][] = {};

        tabla =
            new JTable(datos,columnas);

        add(new JScrollPane(tabla));

        getContentPane().setBackground(
            new Color(245,247,250)
        );
    }
}