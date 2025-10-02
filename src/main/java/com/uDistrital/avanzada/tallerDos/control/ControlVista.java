/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uDistrital.avanzada.tallerDos.control;

import com.uDistrital.avanzada.tallerDos.modelo.Jugador;
import com.uDistrital.avanzada.tallerDos.vista.VentanaPrincipal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;
import javax.swing.SwingUtilities;

/**
 *
 * @author Alex
 */
public class ControlVista implements ActionListener {

  private final VentanaPrincipal vista;
  private final ControlGeneral controlGeneral;
  private volatile boolean reproduciendo = false; // animación lenta

  public ControlVista(ControlGeneral general) {
    this.controlGeneral = general;
    this.vista = new VentanaPrincipal();

    vista.btnCargarProps.addActionListener(this);
    vista.btnIniciar.addActionListener(this);
    vista.btnLanzar.addActionListener(this);
    vista.btnOtraRonda.addActionListener(this);
    vista.btnHistorial.addActionListener(this);
    vista.btnSalir.addActionListener(this);
  }

  @Override
  public void actionPerformed(ActionEvent e) {
    Object src = e.getSource();
    if (src == vista.btnCargarProps)      onCargarProps();
    else if (src == vista.btnIniciar)     onIniciar();
    else if (src == vista.btnLanzar)      onLanzarLento();
    else if (src == vista.btnOtraRonda)   onOtraRonda();
    else if (src == vista.btnHistorial)   onVerHistorial();
    else if (src == vista.btnSalir)       onSalir();
  }

  private void onCargarProps() {
    File f = vista.seleccionarProperties();
    if (f == null) return;
    String msg = controlGeneral.cargarEquiposDesdeProperties(f);
    vista.consola.append(msg);
  }

  private void onIniciar() {
    String a = (String) vista.cbEquipoA.getSelectedItem();
    String b = (String) vista.cbEquipoB.getSelectedItem();
    String msg = controlGeneral.iniciarPartida(a, b);
    if (msg.startsWith("Ronda")) vista.showJuego();
    vista.consola.append(msg);
  }

  private void onLanzarLento() {
    if (reproduciendo) {
      vista.mostrarDialogo("Aviso", "Ya se está reproduciendo la ronda...");
      return;
    }
    reproduciendo = true; vista.btnLanzar.setEnabled(false);

    new Thread(() -> {
      try {
        while (true) {
          var r = controlGeneral.siguienteLanzamiento();
          if (r.hayError()) {
            SwingUtilities.invokeLater(() -> vista.consola.append(r.error));
            break;
          }
          // Popup con jugada
          String popup = (r.jugador != null ? r.jugador.getNombre() : "Jugador")
              + " : " + (r.jugada != null ? r.jugada : "");
          SwingUtilities.invokeLater(() -> vista.mostrarDialogo("Lanzamiento", popup));

          // Consola
          SwingUtilities.invokeLater(() -> {
            vista.consola.append(String.format("[%s] %s obtuvo %d (%s). Totales A=%d, B=%d%n",
                r.equipo != null ? r.equipo.getNombre() : "Equipo",
                r.jugador != null ? r.jugador.getNombre() : "-",
                r.puntosLanzamiento, r.jugada, r.totalA, r.totalB));
            if (r.muerteSubita) vista.consola.append("** Muerte súbita **\n");
          });

          // Fin de partida
          if (r.finPartida && r.ganador != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Ganó ").append(r.ganador.getNombre()).append("\n");
            for (Jugador j : r.ganador.getJugadores()) {
              sb.append("- ").append(j.getNombre()).append(" (\"").append(j.getApodo()).append("\")\n");
            }
            SwingUtilities.invokeLater(() -> vista.mostrarDialogo("Resultado", sb.toString()));
            break;
          }

          try { Thread.sleep(700); } catch (InterruptedException ignored) {}
          if (!r.muerteSubita && r.finMano && r.cambioEquipo) {
            try { Thread.sleep(800); } catch (InterruptedException ignored) {}
          }
        }
      } finally {
        reproduciendo = false;
        SwingUtilities.invokeLater(() -> vista.btnLanzar.setEnabled(true));
      }
    }).start();
  }

  private void onOtraRonda() { vista.consola.append(controlGeneral.nuevaRonda()); }

  private void onVerHistorial() {
    List<ArchivoAccesoAleatorio.Registro> registros = controlGeneral.obtenerHistorial();
    vista.consola.append("\n=== HISTORIAL ===\n");
    for (ArchivoAccesoAleatorio.Registro r : registros) {
      vista.consola.append(r.toString() + "\n");
    }
  }

  private void onSalir() {
    controlGeneral.guardarEstado();
    onVerHistorial();
    vista.cerrarAplicacion();
  }

  public void actualizarEquiposEnVista(List<com.ud.argolla.modelo.entidades.Equipo> equipos) {
    vista.setEquipos(equipos);
  }
}
