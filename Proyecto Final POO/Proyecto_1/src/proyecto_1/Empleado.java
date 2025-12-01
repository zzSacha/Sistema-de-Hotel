package Proyecto_1;

public abstract class Empleado {
    private String dni;
    private String nombre;
    private String apellido;
    private String usuario;
    private String password;
    private String estado; // Activado / Desactivado

    public Empleado(String dni, String nombre, String apellido, String usuario, String password) {
        if (dni == null || dni.trim().isEmpty()) throw new IllegalArgumentException("DNI inválido");
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("Nombre inválido");
        if (apellido == null || apellido.trim().isEmpty()) throw new IllegalArgumentException("Apellido inválido");
        if (usuario == null || usuario.trim().isEmpty()) throw new IllegalArgumentException("Usuario inválido");
        if (password == null || password.length() < 4) throw new IllegalArgumentException("Contraseña muy corta");

        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.usuario = usuario;
        this.password = password;
        this.estado = "Activado";
    }

    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getUsuario() { return usuario; }
    public String getPassword() { return password; }
    public String getEstado() { return estado; }

    public void setDni(String dni) {
        if (dni == null || dni.trim().isEmpty()) throw new IllegalArgumentException("DNI inválido");
        this.dni = dni;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("Nombre inválido");
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        if (apellido == null || apellido.trim().isEmpty()) throw new IllegalArgumentException("Apellido inválido");
        this.apellido = apellido;
    }

    public void setUsuario(String usuario) {
        if (usuario == null || usuario.trim().isEmpty()) throw new IllegalArgumentException("Usuario inválido");
        this.usuario = usuario;
    }

    public void setPassword(String password) {
        if (password == null || password.length() < 4) throw new IllegalArgumentException("Contraseña muy corta");
        this.password = password;
    }

    public void setEstado(String estado) {
        if (!"Activado".equalsIgnoreCase(estado) && !"Desactivado".equalsIgnoreCase(estado)) {
            throw new IllegalArgumentException("Estado debe ser Activado o Desactivado");
        }
        this.estado = estado;
    }
}
