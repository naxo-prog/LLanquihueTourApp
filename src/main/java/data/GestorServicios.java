package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import java.util.ArrayList;
import java.util.List;
import model.ServicioTuristico;

public class GestorServicios {

    public void mostrarServicios() {

        List<ServicioTuristico> servicios = new ArrayList<>();

        // Rutas gastronómicas
        RutaGastronomica ruta1 =
                new RutaGastronomica(
                        "Ruta Cervecera",
                        6,
                        5);

        servicios.add(ruta1);

        RutaGastronomica ruta2 =
                new RutaGastronomica(
                        "Sabores del Sur",
                        4,
                        3);

        servicios.add(ruta2);


        // Paseos lacustres

        PaseoLacustre paseo1 =
                new PaseoLacustre(
                        "Lago Llanquihue",
                        3,
                        "Catamarán");

        servicios.add(paseo1);

        PaseoLacustre paseo2 =
                new PaseoLacustre(
                        "Todos los Santos",
                        5,
                        "Lancha");

        servicios.add(paseo2);


        // Excursiones culturales

        ExcursionCultural excursion1 =
                new ExcursionCultural(
                        "Fuerte Niebla",
                        7,
                        "Castillo Español");

        servicios.add(excursion1);

        ExcursionCultural excursion2 =
                new ExcursionCultural(
                        "Frutillar",
                        5,
                        "Museo Colonial");

        servicios.add(excursion2);

        System.out.println("===== SERVICIOS TURÍSTICOS =====");

        for (ServicioTuristico servicio : servicios) {

            System.out.println(servicio.mostrarInformacion());

        }


    }

}
