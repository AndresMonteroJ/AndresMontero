/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.planeta;
/**
 *
 * @author Usuario
 */
public class PlanetaGaseoso extends CuerpoCeleste implements Planeta {
    private boolean tieneAnillos;

    public PlanetaGaseoso(String nombre, double tamaño, double distanciaAlSol, int numeroLunas, boolean tieneAnillos) {
        super(nombre, tamaño, distanciaAlSol, numeroLunas);
        this.tieneAnillos = tieneAnillos;
    }

    public boolean tieneAnillos() {
        return tieneAnillos;
    }

    @Override
    public double calcularAño() {
        return Math.pow(distanciaAlSol, 1.5);
    }
}
