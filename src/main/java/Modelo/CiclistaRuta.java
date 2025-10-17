/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USER
 */
public class CiclistaRuta extends Competidor {
    private String tipoRuta;

    public CiclistaRuta(String tipoRuta, String nombre, int edad, String pais, int rankingMundial, double estatura, double peso, int      puntos) {
        super(nombre, edad, pais, rankingMundial, estatura, peso, puntos);
        this.tipoRuta = tipoRuta;
    }
    
    public String getTipoRuta(){
        return tipoRuta;
    }         
    
    public void setTipoRuta(String tipoRuta){
        this.tipoRuta = tipoRuta;
    }
    
    @Override
    public String toString() {
        return super.toString() + "\nTipo: Ciclista de Ruta\nTipo de Ruta: " + tipoRuta;
    }
    
}
