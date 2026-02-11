package Servicios;

import Dominio.Pelicula;

public interface IServiciosPeliculas {
    //este es un metodo para listar todas las peliculas que estan disponibles
    public void listarPeliculas();

    //este metodo agrega una nueva pelicula al archivo
    public void agregarPeliculas(Pelicula nombre);

    //este es un metodo para buscar una pelicula en especifico
    public void buscarPeliculas(Pelicula nombre);

    public void eliminarPelicula(Pelicula pelicula);
}
