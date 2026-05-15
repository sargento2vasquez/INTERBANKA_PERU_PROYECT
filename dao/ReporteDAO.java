// dao/ReporteDAO.java
package dao;

import util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ReporteDAO {

    public void guardarReporte(

        int ataques,
        int bloqueos

    ){

        try{

            Connection cn =
                ConexionBD.conectar();

            String sql =
            "INSERT INTO reportes(totalAtaques,totalBloqueos,fecha) VALUES (?,?,NOW())";

            PreparedStatement ps =
                cn.prepareStatement(sql);

            ps.setInt(1, ataques);
            ps.setInt(2, bloqueos);

            ps.executeUpdate();

            cn.close();

        }catch(Exception e){

            System.out.println("Error reporte");
        }
    }
    
    
}