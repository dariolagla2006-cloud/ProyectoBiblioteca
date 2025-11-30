/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobiblioteca;

/**
 *
 * @author USER
 */
public class Tesis extends ArchivosBiblioteca {

    public Tesis(String titulo, String autor, int añoPublicPublication) {
        super(titulo, autor, añoPublicPublication);
        this.disponible = false; // Tesis no se presta
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 15.0;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("TESIS:");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año: " + añoPublicacion);
        System.out.println("Solo se puede consultar");
    }

   
    
}
