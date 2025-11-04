package com.aluracursos.screenmatch.modelos;

import com.aluracursos.screenmatch.calculos.Estrellas;

public class Pelicula extends Titulo implements Estrellas {

    private String director;

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public int getEstrellas() {
        return (int) (calculaMedia() / 2);
    }

    @Override
    public String toString() {
        return "Película: " + this.getNombre() + " (" + getFechaDeLanzamiento() + ")";
    }
}
