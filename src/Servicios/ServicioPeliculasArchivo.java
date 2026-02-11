package Servicios;

import Dominio.Pelicula;

import java.io.*;

public class ServicioPeliculasArchivo implements IServiciosPeliculas {
    private final String NOMBRE_ARCHIVO = "Peliculas.txt";

    public ServicioPeliculasArchivo() {
        var archivo = new File(NOMBRE_ARCHIVO);
        try {
            if (archivo.exists()) {
                System.out.println("Ya existe el archivo");
            } else {
                var salida = new PrintWriter(new FileWriter(archivo));
                // Cerrar el archivo recién creado
                salida.close();
            }

        } catch (IOException e) {
            System.out.println("Error al abrir el archivo" + e.getMessage());
        }
    }

    @Override
    public void listarPeliculas() {
        var archivo = new File(NOMBRE_ARCHIVO);
        try {
            if (archivo.exists()) {
                var entrada = new BufferedReader(new FileReader(archivo));
                String linea;
                linea = entrada.readLine();
                while (linea != null) {
                    var pelicula = new Pelicula(linea);
                    System.out.println(pelicula);
                    linea = entrada.readLine();
                }
                entrada.close();
            }
        } catch (Exception e) {
            System.out.println("Ocurrio un error" + e.getMessage());
        }

    }

    @Override
    public void agregarPeliculas(Pelicula nombre) {
        Boolean agregar = false;
        var archivo = new File(NOMBRE_ARCHIVO);
        try {
            if (archivo.exists()) {
                agregar = archivo.exists();
                var salida = new PrintWriter(new FileWriter(archivo, agregar));
                salida.println(nombre);
                System.out.println("Se agrego la pelicula " + nombre + " al archivo");
                salida.close();
            }
        } catch (Exception e) {
            System.out.println("Ocurrio un error" + e.getMessage());
        }

    }

    @Override
    public void buscarPeliculas(Pelicula nombre) {
        var archivo = new File(NOMBRE_ARCHIVO);
        try {
            String lineaTexto;
            var entrada = new BufferedReader(new FileReader(archivo));
            lineaTexto = entrada.readLine();
            var indice = 1;
            Boolean encontrada = false;
            var peliculaBuscar = nombre.getNombre();
            while (lineaTexto != null) {
                if (peliculaBuscar != null && peliculaBuscar.equalsIgnoreCase(lineaTexto)) {
                    encontrada = true;
                    System.out.println("Pelicula encontrada en la linea " + indice + ": " + lineaTexto);
                    break;
                }
                lineaTexto = entrada.readLine();
                indice++;
            }
            entrada.close();
        } catch (Exception e) {
            System.out.println("Error al abrir el archivo " + e.getMessage());
        }
    }

    @Override
    public void eliminarPelicula(Pelicula pelicula) {
        var archivoOriginal = new File(NOMBRE_ARCHIVO);
        var archivoTemporal = new File("Temporal.txt");

        try {
            if (archivoOriginal.exists()) {
                var entrada = new BufferedReader(new FileReader(archivoOriginal));
                var salida = new PrintWriter(new FileWriter(archivoTemporal));

                String lineaTexto;
                var encontrada = false;

                while ((lineaTexto = entrada.readLine()) != null) {
                    if (!lineaTexto.equalsIgnoreCase(pelicula.getNombre())) {
                        salida.println(lineaTexto);
                    } else {
                        encontrada = true;
                    }
                }

                entrada.close();
                salida.close();

                if (encontrada) {
                    if (archivoOriginal.delete()) {
                        archivoTemporal.renameTo(archivoOriginal);
                        System.out.println(" Pelicula " + pelicula + " Ha sido eliminada");
                    }
                } else {
                    archivoTemporal.delete();
                    System.out.println("la pelicula " + pelicula + " no fue encontrada");
                }
            }

        } catch (Exception e) {
            System.out.println("Ocurrio un error" + e.getMessage());
        }
    }
}