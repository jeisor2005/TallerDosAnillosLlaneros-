/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uDistrital.avanzada.tallerDos.modelo;

import java.io.Serializable;

/**
 * Representa los Datos y puntajes del juego
 *
 * @author Alex
 */
public class Juego implements Serializable {

    private int rondaActual;
    //Los dos equipos que se enfrentan en el juegoW
    private Equipo equipoA;
    private Equipo equipoB;
    private int idjugador; //Representa el jugador activo en su turno
    private boolean turnoEquipoA; //Nos permite evaluar de quien es turno

    //Parametros del juego
    private int puntajeMonona = 8;
    private int puntajeEngarzada = 5;
    private int puntajeHueco = 3;
    private int puntajePalmo = 2;
    private int puntajeTimbre = 1;

    public int getRondaActual() {
        return rondaActual;
    }

    public void setRondaActual(int rondaActual) {
        this.rondaActual = rondaActual;
    }

    public Equipo getEquipoA() {
        return equipoA;
    }

    public void setEquipoA(Equipo equipoA) {
        this.equipoA = equipoA;
    }

    public Equipo getEquipoB() {
        return equipoB;
    }

    public void setEquipoB(Equipo equipoB) {
        this.equipoB = equipoB;
    }

    public int getIdjugador() {
        return idjugador;
    }

    public void setIdjugador(int idjugador) {
        this.idjugador = idjugador;
    }

    public boolean isTurnoEquipoA() {
        return turnoEquipoA;
    }

    public void setTurnoEquipoA(boolean turnoEquipoA) {
        this.turnoEquipoA = turnoEquipoA;
    }

    public int getPuntajeMonona() {
        return puntajeMonona;
    }

    public void setPuntajeMonona(int puntajeMonona) {
        this.puntajeMonona = puntajeMonona;
    }

    public int getPuntajeEngarzada() {
        return puntajeEngarzada;
    }

    public void setPuntajeEngarzada(int puntajeEngarzada) {
        this.puntajeEngarzada = puntajeEngarzada;
    }

    public int getPuntajeHueco() {
        return puntajeHueco;
    }

    public void setPuntajeHueco(int puntajeHueco) {
        this.puntajeHueco = puntajeHueco;
    }

    public int getPuntajePalmo() {
        return puntajePalmo;
    }

    public void setPuntajePalmo(int puntajePalmo) {
        this.puntajePalmo = puntajePalmo;
    }

    public int getPuntajeTimbre() {
        return puntajeTimbre;
    }

    public void setPuntajeTimbre(int puntajeTimbre) {
        this.puntajeTimbre = puntajeTimbre;
    }

}
