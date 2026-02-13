package com.mycompany.modelo;

import java.sql.Timestamp;

public class Usuario {
    // Atributos
    private int id;
    private String nombre;
    private int edad;
    private String sexo;
    private double estatura;
    private double peso;
    private double cadera;
    private double iac;
    private Timestamp fecha;

    // Constructor vacío
    public Usuario() {
    }

    // Constructor para registrar
    public Usuario(String nombre, int edad, String sexo, double estatura, double peso, double cadera) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.estatura = estatura;
        this.peso = peso;
        this.cadera = cadera;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public double getEstatura() { return estatura; }
    public void setEstatura(double estatura) { this.estatura = estatura; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getCadera() { return cadera; }
    public void setCadera(double cadera) { this.cadera = cadera; }

    public double getIac() { return iac; }
    public void setIac(double iac) { this.iac = iac; }

    public Timestamp getFecha() { return fecha; }
    public void setFecha(Timestamp fecha) { this.fecha = fecha; }
}