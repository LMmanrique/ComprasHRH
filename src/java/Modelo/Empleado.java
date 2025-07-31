
package Modelo;

import java.sql.Timestamp;

/**
 * JavaBean para la tabla empleado
 * Información personal y profesional de empleados del hospital
 */
public class Empleado {
    // Campos principales (NOT NULL)
    private int idempleado;
    private String nombre;
    
    // Campos opcionales (pueden ser NULL)
    private String sexo; // M o F
    private String cui; // Código Único de Identificación
    private String telefono;
    private String correo;
    private String colegiado; // Número de colegiado profesional
    private Integer idusuario; // FK a tabla usuario
    private Timestamp fechaCreacion;
    private Timestamp ultimaActualizacion;
    
    // Constructor vacío
    public Empleado() {
    }
    
    // Constructor con parámetros principales
    public Empleado(String nombre) {
        this.nombre = nombre;
    }
    
    // Constructor completo
    public Empleado(int idempleado, String nombre, String sexo, String cui, String telefono,
                    String correo, String colegiado, Integer idusuario, Timestamp fechaCreacion,
                    Timestamp ultimaActualizacion) {
        this.idempleado = idempleado;
        this.nombre = nombre;
        this.sexo = sexo;
        this.cui = cui;
        this.telefono = telefono;
        this.correo = correo;
        this.colegiado = colegiado;
        this.idusuario = idusuario;
        this.fechaCreacion = fechaCreacion;
        this.ultimaActualizacion = ultimaActualizacion;
    }
    
    // Getters y Setters
    public int getIdempleado() {
        return idempleado;
    }
    
    public void setIdempleado(int idempleado) {
        this.idempleado = idempleado;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getSexo() { // Puede ser null
        return sexo;
    }
    
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    
    public String getCui() { // Puede ser null
        return cui;
    }
    
    public void setCui(String cui) {
        this.cui = cui;
    }
    
    public String getTelefono() { // Puede ser null
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getCorreo() { // Puede ser null
        return correo;
    }
    
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    public String getColegiado() { // Puede ser null
        return colegiado;
    }
    
    public void setColegiado(String colegiado) {
        this.colegiado = colegiado;
    }
    
    public Integer getIdusuario() { // Puede ser null
        return idusuario;
    }
    
    public void setIdusuario(Integer idusuario) {
        this.idusuario = idusuario;
    }
    
    public Timestamp getFechaCreacion() { // Puede ser null
        return fechaCreacion;
    }
    
    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    public Timestamp getUltimaActualizacion() { // Puede ser null
        return ultimaActualizacion;
    }
    
    public void setUltimaActualizacion(Timestamp ultimaActualizacion) {
        this.ultimaActualizacion = ultimaActualizacion;
    }
    
    @Override
    public String toString() {
        return "Empleado{" +
                "idempleado=" + idempleado +
                ", nombre='" + nombre + '\'' +
                ", sexo='" + sexo + '\'' +
                ", cui='" + cui + '\'' +
                ", telefono='" + telefono + '\'' +
                ", correo='" + correo + '\'' +
                ", colegiado='" + colegiado + '\'' +
                ", idusuario=" + idusuario +
                ", fechaCreacion=" + fechaCreacion +
                ", ultimaActualizacion=" + ultimaActualizacion +
                '}';
    }
}
