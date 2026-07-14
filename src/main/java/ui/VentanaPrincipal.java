package ui;

import model.*;

import javax.swing.*;
import java.util.ArrayList;

public class VentanaPrincipal {

    private ArrayList<Registrable> entidades = new ArrayList<>();

    public void iniciar(){

        int opcion;

        do {

            String menu = """
                ===== LLANQUIHUE TOUR =====
                
                1. Registrar Guía
                2. Registrar Ruta Gastronómica
                3. Mostrar Registros
                4. Salir
                
                Seleccione una opción:
                """;

            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcion) {

                case 1: String nombre = JOptionPane.showInputDialog(
                        "Ingrese el nombre del guía:");

                    String especialidad = JOptionPane.showInputDialog(
                            "Ingrese la especialidad:");

                    int experiencia = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Ingrese los años de experiencia:"));

                    Guia guia = new Guia(
                            nombre,
                            especialidad,
                            experiencia);

                    entidades.add(guia);

                    JOptionPane.showMessageDialog(
                            null,
                            "Guía registrado correctamente.");

                    break;

                case 2:
                    String nombreRuta = JOptionPane.showInputDialog(
                            "Nombre de la ruta:");

                    int duracion = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Duración en horas:"));

                    int paradas = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Número de paradas:"));

                    RutaGastronomica ruta =
                            new RutaGastronomica(
                                    nombreRuta,
                                    duracion,
                                    paradas);

                    entidades.add(ruta);

                    JOptionPane.showMessageDialog(
                            null,
                            "Ruta registrada correctamente.");
                    break;

                case 3:StringBuilder resultado = new StringBuilder();

                    for (Registrable entidad : entidades) {

                        resultado.append(entidad.mostrarResumen())
                                .append("\n");

                    }

                    JOptionPane.showMessageDialog(
                            null,
                            resultado.toString());

                    break;

                case 4:
                    JOptionPane.showMessageDialog(null,
                            "Gracias por utilizar Llanquihue Tour");
                    break;

                default:
                    JOptionPane.showMessageDialog(null,
                            "Opción no válida");

            }

        } while (opcion != 4);


    }

}

