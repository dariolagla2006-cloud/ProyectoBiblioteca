/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobiblioteca;
import java.util.ArrayList;
/**
 *
 * @author USER
 */
public class Biblioteca {
   
    private ArrayList<Usuario> usuarios;
    private ArrayList<ArchivosBiblioteca> archivos;
    private ArrayList<Prestamo> prestamos;

    public Biblioteca() {
        usuarios = new ArrayList<Usuario>();
        archivos = new ArrayList<ArchivosBiblioteca>();
        prestamos = new ArrayList<Prestamo>();
    }

    
    public void agregarUsuario(Usuario u) {
        usuarios.add(u);
    }

   
    public void agregarArchivo(ArchivosBiblioteca a) {
        archivos.add(a);
    }

    
    public void realizarPrestamo(String nombreUsuario, String tituloArchivo, String fechaPrestamo) throws Exception {

        Usuario usuarioEncontrado = null;
        ArchivosBiblioteca archivoEncontrado = null;

       
        for (Usuario u : usuarios) {
            boolean coincide = u.getNombre().equals(nombreUsuario);
            if (coincide) {
                usuarioEncontrado = u;
            }
        }

        if (usuarioEncontrado == null) {
            throw new Exception("Usuario no encontrado.");
        }

        
        for (ArchivosBiblioteca a : archivos) {
            boolean coincide = a.getTitulo().equals(tituloArchivo);
            if (coincide) {
                archivoEncontrado = a;
            }
        }

        if (archivoEncontrado == null) {
            throw new Exception("Archivo no encontrado.");
        }

        
        boolean sePuede = archivoEncontrado.isSePuedePrestar();
        if (sePuede == false) {
            throw new Exception("Este archivo no se presta.");
        }

        
        boolean disponible = archivoEncontrado.isDisponible();
        if (disponible == false) {
            throw new Exception("El archivo ya está prestado.");
        }

        
        archivoEncontrado.setDisponible(false);

       
        Prestamo p = new Prestamo(nombreUsuario, tituloArchivo, fechaPrestamo);
        prestamos.add(p);
    }

    
    public void registrarDevolucion(String nombreUsuario, String tituloArchivo, int diasRetraso, String fechaDevolucion) throws Exception {

        ArchivosBiblioteca archivoEncontrado = null;

        
        for (ArchivosBiblioteca a : archivos) {
            boolean coincide = a.getTitulo().equals(tituloArchivo);
            if (coincide) {
                archivoEncontrado = a;
            }
        }

        if (archivoEncontrado == null) {
            throw new Exception("Archivo no encontrado.");
        }

        
        boolean sePuede = archivoEncontrado.isSePuedePrestar();
        if (sePuede == false) {
            throw new Exception("Este archivo no se presta.");
        }

        
        archivoEncontrado.setDisponible(true);

       
        for (Prestamo p : prestamos) {

            boolean mismoUsuario = p.getNombreUsuario().equals(nombreUsuario);
            boolean mismoArchivo = p.getNombreArchivo().equals(tituloArchivo);

            if (mismoUsuario && mismoArchivo) {

                
                p.setFechaDevolucion(fechaDevolucion);

                
                double multa = archivoEncontrado.calcularMulta(diasRetraso);

                p.setMulta(multa);
            }
        }
    }

    
    public void mostrarMateriales() {
        for (ArchivosBiblioteca a : archivos) {
            a.mostrarInformacion();
            System.out.println("---------------------------");
        }
    }

    
    public void mostrarUsuarios() {
        for (Usuario u : usuarios) {
            System.out.println("USUARIO:");
            System.out.println("Cédula: " + u.getCedula());
            System.out.println("Nombre: " + u.getNombre());
            System.out.println("Edad: " + u.getEdad());
            System.out.println("Dirección: " + u.getDireccionDomicilio());
            System.out.println("---------------------------");
        }
    }

    public void mostrarPrestamos() {
        for (Prestamo p : prestamos) {
            p.mostrarPrestamo();
            System.out.println("---------------------------");
        }
    }
}

