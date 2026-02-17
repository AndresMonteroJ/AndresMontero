/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.planeta;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
/**
 *
 * @author Usuario
 */
public class SistemaSolar {

    public static void main(String[] args) {
        ArrayList<Planeta> planetas = new ArrayList<>();

        planetas.add(new PlanetaRocoso("Mercurio", 4879, 58, 0, false));
        planetas.add(new PlanetaRocoso("Tierra", 12742, 150, 1, true));
        planetas.add(new PlanetaGaseoso("Júpiter", 139820, 778, 79, true));
        planetas.add(new PlanetaGaseoso("Saturno", 116460, 1430, 83, true));

        // Mostrar información
        for (Planeta p : planetas) {
            System.out.println("Planeta: " + p.getNombre());
            System.out.println("Tamaño: " + p.getTamaño());
            System.out.println("Distancia al Sol: " + p.getDistanciaAlSol());
            System.out.println("Lunas: " + p.getNumeroLunas());
            System.out.println("Duración del año: " + p.calcularAño());
            System.out.println("---------------------------");
        }

        // Comparar por tamaño
        Collections.sort(planetas, Comparator.comparingDouble(Planeta::getTamaño));
        System.out.println("Ordenados por tamaño:");
        for (Planeta p : planetas) {
            System.out.println(p.getNombre());
        }

        // Agrupar por tipo
        System.out.println("Planetas rocosos:");
        for (Planeta p : planetas) {
            if (p instanceof PlanetaRocoso) {
                System.out.println(p.getNombre());
            }
        }

        System.out.println("Planetas gaseosos:");
        for (Planeta p : planetas) {
            if (p instanceof PlanetaGaseoso) {
                System.out.println(p.getNombre());
            }
        }
    }
}