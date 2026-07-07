package service;

import model.Tour;

import java.util.ArrayList;

public class TourService {

    public void buscarPorTipo(ArrayList<Tour> tours, String tipo){

        System.out.println("\nTOURS DEL TIPO: " + tipo);

        for(Tour tour : tours){

            if(tour.getTipo().equalsIgnoreCase(tipo)){
                System.out.println(tour);
            }

        }

    }

    public void buscarPorNombre(ArrayList<Tour> tours, String nombre){

        for(Tour tour : tours){

            if(tour.getNombre().equalsIgnoreCase(nombre)){

                System.out.println("Tour encontrado:");

                System.out.println(tour);

                return;

            }

        }

        System.out.println("No existe ese tour.");

    }

    public void mostrarTodos(ArrayList<Tour> tours){

        System.out.println("LISTA DE TOURS");

        for(Tour tour : tours){

            System.out.println(tour);

        }

    }


    public void buscarPrecioMayor(ArrayList<Tour> tours, int precio){

        System.out.println("\nTOURS SOBRE $" + precio);

        for(Tour tour : tours){

            if(tour.getPrecio() > precio){

                System.out.println(tour);

            }

        }

    }
}