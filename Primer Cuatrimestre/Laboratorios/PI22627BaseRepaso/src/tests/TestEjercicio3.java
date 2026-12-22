package tests;

import java.util.Set;

import org.jgrapht.Graph;

import ejercicio3.Ejercicio3;
import ejercicio3.Parentesco;
import ejercicio3.ParentescoEnumerado;
import ejercicio3.Persona;
import us.lsi.graphs.Graphs2;
import us.lsi.graphs.GraphsReader;

public class TestEjercicio3 {
	public static void main(String[] args) {
		testsEjercicio3("resources/Ejercicio3/Ejercicio3_1.txt", "1", "Javier", "Lucía", "Pablo");
	    testsEjercicio3("resources/Ejercicio3/Ejercicio3_2.txt", "2", "Diego", "Lucía", "Diego");
	    testsEjercicio3("resources/Ejercicio3/Ejercicio3_3.txt", "3", "Daniel", "Javier", "José");
	}
	
	 private static Persona bP(Graph<Persona, Parentesco> g, String nombre) {
	        return g.vertexSet().stream()
	                .filter(p -> p.nombre().equals(nombre))
	                .findFirst()
	                .orElseThrow(() -> new IllegalArgumentException("No existe la persona: " + nombre));
	    }
	 
	 public static void testsEjercicio3(String f, String n, String nB, String nC1, String nC2) {
	        Graph<Persona, Parentesco> g = GraphsReader.newGraph(
	                f,
	                Persona::ofFormat,
	                Parentesco::ofFormat,
	                Graphs2::simpleDirectedGraph);
	        
	        System.out.println("==================================================================");
	        System.out.println("\nApartado A):");
	        Graph<Persona, Parentesco> vA = Ejercicio3.aA(g);
	        System.out.println("Personas de la vista: " + vA.vertexSet());
	        Ejercicio3.mA(g, vA, "results/Ejercicio3_" + n + "_A.gv");
	        
	        System.out.println("\nApartado B):");
	        Persona pB = bP(g, nB);
	        Set<Persona> vB = Ejercicio3.aB(g, pB);
	        System.out.println("Ancestros de " + nB + ": " + vB);
	        Ejercicio3.mB(g, pB, vB, "results/Ejercicio3_" + n + "_B.gv");
	        
	        System.out.println("\nApartado C):");
	        Persona pC1 = bP(g, nC1);
	        Persona pC2 = bP(g, nC2);
	        ParentescoEnumerado aC = Ejercicio3.aC(g, pC1, pC2);
	        System.out.println(nC1 + " y " + nC2 + " son : " + aC.toString());
	        
	        System.out.println("\nApartado D):");
	        Set<Persona> aD = Ejercicio3.aD(g);
	        System.out.println("Personas con hijos con distintas personas: " + (aD.isEmpty() ? "No hay" : aD));
	        Ejercicio3.mD(g, aD, "results/Ejercicio3_" + n + "_D.gv");
	        
	        System.out.println("\nApartado E):");
	        Set<Persona> aE = Ejercicio3.aE(g);
	        System.out.println("Conjunto mínimo: " + aE);
	        System.out.println("Número mínimo de personas: " + aE.size());
	        Ejercicio3.mE(g, aE, "results/Ejercicio3_" + n + "_E.gv");	     
	 }
	
}
