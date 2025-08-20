package com.example.clinica;

public class Paciente {
    public String nombre, apellidos, edad, sexo, contacto, padecimiento, folio;

    public Paciente(String nombre, String apellidos, String edad, String sexo,
                    String contacto, String padecimiento, String folio) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.sexo = sexo;
        this.contacto = contacto;
        this.padecimiento = padecimiento;
        this.folio = folio;
    }
}