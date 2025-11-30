/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectobiblioteca;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class ProyectoBiblioteca {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        int opcion = 0;

        do {
            System.out.println("========== BIBLIOTECA ==========");
            System.out.println("1. Registrar Estudiante");
            System.out.println("2. Registrar Docente");
            System.out.println("3. Registrar Libro");
            System.out.println("4. Registrar Revista");
            System.out.println("5. Registrar Tesis");
            System.out.println("6. Realizar prestamo");
            System.out.println("7. Registrar devolucion");
            System.out.println("8. Mostrar materiales");
            System.out.println("9. Mostrar usuarios");
            System.out.println("10. Mostrar prestamos");
            System.out.println("11. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                
                case 1:
                    System.out.println("=== REGISTRAR ESTUDIANTE ===");
                    System.out.print("Cedula: ");
                    int ced1 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nombre: ");
                    String nom1 = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad1 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Direccion: ");
                    String dir1 = sc.nextLine();

                    Estudiante est = new Estudiante(ced1, nom1, edad1, dir1);
                    biblioteca.agregarUsuario(est);
                    System.out.println("Estudiante registrado con exito.\n");
                    break;

                
                case 2:
                    System.out.println("=== REGISTRAR DOCENTE ===");
                    System.out.print("Cedula: ");
                    int ced2 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nombre: ");
                    String nom2 = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad2 = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Direccion: ");
                    String dir2 = sc.nextLine();

                    Docente doc = new Docente(ced2, nom2, edad2, dir2);
                    biblioteca.agregarUsuario(doc);
                    System.out.println("Docente registrado con exito.\n");
                    break;

                
                case 3:
                    System.out.println("=== REGISTRAR LIBRO ===");
                    System.out.print("Titulo: ");
                    String titL = sc.nextLine();

                    System.out.print("Autor: ");
                    String autL = sc.nextLine();

                    System.out.print("Anio: ");
                    int anioL = sc.nextInt();
                    sc.nextLine();

                    Libro libro = new Libro(titL, autL, anioL);
                    biblioteca.agregarArchivo(libro);
                    System.out.println("Libro registrado con exito.\n");
                    break;

             
                case 4:
                    System.out.println("=== REGISTRAR REVISTA ===");
                    System.out.print("Titulo: ");
                    String titR = sc.nextLine();

                    System.out.print("Autor: ");
                    String autR = sc.nextLine();

                    System.out.print("Anio: ");
                    int anioR = sc.nextInt();
                    sc.nextLine();

                    Revista revista = new Revista(titR, autR, anioR);
                    biblioteca.agregarArchivo(revista);
                    System.out.println("Revista registrada con exito.\n");
                    break;

               
                case 5:
                    System.out.println("=== REGISTRAR TESIS ===");
                    System.out.print("Titulo: ");
                    String titT = sc.nextLine();

                    System.out.print("Autor: ");
                    String autT = sc.nextLine();

                    System.out.print("Anio: ");
                    int anioT = sc.nextInt();
                    sc.nextLine();

                    Tesis tesis = new Tesis(titT, autT, anioT);
                    biblioteca.agregarArchivo(tesis);
                    System.out.println("Tesis registrada con exito.\n");
                    break;

                
                case 6:
                    System.out.println("=== REALIZAR PRESTAMO ===");
                    System.out.print("Nombre del usuario: ");
                    String nomU = sc.nextLine();

                    System.out.print("Titulo del archivo: ");
                    String titA = sc.nextLine();

                    System.out.print("Fecha de prestamo: ");
                    String fechaP = sc.nextLine();

                    try {
                        biblioteca.realizarPrestamo(nomU, titA, fechaP);
                        System.out.println("Prestamo realizado con exito.\n");
                    } catch (Exception e) {
                        System.out.println("ERROR: " + e.getMessage() + "\n");
                    }
                    break;

               
                case 7:
                    System.out.println("=== REGISTRAR DEVOLUCION ===");
                    System.out.print("Nombre del usuario: ");
                    String nomD = sc.nextLine();

                    System.out.print("Titulo del archivo: ");
                    String titD = sc.nextLine();

                    System.out.print("Dias de retraso: ");
                    int dias = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Fecha de devolucion: ");
                    String fechaD = sc.nextLine();

                    try {
                        biblioteca.registrarDevolucion(nomD, titD, dias, fechaD);
                        System.out.println("Devolucion registrada con exito.\n");
                    } catch (Exception e) {
                        System.out.println("ERROR: " + e.getMessage() + "\n");
                    }
                    break;

                
                case 8:
                    System.out.println("=== MATERIALES REGISTRADOS ===");
                    biblioteca.mostrarMateriales();
                    break;

              
                case 9:
                    System.out.println("=== USUARIOS REGISTRADOS ===");
                    biblioteca.mostrarUsuarios();
                    break;

               
                case 10:
                    System.out.println("=== PRESTAMOS REALIZADOS ===");
                    biblioteca.mostrarPrestamos();
                    break;

               
                case 11:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida.\n");
            }

        } while (opcion != 11);

        sc.close();
        
        
      
        
        
        
    }
    
}
