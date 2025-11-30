/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobiblioteca;

/**
 *
 * @author USER
 */
public class Libro extends ArchivosBiblioteca implements IPrestamo {
    
    
     public Libro(String titulo, String autor, int añoPublicacion) {
        super(titulo, autor, añoPublicacion);
    }
    
    
    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 5.0;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("LIBRO:");
        System.out.println("Título: " +titulo);
        System.out.println("Autor: " +autor);
        System.out.println("Año: " +añoPublicacion);
        if (disponible == true) {
            System.out.println("Estado: Disponible");
        } else {
            System.out.println("Estado: Prestado");
        }
    }

    @Override
    public void Prestar() throws Exception {
        if (disponible == false) {
            throw new Exception("El libro ya está prestado.");
        }
        disponible = false;
        }

    @Override
    public void Devolver() {
        disponible = true;
        }
    
    
    
    
 }



    

