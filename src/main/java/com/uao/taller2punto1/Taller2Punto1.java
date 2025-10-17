/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.taller2punto1;
import Modelo.CiclistaPista;
import Modelo.CiclistaRuta;
import Modelo.Competencia;
import Modelo.Competidor;
import Modelo.Equipo;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author USER
 */
public class Taller2Punto1 {

    public static void main(String[] args) {
         List<Competidor> listaCompetidores = new ArrayList<>();

        CiclistaPista cp1 = new CiclistaPista("Felipe M.", 25, "Colombia", 5, 1.75, 75.0, "Velocidad", 50);
        CiclistaPista cp2 = new CiclistaPista("Jhon R.", 28, "España", 12, 1.80, 80.5, "Persecución", 30);
        listaCompetidores.add(cp1);
        listaCompetidores.add(cp2);

        CiclistaRuta cr1 = new CiclistaRuta("Richard C.", 30, "Ecuador", 3, 1.70, 65.0, "Escalador",45);
        listaCompetidores.add(cr1);
        
        System.out.println("--- Demostración de Polimorfismo y Sobreescritura (toString) ---");
        for (Competidor c : listaCompetidores) {
            System.out.println(c.toString()); 
        }

        System.out.println("\n--- Demostración de Sobrecarga ---");
        
        System.out.println("Ranking inicial de " + cp1.getNombre() + ": " + cp1.getRankingMundial()); 
        cp1.actualizarRanking(50); 
        System.out.println("Ranking después de 50 puntos: " + cp1.getRankingMundial()); 
        
        cp1.actualizarRanking(80, true); 
        System.out.println("Ranking después de 80 puntos + medalla: " + cp1.getRankingMundial()); 
        
        System.out.println("\nRanking inicial de " + cp2.getNombre() + ": " + cp2.getRankingMundial()); 
        int[] puntosEtapas = {20, 35, 60};
        
        String resultado = cp2.actualizarRanking(puntosEtapas); 
        System.out.println(resultado);
        System.out.println("Ranking final de " + cp2.getNombre() + ": " + cp2.getRankingMundial()); 


        // ----Lógica de Competencia----
        
        Equipo eqColombia = new Equipo("Colombia", "COL");
        eqColombia.agregarCompetidor(cp1);
        Equipo eqEuropa = new Equipo("Europa", "EUR");
        eqEuropa.agregarCompetidor(cp2);
        eqEuropa.agregarCompetidor(cr1);

        Competencia mundialCali = new Competencia("Mundial de Ciclismo de Pista Cali");
        mundialCali.agregarEquipo(eqColombia);
        mundialCali.agregarEquipo(eqEuropa);

        System.out.println("\n--- Reporte de Competencia ---");
        System.out.println(mundialCali.generarReporte());
    }
}
