/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uDistrital.avanzada.tallerDos.control;

import com.uDistrital.avanzada.tallerDos.modelo.Equipo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Alex
 */
public class ControlEquipos {

    private final List<Equipo> equipos = new ArrayList<>();

    public void reemplazarTodos(List<Equipo> nuevos) {
        equipos.clear();
        if (nuevos != null) {
            equipos.addAll(nuevos);
        }
    }

    public List<Equipo> listar() {
        return Collections.unmodifiableList(equipos);
    }

    public Equipo buscarPorNombre(String nombre) {
        if (nombre == null) {
            return null;
        }
        for (Equipo e : equipos) {
            if (nombre.equals(e.getNombre())) {
                return e;
            }
        }
        return null;
    }

    public int total() {
        return equipos.size();
    }
}



