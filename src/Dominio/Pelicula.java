package Dominio;

import java.util.Objects;

public class Pelicula {
    private String nombre;
    public Pelicula(){

    }
    public Pelicula(String nombre){
        this.nombre=nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pelicula pelicula = (Pelicula) o;
        return Objects.equals(nombre, pelicula.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
//Pelicula es una clase con un campo nombre. Tiene constructor vacío y con parámetro,
// getters/setters, y sobreescribe equals y hashCode para comparar películas por nombre.
// También sobreescribe toString para devolver el nombre al imprimir el objeto.