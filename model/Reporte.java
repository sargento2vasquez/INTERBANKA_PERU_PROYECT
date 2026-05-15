// model/Reporte.java
package model;

public class Reporte {

    private int id;
    private int totalAtaques;
    private int totalBloqueos;
    private String fecha;

    public Reporte(){}

    public Reporte(
        int id,
        int totalAtaques,
        int totalBloqueos,
        String fecha
    ){

        this.id = id;
        this.totalAtaques = totalAtaques;
        this.totalBloqueos = totalBloqueos;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public int getTotalAtaques() {
        return totalAtaques;
    }

    public int getTotalBloqueos() {
        return totalBloqueos;
    }

    public String getFecha() {
        return fecha;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTotalAtaques(int totalAtaques) {
        this.totalAtaques = totalAtaques;
    }

    public void setTotalBloqueos(int totalBloqueos) {
        this.totalBloqueos = totalBloqueos;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}