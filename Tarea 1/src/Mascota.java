public class Mascota {
    private String id;
    private String nombre;
    private String tipo;
    private String estado;
    private DispositivoLocalizacion dispositivo; // Relación 1 a 1 [cite: 59]

    public Mascota() {}
    
    public Mascota(String id, String nombre, String tipo, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.estado = estado;
    }

    // Getters y Setters [cite: 81]
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public DispositivoLocalizacion getDispositivo() { return dispositivo; }
    public void setDispositivo(DispositivoLocalizacion dispositivo) { this.dispositivo = dispositivo; }

    @Override
    public String toString() { // [cite: 97]
        String infoDisp = (dispositivo != null) ? dispositivo.getCodigo() : "Sin dispositivo";
        return "Mascota: " + nombre + " (" + tipo + ") | Disp: " + infoDisp;
    }
}