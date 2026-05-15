// model/Alerta.java
package model;

public class Alerta {

    private int id;
    private String ipAddress;
    private String mensaje;
    private String severidad;
    private String fecha;

    public Alerta(){}

    public Alerta(
        int id,
        String ipAddress,
        String mensaje,
        String severidad,
        String fecha
    ){

        this.id = id;
        this.ipAddress = ipAddress;
        this.mensaje = mensaje;
        this.severidad = severidad;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getSeveridad() {
        return severidad;
    }

    public void setSeveridad(String severidad) {
        this.severidad = severidad;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}