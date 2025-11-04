import com.aluracursos.screenmatch.calculos.CalculadoraDeTiempo;
import com.aluracursos.screenmatch.calculos.FiltroRecomendacion;
import com.aluracursos.screenmatch.modelos.Episodio;
import com.aluracursos.screenmatch.modelos.Pelicula;
import com.aluracursos.screenmatch.modelos.Serie;

import java.util.ArrayList;

public class Principal {

    public static void main(String[] args) {
        Pelicula miPelicula = new Pelicula();
        miPelicula.setNombre("El quinto elemento");
        miPelicula.setFechaDeLanzamiento(1997);
        miPelicula.setDuracionEnMinutos(126);
        miPelicula.setIncluidoEnPlan(true);

        miPelicula.muestraFichaTecnica();
        miPelicula.evalua(8);
        miPelicula.evalua(10);
        miPelicula.evalua(9);
        System.out.println("Esta película ha sido evaluada: " + miPelicula.getNumTotalEvaluaciones() + " veces");
        System.out.println("Média de evaluaciones de la película: " + miPelicula.calculaMedia());

        //EJEMPLO DE OTRO OBJETO PELÍCULA
        Pelicula otraPelicula = new Pelicula();
        otraPelicula.setNombre("Matrix");
        otraPelicula.setFechaDeLanzamiento(1999);
        otraPelicula.setDuracionEnMinutos(137);
        otraPelicula.muestraFichaTecnica();

        //SERIE
        Serie andorStarWars = new Serie();
        andorStarWars.setNombre("Andor");
        andorStarWars.setFechaDeLanzamiento(2022);
        andorStarWars.setTemporadas(2);
        andorStarWars.setMinutosPorEpisodio(50);
        andorStarWars.setEpisodiosPorTemporada(12);
        andorStarWars.muestraFichaTecnica();
        System.out.println(andorStarWars.getDuracionEnMinutos());

        Episodio episodio = new Episodio();
        episodio.setNumeroEpisodio(1);
        episodio.setNombreEpisodio("Kassa");
        episodio.setSerie(andorStarWars);
        episodio.setTotalVisualizaciones(15);

        //TIEMPO
        CalculadoraDeTiempo calculadora = new CalculadoraDeTiempo();
        calculadora.incluyeListaMaraton(miPelicula);
        calculadora.incluyeListaMaraton(andorStarWars);
        calculadora.incluyeListaMaraton(otraPelicula);
        System.out.println("Tiempo necesario para ver los títulos en tu watchlist: "
                + calculadora.getTiempoTotal() + " minutos");

        //RECOMENDACIONES
        FiltroRecomendacion filtroRecomendacion = new FiltroRecomendacion();
        filtroRecomendacion.filtra(miPelicula);

        filtroRecomendacion.filtra(episodio);

        //TRABAJANDO CON LISTAS Y COLECCIONES DE DATOS
        var peliculaDeCeci = new Pelicula();
        peliculaDeCeci.setNombre("Star Wars: La Venganza de los Sith");
        peliculaDeCeci.setDuracionEnMinutos(140);
        peliculaDeCeci.setFechaDeLanzamiento(2005);

        ArrayList<Pelicula> listaDePeliculas = new ArrayList<>();
        listaDePeliculas.add(miPelicula);
        listaDePeliculas.add(otraPelicula);
        listaDePeliculas.add(peliculaDeCeci);

        System.out.println("Tamaño de la lista: " + listaDePeliculas.size());
        System.out.println("La primera película es: " + listaDePeliculas.get(0).getNombre());

        System.out.println(listaDePeliculas.toString());
        /*
        Puede no tener toString y seguiría imprimiendo lo mismo xq sobreescribimos...
        el metodo toString en la clase "Película.java"
        */
        System.out.println("toString de la película: " + listaDePeliculas.get(0).toString());


    }
}
