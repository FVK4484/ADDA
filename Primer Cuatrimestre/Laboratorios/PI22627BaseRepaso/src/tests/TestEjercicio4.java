package tests;

import java.util.List;
import java.util.Set;

import org.jgrapht.Graph;
import org.jgrapht.GraphPath;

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
    
    private static void testEjercicio4(String f, Integer n) {
    	
    	Graph<Ciudad, Trayecto> g = GraphsReader.newGraph(
    			"resources/Ejercicio4/"+ f + ".txt",
                Ciudad::ofFormat,
                Trayecto::ofFormat,
                Graphs2::simpleWeightedGraph);
    	
    	Graph<Ciudad, Trayecto> gw = GraphsReader.newGraph(
    			"resources/Ejercicio4/"+ f + ".txt",
                Ciudad::ofFormat,
                Trayecto::ofFormat,
                Graphs2::simpleWeightedGraph,
                Trayecto::duracion);
    	
    	Graph<Ciudad, Trayecto> gd = GraphsReader.newGraph(
    			"resources/Ejercicio4/"+ f + ".txt",
                Ciudad::ofFormat,
                Trayecto::ofFormat,
                Graphs2::simpleDirectedWeightedGraph,
                Trayecto::duracion);
    	
    	System.out.println("==================================================================");
    	System.out.println("\nApartado A):");
    	List<Set<Ciudad>> l = Ejercicio4.aA(g);
    	System.out.println("Número de grupos: " + l.size());
    	for (int i = 0; i < l.size(); i++) {
    		System.out.println("Grupo " + (i + 1) + ": " + l.get(i));
    	}
    	Ejercicio4.mA(g, l, "results/Ejercicio4_" + n + "_A.gv");
    	
    	System.out.println("\nApartado B):");
    	Set<Ciudad> s = Ejercicio4.aB(l);
    	System.out.println("Ciudades: " + s);
    	int pt = 0;
    	for (Ciudad c : s) {
    		pt += c.puntuacion();
    	}
    	System.out.println("Puntuación total: " + pt);
    	Ejercicio4.mB(g, s, "results/Ejercicio4_" + n + "_B.gv");
    	
    	System.out.println("\nApartado C):");
    	GraphPath<Ciudad, Trayecto> cs = Ejercicio4.aC(g);
    	System.out.println("Ciclo: " + (cs == null ? "No existe un ciclo Hamiltoniano" : cs));
    	if (cs != null) {
    		double prt = 0;
    		for (Trayecto c : cs.getEdgeList()) {
        		prt += c.precio();
        	}
    		System.out.println("Precio: " + prt + " euros");
    	}
    	Ejercicio4.mC(g, cs, "results/Ejercicio4_" + n + "_C.gv");
    	
    	System.out.println("\nApartado D):");
    	List<GraphPath<Ciudad, Trayecto>> lc = Ejercicio4.aD(gw);
    	for (int i = 0; i < lc.size(); i++) {
    		if (lc.get(i) != null) {
    			System.out.println("Grupo " + (i + 1) + ": " 
    		+ lc.get(i).getEndVertex().nombre() + " - " 
    		+ lc.get(i).getStartVertex().nombre() + " / Tiempo: " + lc.get(i).getWeight() + "min");
    			System.out.println("Camino: " + lc.get(i).getVertexList());
    		} else {
    			System.out.println("Grupo " + (i + 1) + ": No hay dos ciudades no adyacentes");
    		}
    	}
    	Ejercicio4.mD(g, lc, "results/Ejercicio4_" + n + "_D.gv");
    	
    	System.out.println("\nApartado E):");
    	GraphPath<Ciudad, Trayecto> cc = Ejercicio4.aE(gd);
    	System.out.println("Ciclo: " + (cc.getVertexList() == null ? "No hay camino crítico" : "El camino crítico es: " + cc.getVertexList()));
    	Ejercicio4.mE(gd, cc, "results/Ejercicio4_" + n + "_E.gv");
    }
    
}
