package com.example.jjvr_8s21_p4;


public class Datos {
    private String nombre;
    private int edad;
    private String correo;

    // Constructor para crear el objeto con los datos
    public Datos(String nombre, int edad, String correo) {
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
    }

    // Getters para poder leer los datos después
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getCorreo() { return correo; }
}
