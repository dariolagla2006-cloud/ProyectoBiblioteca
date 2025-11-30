/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobiblioteca;

/**
 *
 * @author USER
 */
public class Revista extends ArchivosBiblioteca implements IPrestamo{

     public Revista(String titulo, String autor, int añoPublicPublication) {
        super(titulo, autor, añoPublicPublication);
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 10.0;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("REVISTA:");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año: " + añoPublicacion);
        if (disponible == true) {
            System.out.println("Estado: Disponible");
        } else {
            System.out.println("Estado: Prestado");
        }
    }

    @Override
    public void Prestar() throws Exception {
        if (disponible == false) {
            throw new Exception("La revista ya está prestada.");
        }
        disponible = false;
    }

    @Override
    public void Devolver() {
        disponible = true;
    }
    
    
    
}
