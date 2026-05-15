// model/Usuario.java 
package model;
public class Usuario {
    private int id; private String username, passwordHash, rol;
    public Usuario() {}
    public Usuario(int id, String u, String p, String r) { this.id=id; this.username=u; this.passwordHash=p; this.rol=r; }
    // Getters y Setters...
    public int getId() { return id; } public void setId(int id) { this.id = id; }
    public String getUsername() { return username; } public void setUsername(String username) { this.username = username; }
    public String getPasswordHash() { return passwordHash; } public void setPasswordHash(String p) { this.passwordHash = p; }
    public String getRol() { return rol; } public void setRol(String r) { this.rol = r; }
}