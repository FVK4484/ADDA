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
    	tE3("resources/Ejercicio3/Ejercicio3_1.txt", "1", "Javier", 
    			"Lucía", "Pablo");		
    	tE3("resources/Ejercicio3/Ejercicio3_2.txt", "2", "Diego", 
    			"Lucía", "Diego");	
    	tE3("resources/Ejercicio3/Ejercicio3_3.txt", "3", "Daniel", 
    			"Javier", "José");	
    }
    
	private static Persona bP(Graph<Persona, Parentesco> g, String nB) {	
		return g.vertexSet().stream()
				.filter(p -> p.nombre().equals(nB))
				.findAny()
				.orElseThrow(() -> new IllegalArgumentException("No existe "
						+ "la persona" + nB));
	}
    
    private static void tE3(String f, String n, String nB, 
    		String nC1, String nC2) {
    	
    	Graph<Persona, Parentesco> g = GraphsReader.newGraph(
                f,
                Persona::ofFormat,
                Parentesco::ofFormat,
                Graphs2::simpleDirectedGraph);
    	
    	System.out.println("--------------------------------------------" 
    			+ "-----------------------------------------------------");
    	System.out.println(" EJERCICIO " + n);
    	System.out.println("--------------------------------------------" 
    			+ "-----------------------------------------------------");
    	
    	System.out.println(" APARTADO A: ");
    	Graph<Persona, Parentesco> aA = Ejercicio3.aA(g);
    	System.out.println(" Personas de la vista: " + aA.vertexSet());
    	Ejercicio3.mA(g, aA, "results/Ejercicio3_" + n + "_A.gv");  
    	System.out.println();
    	
    	System.out.println(" APARTADO B: ");
    	Set<Persona> aB = Ejercicio3.aB(g, bP(g, nB));
    	System.out.println(" Conjunto de ancestros: " + aB);
    	Ejercicio3.mB(g, bP(g, nB), aB, "results/Ejercicio3_" + n + "_B.gv");  
    	System.out.println();
    	
    }
    
}
