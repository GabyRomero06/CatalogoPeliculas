package Presentacion;

import Dominio.Pelicula;
import Servicios.IServiciosPeliculas;
import Servicios.ServicioPeliculasArchivo;

import java.util.Scanner;

public class CatalogoPeliculas {
    public static void main(String[] args){
        //esta variable es para controlar la salida del programa
        var salir= false;

        var consola=new Scanner(System.in);

        IServiciosPeliculas servicio=new ServicioPeliculasArchivo();

        while (!salir){
            try {
                salir= ejecutarOpciones(consola, servicio);
            } catch (Exception e){
                System.out.println("Ocurrio un error"+ e.getMessage());
            }

        }

    }
    private static void mostrarMenu(){
        System.out.println("""
                Catalogo peliculas
                1. Agregar peliculas
                2. Listar peliculas
                3. Buscar peliculas
                4. Eliminar pelicula
                5. Salir
                """);
    }
    private static boolean ejecutarOpciones(Scanner consola, IServiciosPeliculas serviciosPeliculas){
        System.out.println("Seleccione una opcion: ");
        mostrarMenu();
        var opciones= Integer.parseInt(consola.nextLine());
        var salir=false;

        switch (opciones){
            case 1->{
                System.out.print("Ingrese el nombre de la pelicula: ");
                var nombrep=consola.nextLine();
                serviciosPeliculas.agregarPeliculas(new Pelicula(nombrep));
            }
            case 2->{
                serviciosPeliculas.listarPeliculas();
            }
            case 3->{
                System.out.println("ingrese el nombre de la pelicula a buscar: ");
                var buscar=consola.nextLine();
                serviciosPeliculas.buscarPeliculas(new Pelicula(buscar));

            }

            case 4->{
                System.out.println("Escriba el nombre de la pelicula a eliminar");
                var eliminarPelicula=consola.nextLine();
                serviciosPeliculas.eliminarPelicula(new Pelicula(eliminarPelicula));
            }

            case 5->{
                System.out.println("Salir del programa...");
                salir=true;
            }
            default -> {
                System.out.println("opcion invalida, intentelo de nuevo");
            }

        }
        return salir;
    }
}
