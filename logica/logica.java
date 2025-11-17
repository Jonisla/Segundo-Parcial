package logica;

import java.util.Scanner;

public class logica {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca miBiblioteca = new Biblioteca();
        int opcion = 0;
        boolean salir = false;
//WHILE QUE MUESTRA LA FUNCION MENU QUE ME MUETSRAB EL MENDAJE DE BIENVENIDA
        while (!salir) {
            mostrarMenu();
            //VERIFICO QUE INGRESARON UN DIGITO 
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } else {

                System.out.println("ERROR: ¡Debe Ingresar un numero para seleccionar una opcion!");
                scanner.nextLine();
                opcion = 0;
            }
// ELIGO LA OPCION A TRAVEZ DE LA VARIABLE OPCION , Y LLAMO A LOS METODOS DE LA CLASE BIBLIOTECA
            switch (opcion) {
                case 1:
                    miBiblioteca.agregarLibro();
                    break;
                case 2:
                    miBiblioteca.listarLibros();
                    break;
                case 3:
                    miBiblioteca.buscarLibro();
                    break;
                case 4:
                    miBiblioteca.eliminarLibro();
                    break;
                case 5:
                    salir = true;
                    System.out.println("¡Saliendo de la aplicación!");
                    break;
                default:
                    if (opcion != 0) {
                        System.out.println("!Opción no válida, ingrese un número entre 1 al 5!");
                    }
            }

        }
    }
//FUNCION DE MOSTRAR EL MENU DE BIENVENIDA
    public static void mostrarMenu() {
        System.out.println("========================================");
        System.out.println("|**************************************|");
        System.out.println("|****** MI BIBLIOTECA PERSONAL ******|");
        System.out.println("|************ Bienvenido! *************|");
        System.out.println("|**************************************|");
        System.out.println("========================================");
        System.out.println("");
        System.out.println("***** OPCIONES PARA ELEGIR: *****");
        System.out.println("Opcion 1:Agregar un libro.");
        System.out.println("Opcion 2:listar los libros.");
        System.out.println("Opcion 3:Buscar un libro por titulo");
        System.out.println("Opcion 4:Eliminar libro");
        System.out.println("Opcion 5:Salir de la aplicacion");

    }

}
