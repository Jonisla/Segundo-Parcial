package logica;

import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {
    //inicio el scanner...

    Scanner scanner = new Scanner(System.in);
//creo la lista de libros 
    private ArrayList<Libro> libros;

    public Biblioteca() {
        this.libros = new ArrayList<>();
    }

// METODOS PARA LA MANIPULACION DE LOS LIBROS
    public void agregarLibro() {
        //INICIO LAS VARIABLES PARA LA MANIPULACION DE LOS WHILES
        String titulo = "";
        String autor = "";
        int ano = 0;
        String genero = "";
        boolean ok1 = true;
        boolean ok2 = false;
        boolean ok3 = false;
        boolean ok4 = false;
// SERIES DE WHILES QUE VERIFICA QUE LOS DATOS ESTEN CORRECTOS Y PROCEDE AL SIGUIEN WHILE
        while (ok1) {
            System.out.println("*Ingresar el titulo*");
            titulo = scanner.nextLine();
            if (titulo.isEmpty()) {
                System.out.println("!Debe Ingresar el Nombre del titulo¡");
            } else {
                ok1 = false;
                ok2 = true;
                System.out.println("!Ingreso de titulo EXITOSO¡");
            }

        }

        while (ok2) {

            System.out.println("*Ingresar el Autor del Libro*");
            autor = scanner.nextLine();
            if (autor.isEmpty()) {
                System.out.println("!Debe Ingresar el Nombre del Autor¡");
            } else {
                ok2 = false;
                ok3 = true;
                System.out.println("!Ingreso del Autor EXITOSO¡");

            }

        }
        while (ok3) {

            System.out.println("*Ingresar el Año de la Publicacion*");
            if (scanner.hasNextInt()) {
                ano = scanner.nextInt();
                scanner.nextLine();
                if (ano > 0 && ano <= 2025) {
                    ok3 = false;
                    ok4 = true;
                    System.out.println("!Ingreso del Año EXITOSO¡");
                } else {
                    System.out.println("!Debe Ingresar el Año de la Publicacion¡");
                }
            } else {
                System.out.println("!Debe Ingresar el Año de la Publicacion¡");
                scanner.nextLine();
            }
        }
        while (ok4) {

            System.out.println("*Ingresar el Genero del Libro*");
            genero = scanner.nextLine();
            if (genero.isEmpty()) {
                System.out.println("!Debe Ingresar el Genero del Libro¡");
            } else {
                ok4 = false;
            }
            System.out.println("!Ingreso del Autor EXITOSO¡");

        }
        //UNA VEZ VERIFICADO TODOS LOS DATOS LOS CARGO A LA LISTA DE LIBROS ...
        Libro nuevoLibro = new Libro(titulo, autor, ano, genero);
        this.libros.add(nuevoLibro);
    }

    public void listarLibros() {
        // ITERO CON UN FOR LA LISTA DE LIBROS Y MUESTRO AL USUARIO
        System.out.println("     /////*LISTA COMPLETA DE LIBROS*/////");
        System.out.println("");
        System.out.println("El total de libros es de: " + this.libros.size());
        for (int i = 0; i < this.libros.size(); i++) {
            Libro libro = this.libros.get(i);

            System.out.println((i + 1) + ". Título: " + libro.getTitulo() + " | Autor: " + libro.getAutor() + " | Año: " + libro.getAnoPublicacion() + " | Género: " + libro.getGenero());
        }
        System.out.println("---------------------------------------------");
    }

    public void buscarLibro() {
        //INSTANCIO LAS VARIABLES
        String tituloBusqueda;
        Libro libroEncontrado = null;
        System.out.println("/////*BUSCADOR DE LIBROS*/////");
        System.out.println("");
        System.out.println("Ingresar el titulo del libro que desea buscar:");
        tituloBusqueda = scanner.nextLine();
        //ITERO EN LA LISTA DE LIBROS
        for (int i = 0; i < this.libros.size(); i++) {
            Libro libro = this.libros.get(i);
        //COMPARO EL LIBRO BUSCADO CON EL TITULO DE LA LISTA DE LIBROS  Y MUESTRO AL USUSARIO EL LIBRO ENCONTRADO
            if (libro.getTitulo().equalsIgnoreCase(tituloBusqueda)) {
                libroEncontrado = libro;
                break;
            }
        }
        if (libroEncontrado != null) {
            System.out.println("\n/////*¡LIBRO ENCONTRADO!*/////");
            System.out.println("Titulo: " + libroEncontrado.getTitulo());
            System.out.println("Autor: " + libroEncontrado.getAutor());
            System.out.println("Año Publicacion: " + libroEncontrado.getAnoPublicacion());
            System.out.println("Genero: " + libroEncontrado.getGenero());
            System.out.println("---------------------------------------------");
        } else {

            System.out.println("Libro no encontrado!!!");
        }
    }

    public void eliminarLibro() {
        //INICIALIZO LAS VARIABLES
        String tituloBusqueda = "";
        boolean tituloEliminado = false;

        System.out.println("/////*ELIMINACION DE LIBRO*/////");
        System.out.println("");
        System.out.println("*Ingrese el titulo que desea eliminar*");
        tituloBusqueda = scanner.nextLine();
//ITERO EN LA LISTA DE LIBROS PARA COMPARAR EL TITULO CON EL LIBRO BUSCADO Y LO ELIMINO DE LA LISTA
        for (int i = 0; i < this.libros.size(); i++) {
            Libro libro = this.libros.get(i);
            if (libro.getTitulo().equalsIgnoreCase(tituloBusqueda)) {
                this.libros.remove(i);
                tituloEliminado = true;
                break;
            }
        }
        if (tituloEliminado == true) {
            System.out.println("*El Libro " + tituloBusqueda + " ha sido eliminado con EXITO");
        } else {
            System.out.println("Libro No encontrado!!!");
        }
    }
}
