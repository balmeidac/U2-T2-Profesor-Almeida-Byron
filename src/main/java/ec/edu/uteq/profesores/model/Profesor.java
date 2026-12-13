package ec.edu.uteq.profesores.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "profesores")
public class Profesor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 10)
    private String cedula;
    @Column(nullable = false)
    private String nombres;
    @Column(nullable = false)
    private String apellidos;
    @Column(nullable = false)
    private String correo;
    @Column(nullable = false)
    private String especialidad;
    @Column(name = "horas_semanales", nullable = false)
    private Integer horasSemanales;
    @Column(name = "fecha_contratacion", nullable = false)
    private LocalDate fechaContratacion;
    @Column(nullable = false)
    private boolean estado = true;

    public Profesor() {}
    public Long getId() { return id; }
    public String getCedula() { return cedula; }
    public void setCedula(String v) { cedula = v; }
    public String getNombres() { return nombres; }
    public void setNombres(String v) { nombres = v; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String v) { apellidos = v; }
    public String getCorreo() { return correo; }
    public void setCorreo(String v) { correo = v; }
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String v) { especialidad = v; }
    public Integer getHorasSemanales() { return horasSemanales; }
    public void setHorasSemanales(Integer v) { horasSemanales = v; }
    public LocalDate getFechaContratacion() { return fechaContratacion; }
    public void setFechaContratacion(LocalDate v) { fechaContratacion = v; }
    public boolean isEstado() { return estado; }
    public void setEstado(boolean v) { estado = v; }
}

