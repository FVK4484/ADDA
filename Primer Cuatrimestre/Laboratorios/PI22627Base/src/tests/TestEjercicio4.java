package tests;

import java.util.List;
import java.util.Set;

import org.jgrapht.Graph;

import ejercicio4.Ciudad;
import ejercicio4.Ejercicio4;
import ejercicio4.Trayecto;
import us.lsi.graphs.Graphs2;
import us.lsi.graphs.GraphsReader;

public class TestEjercicio4 {

    public static void main(String[] args) {
    	
    	testEjercicio4("Ejercicio4_1", 1);
    	testEjercicio4("Ejercicio4_2", 2); 
    	testEjercicio4("Ejercicio4_3", 3); 
    	
    }
    
    private static void testEjercicio4(String file, Integer numero) {
    	Graph<Ciudad, Trayecto> g = GraphsReader.newGraph(
    			"resources/Ejercicio4/"+ file + ".txt",
                Ciudad::ofFormat,
                Trayecto::ofFormat,
                Graphs2::simpleWeightedGraph);

        List<Set<Ciudad>> grupos = Ejercicio4.apartadoA(g);
        System.out.println(" Apartado A. Número de grupos de ciudades: " + grupos.size());
        for (int i = 0; i < grupos.size(); i++) {
            System.out.println("	- Grupo " + (i + 1) + ": " + grupos.get(i));
        }
        Ejercicio4.mostrarGrafoApartadoA(g, grupos, "results/Ejercicio4_" + numero + "_A.gv");
        
        Set<Ciudad> grupo = Ejercicio4.apartadoB(grupos);
        System.out.println(" Apartado B. Número de ciudades: " + grupo.size());
        System.out.println("	- Ciudades conectadas entre sí con más puntuación: " + grupo);
        Ejercicio4.mostrarGrafoApartadoB(g, grupo, "results/Ejercicio4_" + numero + "_B.gv");
        
    }
    
}
