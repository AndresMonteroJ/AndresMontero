/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.planeta;

/**
 *
 * @author Usuario
 */
public class PlanetaRocoso extends CuerpoCeleste implements Planeta {
    private boolean tieneAtmosfera;

    public PlanetaRocoso(String nombre, double tamaño, double distanciaAlSol, int numeroLunas, boolean tieneAtmosfera) {
        super(nombre, tamaño, distanciaAlSol, numeroLunas);
        this.tieneAtmosfera = tieneAtmosfera;
    }

    public boolean tieneAtmosfera() {
        return tieneAtmosfera;
    }

    @Override
    public double calcularAño() {
        // Fórmula simplificada (ley de Kepler simplificada)
        return Math.pow(distanciaAlSol, 1.5);
    }
}
