package com.aluracursos.screenmatch.calculos;

public class FiltroRecomendacion {

    public void filtra(Estrellas estrellas){
        if (estrellas.getEstrellas() >= 4){
            System.out.println("Es cine");
        } else if (estrellas.getEstrellas() >= 2){
            System.out.println("Aprobada por chayan");
        } else {
            System.out.println("Palomera");
        }
    }
}
