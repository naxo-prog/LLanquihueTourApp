package data;

import model.*;

import java.util.ArrayList;


public class GestorEntidades {

    private ArrayList<Registrable> entidades = new ArrayList<>();

    public GestorEntidades(){

    }

    public void cargarEntidades(){

        entidades.add(new Guia(
                "Pedro Soto",
                "Montañismo",
                8));

        entidades.add(new RutaGastronomica(
                "Ruta Cervecera",
                6,
                5));

        entidades.add(new PaseoLacustre(
                "Lago Llanquihue",
                3,
                "Catamarán"));

        entidades.add(new ExcursionCultural(
                "Frutillar",
                5,
                "Museo Colonial"));
    }

    public void mostrarEntidades() {

        for (Registrable entidad : entidades) {

            System.out.println(entidad.mostrarResumen());

            if (entidad instanceof Guia) {

                System.out.println("→ Es un guía turístico");

            } else if (entidad instanceof RutaGastronomica) {

                System.out.println("→ Es una ruta gastronómica");

            } else if (entidad instanceof PaseoLacustre) {

                System.out.println("→ Es un paseo lacustre");

            } else if (entidad instanceof ExcursionCultural) {

                System.out.println("→ Es una excursión cultural");

            }

            System.out.println();

        }

    }

}
