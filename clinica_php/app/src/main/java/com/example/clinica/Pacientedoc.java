package com.example.clinica;

public class Pacientedoc {
    private String nombre, apellidos, edad, sexo, contacto, padecimiento, folio, fechaRegistro;

    public Pacientedoc(String nombre, String apellidos, String edad, String sexo,
                       String contacto, String padecimiento, String folio, String fechaRegistro) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.sexo = sexo;
        this.contacto = contacto;
        this.padecimiento = padecimiento;
        this.folio = folio;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getEdad() { return edad; }
    public String getSexo() { return sexo; }
    public String getContacto() { return contacto; }
    public String getPadecimiento() { return padecimiento; }
    public String getFolio() { return folio; }
    public String getFechaRegistro() { return fechaRegistro; }
}
