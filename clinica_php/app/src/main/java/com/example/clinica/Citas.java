package com.example.clinica;

import java.io.Serializable;

public class Citas implements Serializable {
    private String id;
    private String nombre;
    private String apellidos;
    private String edad;
    private String sexo;
    private String contacto;
    private String padecimiento;
    private String folio;
    private String medicamento;
    private String horario;
    private String observacion;
    private String fechaRegistro;
    private String estado_actual; // nuevo campo

    public Citas(String id, String nombre, String apellidos, String edad, String sexo, String contacto,
                 String padecimiento, String folio, String medicamento, String horario, String observacion,
                 String fechaRegistro, String estado_actual) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.sexo = sexo;
        this.contacto = contacto;
        this.padecimiento = padecimiento;
        this.folio = folio;
        this.medicamento = medicamento;
        this.horario = horario;
        this.observacion = observacion;
        this.fechaRegistro = fechaRegistro;
        this.estado_actual = estado_actual;
    }

    // Getters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getEdad() { return edad; }
    public String getSexo() { return sexo; }
    public String getContacto() { return contacto; }
    public String getPadecimiento() { return padecimiento; }
    public String getFolio() { return folio; }
    public String getMedicamento() { return medicamento; }
    public String getHorario() { return horario; }
    public String getObservacion() { return observacion; }
    public String getFechaRegistro() { return fechaRegistro; }
    public String getEstado_actual() { return estado_actual; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public void setEdad(String edad) { this.edad = edad; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public void setContacto(String contacto) { this.contacto = contacto; }
    public void setPadecimiento(String padecimiento) { this.padecimiento = padecimiento; }
    public void setFolio(String folio) { this.folio = folio; }
    public void setMedicamento(String medicamento) { this.medicamento = medicamento; }
    public void setHorario(String horario) { this.horario = horario; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public void setEstado_actual(String estado_actual) { this.estado_actual = estado_actual; }
}
