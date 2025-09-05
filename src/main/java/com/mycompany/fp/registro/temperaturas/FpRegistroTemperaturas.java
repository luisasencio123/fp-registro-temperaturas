/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fp.registro.temperaturas;

/**
 *
 * @author USUARIO
 */
public class FpRegistroTemperaturas {

    public static void main(String[] args) {
    
        // Listas de ciudades, días y semanas
        String[] ciudades = {"Quito", "Guayaquil"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int semanas = 2;

        // Matriz 3D: [ciudad][día][semana]
        double[][][] temperaturas = new double[ciudades.length][dias.length][semanas];

        // Llenar la matriz con valores de ejemplo
        for (int c = 0; c < ciudades.length; c++) {
            for (int d = 0; d < dias.length; d++) {
                for (int s = 0; s < semanas; s++) {
                    // Generar temperaturas aleatorias entre 15 y 35
                    temperaturas[c][d][s] = 15 + Math.random() * 20;
                }
            }
        }

        // Calcular y mostrar el promedio de temperaturas por ciudad y semana
        for (int c = 0; c < ciudades.length; c++) {
            System.out.println("Ciudad: " + ciudades[c]);
            for (int s = 0; s < semanas; s++) {
                double suma = 0;
                for (int d = 0; d < dias.length; d++) {
                    suma += temperaturas[c][d][s];
                }
                double promedio = suma / dias.length;
                System.out.printf("  Semana %d: %.2f °C%n", s + 1, promedio);
            }
            System.out.println();
        }
    }
}

