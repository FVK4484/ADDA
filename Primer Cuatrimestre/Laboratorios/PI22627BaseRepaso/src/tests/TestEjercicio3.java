package tests;

import java.util.Set;

import org.jgrapht.Graph;

import ejercicio3.Ejercicio3;
import ejercicio3.Parentesco;
import ejercicio3.Persona;
import us.lsi.graphs.Graphs2;
import us.lsi.graphs.GraphsReader;

public class TestEjercicio3 {
	public static void main(String[] args) {
		testsEjercicio3("resources/Ejercicio3/Ejercicio3_1.txt", "1", "Javier", "Lucía", "Pablo");
	    testsEjercicio3("resources/Ejercicio3/Ejercicio3_2.txt", "2", "Diego", "Lucía", "Diego");
	    testsEjercicio3("resources/Ejercicio3/Ejercicio3_3.txt", "3", "Daniel", "Javier", "José");
	}
	
	 private static Persona buscarPersona(Graph<Persona, Parentesco> g, String nombre) {
	        return g.vertexSet().stream()
	                .filter(p -> p.nombre().equals(nombre))
	                .findFirst()
	                .orElseThrow(() -> new IllegalArgumentException("No existe la persona: " + nombre));
	    }
	 
	 public static void testsEjercicio3(String file, String letra, String nombreB, String nombreC1, String nombreC2) {
	        Graph<Persona, Parentesco> g = GraphsReader.newGraph(
	                file,
	                Persona::ofFormat,
	                Parentesco::ofFormat,
	                Graphs2::simpleDirectedGraph);
	        
	        System.out.println("==================================================================");
	        System.out.println("Archivo de entrada: " + file);

	        // --- APARTADO A ---
	        System.out.println("\nApartado A):");
	        Graph<Persona, Parentesco> vistaA = Ejercicio3.aA(g);
	        System.out.println("Personas de la vista: " + vistaA.vertexSet());
	        Ejercicio3.mA(g, vistaA, "results/Ejercicio3_" + letra + "_A.gv");
	 }
	
}
