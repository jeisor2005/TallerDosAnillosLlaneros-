/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uDistrital.avanzada.tallerDos.modelo;

import java.io.Serializable;

/**
 * Representa los Datos y puntajes del juego implementa serializable para
 * guardar y cargar
 *
 * @author Alex
 */
public class Juego implements Serializable {

    private int rondaActual;
    //Los dos equipos que se enfrentan en el juegoW
    private Equipo equipoA;
    private Equipo equipoB;
    private int puntosA;
    private int puntosB;
    private int idxjugador; //Representa el jugador activo en su turno
    private boolean turnoEquipoA; //Nos permite evaluar de quien es turno
    private boolean enMuerteSubita;

    //Parametros del juego
    private int puntajeMonona = 8;
    private int puntajeEngarzada = 5;
    private int puntajeHueco = 3;
    private int puntajePalmo = 2;
    private int puntajeTimbre = 1;
    private int metaPuntos = 21;

    /**
     * @return número de la ronda actual
     */
    public int getRondaActual() {
        return rondaActual;
    }

    /**
     * @param rondaActual establece la ronda actual
     */
    public void setRondaActual(int rondaActual) {
        this.rondaActual = rondaActual;
    }

    /**
     * @return el equipo A
     */
    public Equipo getEquipoA() {
        return equipoA;
    }

    /**
     * @param equipoA asigna el equipo A
     */
    public void setEquipoA(Equipo equipoA) {
        this.equipoA = equipoA;
    }

    /**
     * @return el equipo B
     */
    public Equipo getEquipoB() {
        return equipoB;
    }

    /**
     * @param equipoB asigna el equipo B
     */
    public void setEquipoB(Equipo equipoB) {
        this.equipoB = equipoB;
    }

    /**
     * @return puntaje del equipo A
     */
    public int getPuntosA() {
        return puntosA;
    }

    /**
     * @param puntosA asigna el puntaje al equipo A
     */
    public void setPuntosA(int puntosA) {
        this.puntosA = puntosA;
    }

    /**
     * @return puntaje del equipo B
     */
    public int getPuntosB() {
        return puntosB;
    }

    /**
     * @param puntosB asigna el puntaje al equipo B
     */
    public void setPuntosB(int puntosB) {
        this.puntosB = puntosB;
    }

    /**
     * @return índice del jugador activo
     */
    public int getIdxjugador() {
        return idxjugador;
    }

    /**
     * @param idxjugador establece el jugador activo
     */
    public void setIdxjugador(int idxjugador) {
        this.idxjugador = idxjugador;
    }

    /**
     * @return true si es turno del equipo A
     */
    public boolean isTurnoEquipoA() {
        return turnoEquipoA;
    }

    /**
     * @param turnoEquipoA define si es turno del equipo A
     */
    public void setTurnoEquipoA(boolean turnoEquipoA) {
        this.turnoEquipoA = turnoEquipoA;
    }

    /**
     * @return true si está en muerte súbita
     */
    public boolean isEnMuerteSubita() {
        return enMuerteSubita;
    }

    /**
     * @param enMuerteSubita activa o desactiva la muerte súbita
     */
    public void setEnMuerteSubita(boolean enMuerteSubita) {
        this.enMuerteSubita = enMuerteSubita;
    }

    /**
     * @return puntos por Monona
     */
    public int getPuntajeMonona() {
        return puntajeMonona;
    }

    /**
     * @param puntajeMonona establece el puntaje de Monona
     */
    public void setPuntajeMonona(int puntajeMonona) {
        this.puntajeMonona = puntajeMonona;
    }

    /**
     * @return puntos por Engarzada
     */
    public int getPuntajeEngarzada() {
        return puntajeEngarzada;
    }

    /**
     * @param puntajeEngarzada establece el puntaje de Engarzada
     */
    public void setPuntajeEngarzada(int puntajeEngarzada) {
        this.puntajeEngarzada = puntajeEngarzada;
    }

    /**
     * @return puntos por Hueco
     */
    public int getPuntajeHueco() {
        return puntajeHueco;
    }

    /**
     * @param puntajeHueco establece el puntaje de Hueco
     */
    public void setPuntajeHueco(int puntajeHueco) {
        this.puntajeHueco = puntajeHueco;
    }

    /**
     * @return puntos por Palmo
     */
    public int getPuntajePalmo() {
        return puntajePalmo;
    }

    /**
     * @param puntajePalmo establece el puntaje de Palmo
     */
    public void setPuntajePalmo(int puntajePalmo) {
        this.puntajePalmo = puntajePalmo;
    }

    /**
     * @return puntos por Timbre
     */
    public int getPuntajeTimbre() {
        return puntajeTimbre;
    }

    /**
     * @param puntajeTimbre establece el puntaje de Timbre
     */
    public void setPuntajeTimbre(int puntajeTimbre) {
        this.puntajeTimbre = puntajeTimbre;
    }

    /**
     * @return puntaje meta para ganar
     */
    public int getMetaPuntos() {
        return metaPuntos;
    }

    /**
     * @param metaPuntos establece el puntaje meta
     */
    public void setMetaPuntos(int metaPuntos) {
        this.metaPuntos = metaPuntos;
    }
}
