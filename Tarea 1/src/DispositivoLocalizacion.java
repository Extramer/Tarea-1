import java.util.ArrayList;

public class DispositivoLocalizacion {
    private String codigo;
    private String estado;
    private ArrayList<RegistroUbicacion> ubicaciones; // Relación 1 a muchos [cite: 61]

    public DispositivoLocalizacion() { this.ubicaciones = new ArrayList<>(); }
    
    public DispositivoLocalizacion(String codigo, String estado) {
        this.codigo = codigo;
        this.estado = estado;
        this.ubicaciones = new ArrayList<>();
    }

    // Uso de sobrecarga de métodos exigido en la rúbrica [cite: 82]
    public void agregarUbicacion(RegistroUbicacion r) { 
        ubicaciones.add(r); 
    }
    
    public void agregarUbicacion(String id, String loc) { 
        ubicaciones.add(new RegistroUbicacion(id, "Ahora", loc)); 
    }

    // Getters y Setters [cite: 81]
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public ArrayList<RegistroUbicacion> getUbicaciones() { return ubicaciones; }

    @Override
    public String toString() { // [cite: 97]
        return "Dispositivo: " + codigo + " | Estado: " + estado;
    }
}