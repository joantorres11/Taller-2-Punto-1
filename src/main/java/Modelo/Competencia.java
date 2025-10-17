/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USER
 */
public class Competencia {
    
    private String nombreEvento;
    private List<Equipo> equipos; 

    public Competencia(String nombreEvento) {
        this.nombreEvento = nombreEvento;
        this.equipos = new ArrayList<>();
    }
    
    public String getNombreEvento() {
        return nombreEvento;
    }

    public void setNombreEvento(String nombreEvento) {
        this.nombreEvento = nombreEvento;
    }
    
    public List<Equipo> getEquipos() {
        return equipos;
    }

    public void setEquipos(List<Equipo> equipos) {
        this.equipos = equipos;
    }

    public void agregarEquipo(Equipo e) {
        this.equipos.add(e);
    }
    
    public String generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Reporte del Evento: ").append(nombreEvento).append(" ---\n");
        if (equipos.isEmpty()) {
            sb.append("No hay equipos inscritos.\n");
        } else {
            for (Equipo e : equipos) {
                sb.append(e.obtenerDatosEquipo()); 
            }
        }
        return sb.toString();
    }
}
