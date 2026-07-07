package data;

import model.Guia;
import model.Tour;
import util.Validador;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStream;
import java.io.IOException;
import java.util.ArrayList;

public class GestorDatos {

    public ArrayList<Tour> cargarTours(String rutaArchivo) throws RuntimeException {

        ArrayList<Tour> listaTours = new ArrayList<>();

        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(rutaArchivo);

        if (inputStream == null) {
            throw new RuntimeException("No se encontró el archivo: " + rutaArchivo);
        }

        try (BufferedReader br = new BufferedReader(new java.io.InputStreamReader(inputStream))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                try {

                    String nombre = datos[0];
                    String tipo = datos[1];
                    int precio = Integer.parseInt(datos[2]);

                    if (!Validador.precioValido(precio)) {
                        System.out.println("Precio inválido: " + precio);

                        continue;

                    }

                    Guia guia = new Guia(
                            "Guía General",
                            "Turismo",
                            5
                    );

                    Tour tour = new Tour(nombre, tipo, precio, guia);

                    listaTours.add(tour);

                } catch (NumberFormatException e) {

                    System.out.println("Error en el precio: " + linea);

                } catch (ArrayIndexOutOfBoundsException e) {

                    System.out.println("Línea incompleta: " + linea);

                }
            }

            return listaTours;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
      }
    }