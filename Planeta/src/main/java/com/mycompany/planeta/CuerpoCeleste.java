/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.planeta;

/**
 *
 * @author Usuario
 */
public abstract class CuerpoCeleste {
    protected String nombre;
    protected double tamaño; // en km
    protected double distanciaAlSol; // en millones de km
    protected int numeroLunas;

    public CuerpoCeleste(String nombre, double tamaño, double distanciaAlSol, int numeroLunas) {

        if (tamaño <= 0 || distanciaAlSol <= 0) {
            throw new IllegalArgumentException("Valores inválidos");
        }

        this.nombre = nombre;
        this.tamaño = tamaño;
        this.distanciaAlSol = distanciaAlSol;
        this.numeroLunas = numeroLunas;
    }

    public String getNombre() {
        return nombre;
    }

    public double getTamaño() {
        return tamaño;
    }

    public double getDistanciaAlSol() {
        return distanciaAlSol;
    }

    public int getNumeroLunas() {
        return numeroLunas;
    }
}