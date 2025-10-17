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
public class Equipo {
    private String nombre;
    private String pais;
    private List<Competidor> competidores;

    public Equipo(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
        this.competidores = new ArrayList<>();
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getPais(){
        return pais;
    }
    
    public void setPais(String pais){
        this.pais = pais;
    }
    
    public void agregarCompetidor(Competidor c){
        this.competidores.add(c);
    }
    
    public String obtenerDatosEquipo(){
        StringBuilder sb =  new StringBuilder();
        sb.append("=== Equipo: ").append(nombre).append(" (").append(pais).append(") ===\n");
        if (competidores.isEmpty()) {
            sb.append("No hay competidores registrados en este equipo.\n");
        } else {
            for (Competidor c : competidores) {
                sb.append("  - ").append(c.toString()).append("\n"); 
            }
        }
        return sb.toString();
    }
    
    
}
