package view;

import dao.UsuarioDAO;
import model.Usuario;
import util.RefreshManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.util.List;

public class UsuariosFrame
extends JFrame
implements RefreshManager.RefreshListener {

    JTextField txtUser;
    JTextField txtRol;
    JPasswordField txtPass;

    JButton btnAgregar;
    JButton btnEliminar;
    JButton btnListar;

    JTable tabla;

    DefaultTableModel modelo;

    UsuarioDAO dao =
        new UsuarioDAO();

    public UsuariosFrame(){

        RefreshManager.addListener(this);

        setTitle("GESTION USUARIOS");

        setSize(900,500);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel top = new JPanel();

        txtUser = new JTextField(10);
        txtPass = new JPasswordField(10);
        txtRol = new JTextField(10);

        btnAgregar =
            new JButton("AGREGAR");

        btnEliminar =
            new JButton("ELIMINAR");

        btnListar =
            new JButton("LISTAR");

        top.add(new JLabel("Usuario"));
        top.add(txtUser);

        top.add(new JLabel("Password"));
        top.add(txtPass);

        top.add(new JLabel("Rol"));
        top.add(txtRol);

        top.add(btnAgregar);
        top.add(btnEliminar);
        top.add(btnListar);

        add(top,BorderLayout.NORTH);

        modelo =
            new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("USERNAME");
        modelo.addColumn("ROL");

        tabla =
            new JTable(modelo);

        add(
            new JScrollPane(tabla),
            BorderLayout.CENTER
        );

        btnListar.addActionListener(
            e -> listar()
        );

        btnAgregar.addActionListener(
            e -> agregar()
        );

        btnEliminar.addActionListener(
            e -> eliminar()
        );

        listar();
    }

    public void listar(){

        modelo.setRowCount(0);

        List<Usuario> lista =
            dao.listar();

        for(Usuario u : lista){

            modelo.addRow(
                new Object[]{

                    u.getId(),
                    u.getUsername(),
                    u.getRol()
                }
            );
        }
    }

    public void agregar(){

        Usuario u =
            new Usuario();

        u.setUsername(
            txtUser.getText()
        );

        u.setPasswordHash(
            new String(
                txtPass.getPassword()
            )
        );

        u.setRol(
            txtRol.getText()
        );

        dao.insertar(u);

        RefreshManager.notifyAllListeners();

        JOptionPane.showMessageDialog(
            null,
            "USUARIO AGREGADO"
        );
    }

    public void eliminar(){

        int fila =
            tabla.getSelectedRow();

        if(fila >= 0){

            int id =
                Integer.parseInt(

                    modelo.getValueAt(
                        fila,
                        0
                    ).toString()
                );

            dao.eliminar(id);

            RefreshManager.notifyAllListeners();

            JOptionPane.showMessageDialog(
                null,
                "USUARIO ELIMINADO"
            );
        }
    }

    @Override
    public void refresh(){

        listar();
    }
}