package modelo;

public class Usuario {
    private String username;
    @SuppressWarnings("unused")
	private String password;
    private String rol;
    private String estado;

    public Usuario() {}
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }    
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}