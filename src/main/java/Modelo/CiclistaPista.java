/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USER
 */
public class CiclistaPista extends Competidor{
    private String especialidadPista;

    public CiclistaPista(String especialidadPista, String nombre, int edad, String pais, int rankingMundial, double estatura, double      peso, int puntos) {
        super(nombre, edad, pais, rankingMundial, estatura, peso, puntos);
        this.especialidadPista = especialidadPista;
    }
    
    public String getEspecialidadPista(){
        return  especialidadPista;
    }
    
    public void setEspecialidadPista(String especialidadPista){
        this.especialidadPista = especialidadPista;
    }
    
    
    
}
