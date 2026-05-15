package dao;

import model.Usuario;
import util.ConexionBD;
import util.HashUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public boolean login(
        String username,
        String password
    ){

        try{

            Connection cn =
                ConexionBD.conectar();

            String sql =
            "SELECT * FROM usuarios WHERE username=? AND passwordHash=?";

            PreparedStatement ps =
                cn.prepareStatement(sql);

            ps.setString(1, username);

            ps.setString(
                2,
                HashUtil.sha256(password)
            );

            ResultSet rs =
                ps.executeQuery();

            return rs.next();

        }catch(Exception e){

            return false;
        }
    }

    // AGREGAR USUARIO
    public void insertar(Usuario u){

        try{

            Connection cn =
                ConexionBD.conectar();

            String sql =
            "INSERT INTO usuarios(username,passwordHash,rol) VALUES (?,?,?)";

            PreparedStatement ps =
                cn.prepareStatement(sql);

            ps.setString(
                1,
                u.getUsername()
            );

            ps.setString(
                2,
                HashUtil.sha256(
                    u.getPasswordHash()
                )
            );

            ps.setString(
                3,
                u.getRol()
            );

            ps.executeUpdate();

            cn.close();

        }catch(Exception e){

            System.out.println(
                "Error insertar usuario"
            );
        }
    }

    // LISTAR
    public List<Usuario> listar(){

        List<Usuario> lista =
            new ArrayList<>();

        try{

            Connection cn =
                ConexionBD.conectar();

            String sql =
            "SELECT * FROM usuarios";

            PreparedStatement ps =
                cn.prepareStatement(sql);

            ResultSet rs =
                ps.executeQuery();

            while(rs.next()){

                Usuario u =
                    new Usuario();

                u.setId(
                    rs.getInt("id")
                );

                u.setUsername(
                    rs.getString("username")
                );

                u.setRol(
                    rs.getString("rol")
                );

                lista.add(u);
            }

            cn.close();

        }catch(Exception e){

            System.out.println(
                "Error listar"
            );
        }

        return lista;
    }

    // ELIMINAR
    public void eliminar(int id){

        try{

            Connection cn =
                ConexionBD.conectar();

            String sql =
            "DELETE FROM usuarios WHERE id=?";

            PreparedStatement ps =
                cn.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

            cn.close();

        }catch(Exception e){

            System.out.println(
                "Error eliminar"
            );
        }
    }
}