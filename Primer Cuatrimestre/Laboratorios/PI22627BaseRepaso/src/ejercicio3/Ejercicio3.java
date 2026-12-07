package ejercicio3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

import org.jgrapht.Graph;

import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;
import us.lsi.graphs.views.SubGraphView;

public class Ejercicio3 {

    public static Graph<Persona, Parentesco> aA(Graph<Persona, Parentesco> g) {
        Predicate<Persona> pv = v -> {
        	List<Persona> ps = gP(g, v);
        	if (ps.size() != 2) {
        		return false;
        	}	
        	Persona p1 = ps.get(0);
        	Persona p2 = ps.get(1);
        	return p1.ciudad().equals(p2.ciudad()) 
        			&& p1.nacimiento().equals(p2.nacimiento());
        };
        
        Predicate<Parentesco> pe = e -> true;
        
        return SubGraphView.of(g, pv, pe);
    }
    
    private static List<Persona> gP(Graph<Persona, Parentesco> g, Persona p) {
    	return g.incomingEdgesOf(p).stream()
    			.map(g::getEdgeSource)
    			.toList();
    }

    public static void mA(Graph<Persona, Parentesco> g,
            Graph<Persona, Parentesco> vt, String f) {
        GraphColors.toDot(g, 
        		f,
        		v -> v.toString(),
        		e -> "",
        		v -> GraphColors.colorIf(Color.blue, vt.containsVertex(v)),
    			e -> GraphColors.colorIf(Color.blue, vt.containsEdge(e)));
    }

    public static Set<Persona> aB(Graph<Persona, Parentesco> g, 
    		Persona p) {
        Set<Persona> as = new HashSet<Persona>();
        gAs(g, p, as);
        return as;
    }
    
    private static void gAs(Graph<Persona, Parentesco> g, 
    		Persona p, Set<Persona> as) {
    	for (Persona ps : gP(g, p)) {
    		if (as.add(ps)) {
    			gAs(g, ps, as);
    		}
    	}
    }

    public static void mB(Graph<Persona, Parentesco> g, Persona p,
            Set<Persona> as, String f) {
        GraphColors.toDot(g, 
        		f,
        		v -> v.toString(),
        		e -> "",
        		v -> {
        			if (v.equals(p)) {
        				return GraphColors.color(Color.red);
        			} else if (as.contains(v)) {
        				return GraphColors.color(Color.blue);
        			}
        			return GraphColors.color(Color.black);
        		},
        		e -> GraphColors.color(Color.black));
    }

    public static ParentescoEnumerado apartadoC(Graph<Persona, Parentesco> g, Persona p1, Persona p2) {
        if (p1.equals(p2)) {
        	return ParentescoEnumerado.Otras;
        }
        
        Set<Persona> psP1 = new HashSet<Persona>(gP(g, p1)); 
        Set<Persona> psP2 = new HashSet<Persona>(gP(g, p2)); 
        
        if (!Collections.disjoint(psP1, psP2)) {
        	return ParentescoEnumerado.Hermanas;
        } 
        
        Set<Persona> asP1 = new HashSet<Persona>(gA(g, psP1)); 
        Set<Persona> asP2 = new HashSet<Persona>(gA(g, psP2)); 
        
        if (!Collections.disjoint(asP1, asP2)) {
        	return ParentescoEnumerado.Primas;
        }
        
        return ParentescoEnumerado.Primas;
    }
    
    private static Set<Persona> gA(Graph<Persona, Parentesco> g,
    		Set<Persona> ps) {
    	Set<Persona> as = new HashSet<Persona>();
    	for (Persona p : ps) {
    		as.addAll(gP(g, p));
    	}
    	return as;
    }

    public static Set<Persona> apartadoD(Graph<Persona, Parentesco> g) {
        // TODO: completar.
        return null;
    }

    public static void mostrarGrafoApartadoD(Graph<Persona, Parentesco> g, Set<Persona> personas, String file) {
        // TODO: completar.
    }

    public static Set<Persona> apartadoE(Graph<Persona, Parentesco> g) {
        // TODO: completar.
        return null;
    }

    public static void mostrarGrafoApartadoE(Graph<Persona, Parentesco> g, Set<Persona> personas, String file) {
        // TODO: completar.
    }
}
