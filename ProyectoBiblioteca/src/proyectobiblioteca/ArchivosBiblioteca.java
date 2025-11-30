/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobiblioteca;

/**
 *
 * @author USER
 */
public abstract class ArchivosBiblioteca {
    protected String titulo;
    protected String autor;
    protected int añoPublicacion; 
    protected boolean disponible;
    protected boolean SePuedePrestar;

    
   
    public ArchivosBiblioteca(String titulo, String autor, int añoPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.añoPublicacion = añoPublicacion;
        this.disponible = true;
        this.SePuedePrestar =true;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    public void setAñoPublicacion(int añoPublicacion) {
        this.añoPublicacion = añoPublicacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean isSePuedePrestar() {
        return SePuedePrestar;
    }

    public void setSePuedePrestar(boolean SePuedePrestar) {
        this.SePuedePrestar = SePuedePrestar;
    }

    

   

    public abstract double calcularMulta(int diasRetraso);

    public abstract void mostrarInformacion();

   
   
    
}
