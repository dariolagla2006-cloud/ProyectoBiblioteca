/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobiblioteca;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class Usuario {
    private int cedula;
    private String nombre;
    private int edad;
    private String direccionDomicilio;

    public Usuario(int cedula, String nombre, int edad, String direccionDomicilio) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
        this.direccionDomicilio = direccionDomicilio;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccionDomicilio() {
        return direccionDomicilio;
    }

    public void setDireccionDomicilio(String direccionDomicilio) {
        this.direccionDomicilio = direccionDomicilio;
    }
    
    

   
  
}
    

