package ui;

import data.GestorDatos;
import model.Tour;
import service.TourService;
import data.GestorServicios;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        GestorDatos gestor = new GestorDatos();

        ArrayList<Tour> tours = gestor.cargarTours("tours.txt");

        TourService servicio = new TourService();

        servicio.mostrarTodos(tours);

        servicio.buscarPrecioMayor(tours,30000);

        servicio.buscarPorTipo(tours,"Cultural");

        servicio.buscarPorNombre(tours,"Ruta de los Volcanes");

        GestorServicios gestor1 = new GestorServicios();

        gestor1.mostrarServicios();

    }
}

