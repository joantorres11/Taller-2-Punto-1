/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author USER
 */
public class Competidor {
    private String nombre;
    private int edad;
    private String pais;
    private int rankingMundial;
    private double estatura;
    private double peso;
    private int puntos;

    public Competidor(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso, int puntos) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.rankingMundial = rankingMundial;
        this.estatura = estatura;
        this.peso = peso;
        this.puntos = 0;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public int getEdad(){
        return edad;
    }
    
    public String getPais(){
        return pais;
    }
    
    public int getRankingMundial(){
        return rankingMundial;
    }
    
    public double getEstatura(){
        return estatura;
    }
    
    public double getPeso(){
        return peso;
    }
    
    public int getPuntos(){
        return puntos;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setEdad(int edad){
        if(edad > 0){
            this.edad = edad;
        }
    }
    
    public void setPais(String pais){
        this.pais = pais;
    }
    
    public void setRankingMundial(int rankingMundial){
        this.rankingMundial = rankingMundial;
    }
    
    public void setEstatura(double estatura){
        this.estatura = estatura;
    }
    
    public void setPeso(double peso){
        this.peso = peso;
    }
    
    public void setPuntos(int puntos){
        this.puntos = puntos;
    }
    
    public void actualizarRanking(int puntosObtenidos){
        this.puntos += puntosObtenidos;
        
        if(this.puntos >= 100){
            int mejora = this.puntos / 100;
            this.rankingMundial -= mejora;
            if(this.rankingMundial < 1){
                this.rankingMundial = 1;
            }
            this.puntos %= 100;
        }
    }
    
    public String obtenerDatos(){
        return "Competidor: " + this.nombre + "\nPais: " + pais + "\nRanking mundial: " + rankingMundial + "\nPuntos: " + puntos;
    }
    
    @Override
    public String toString(){
        return "Base de datos del competidor: " + "\nNombre: " + nombre + "\nEdad: " + edad+ "\nRanking mundial: " + rankingMundial          + "\nPuntos: " + puntos;
    }
    
    
}
