/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobiblioteca;

/**
 *
 * @author USER
 */
public class Prestamo {

    private String nombreUsuario;
    private String nombreArchivo;
    private String fechaPrestamo;
    private String fechaDevolucion;
    private double multa;

    public Prestamo(String nombreUsuario, String nombreArchivo, String fechaPrestamo) {
        this.nombreUsuario = nombreUsuario;
        this.nombreArchivo = nombreArchivo;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = "Aún no devuelto";
        this.multa = 0;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(String fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public double getMulta() {
        return multa;
    }

    public void setMulta(double multa) {
        this.multa = multa;
    }
    
    
    public void mostrarPrestamo() {
        System.out.println(" | Usuario: " + nombreUsuario);
        System.out.println(" | Archivo: " + nombreArchivo);
        System.out.println(" | Préstamo: " + fechaPrestamo);
        System.out.println(" | Devolucion: " + fechaDevolucion);
        System.out.println(" | Multa: $" + multa);
    }
    
}
    