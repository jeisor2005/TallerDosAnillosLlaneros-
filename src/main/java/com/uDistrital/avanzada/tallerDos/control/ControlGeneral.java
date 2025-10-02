/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uDistrital.avanzada.tallerDos.control;

import java.util.ArrayList;
import java.util.List;

/**
 * Se responsabiliza de hacer las conexiones entre los controles y continuar la
 * comunicacion
 *
 * @author Alex
 */
public class ControlGeneral {

  // Controles especializados (una responsabilidad cada uno)
  private final ControlEquipos        cEquipos        = new ControlEquipos();
  private final ControlProperties     cProps          = new ControlProperties();
  private final ControlSerializacion  cSer            = new ControlSerializacion();
  private final ControlRAF            cRaf            = new ControlRAF();
  private final ControlJuego          cJuego          = new ControlJuego();

  // Control de la Vista (inyectamos this para comunicación por vecino)
  private final ControlVista          cVista;

  public ControlGeneral() {
    // 1) Vista se crea desde ControlVista (no al revés), inyectando el General
    this.cVista = new ControlVista(this);

    // 2) Cargar equipos previos si hay .ser (opcional)
    try {
      var rec = cSer.deserializarEquipos();
      if (!rec.isEmpty()) cEquipos.reemplazarTodos(rec);
      cVista.actualizarEquiposEnVista(cEquipos.listar());
    } catch (Exception ignored) {}
  }

  // ===================== Entradas desde la Vista (a través de ControlVista) =====================

  /** Vista -> General -> Properties -> (datos) -> Equipos -> Vista */
  public String cargarEquiposDesdeProperties(java.io.File f) {
    try {
      var nuevos = cProps.cargarDesdeProperties(f); // LECTURA (especializado)
      cEquipos.reemplazarTodos(nuevos);             // ACTUALIZA COLECCIÓN (especializado)
      cVista.actualizarEquiposEnVista(cEquipos.listar()); // REFRESCA combos en la vista
      return "Equipos cargados: " + cEquipos.total() + "\n";
    } catch (Exception ex) {
      return "Error cargando equipos: " + ex.getMessage() + "\n";
    }
  }

  /** Vista -> General -> Equipos (buscar por nombre) -> (datos) -> Juego (iniciar) */
  public String iniciarPartida(String nombreA, String nombreB) {
    Equipo a = cEquipos.buscarPorNombre(nombreA);
    Equipo b = cEquipos.buscarPorNombre(nombreB);
    return cJuego.iniciar(a, b);
  }

  /** Vista -> General -> Juego (siguiente lanzamiento) y si termina -> RAF (registrar) */
  public ControlJuego.Lanzamiento siguienteLanzamiento() {
    var r = cJuego.siguienteLanzamiento();
    if (!r.hayError() && r.finPartida && r.ganador != null) {
      try {
        cRaf.escribirRegistroRonda("RND%05d".formatted(r.ronda), r.ganador, true);
      } catch (Exception ignored) {}
    }
    return r;
  }

  /** Vista -> General -> Juego (mensaje informativo de "otra ronda") */
  public String nuevaRonda() {
    return cJuego.nuevaRonda();
  }

  /** Vista -> General -> Serialización (guardar equipos) */
  public void guardarEstado() {
    try {
      cSer.serializarEquipos(new ArrayList<>(cEquipos.listar()));
    } catch (Exception ignored) {}
  }

  /** Vista -> General -> RAF (leer historial) -> Vista */
  public List<ArchivoAccesoAleatorio.Registro> obtenerHistorial() {
    try {
      return cRaf.leerHistorial();
    } catch (Exception e) {
      return List.of();
    }
  }
}
