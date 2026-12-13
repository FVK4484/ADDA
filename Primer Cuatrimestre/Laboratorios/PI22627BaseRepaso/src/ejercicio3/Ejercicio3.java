package ejercicio3;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import org.jgrapht.Graph;
import org.jgrapht.alg.interfaces.VertexCoverAlgorithm;
import org.jgrapht.alg.vertexcover.RecursiveExactVCImpl;
import org.jgrapht.graph.AsUndirectedGraph;

import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;
import us.lsi.graphs.views.SubGraphView;

public class Ejercicio3 {
	
//	3. Se tiene un grafo dirigido no ponderado que representa relaciones familiares entre
//	distintas personas. En concreto, en dicho grafo hay una arista de a hacia b si b es hijo/a
//	de a. De cada persona se conoce un identificador numérico único, su nombre, año y
//	ciudad de nacimiento.

	
//	a. Obtenga una vista del grafo que sólo incluya las personas cuyos padres aparecen
//	en el grafo, y ambos han nacido en la misma ciudad y en el mismo año. Muestre
//	el grafo configurando su apariencia de forma que se resalten los vértices y las
//	aristas de la vista.
    public static Graph<Persona, Parentesco> aA(Graph<Persona, Parentesco> g) {
    	Predicate<Persona> pv = v -> {
    		List<Persona> ps = gPs(g, v);
    		if (ps.size() != 2) {
    			return false;
    		}
    		Persona p1 = ps.get(0);
    		Persona p2 = ps.get(1);
    		return p1.ciudad().equals(p2.ciudad()) 
    				&& p1.nacimiento().equals(p2.nacimiento());
    	};
    	Predicate <Parentesco> pe = e -> true;
    	return SubGraphView.of(g, pv, pe);
    }

    private static List<Persona> gPs(Graph<Persona, Parentesco> g, Persona p) {
		return g.incomingEdgesOf(p).stream()
				.map(g::getEdgeSource).toList();
	}

	public static void mA(Graph<Persona, Parentesco> g,
            Graph<Persona, Parentesco> vt, String f) {
		GraphColors.toDot(g, 
				f,
				v -> v.toString(),
				e -> "",
				v -> GraphColors.colorIf(Color.blue, 
						vt.containsVertex(v)),
				e -> GraphColors.colorIf(Color.blue, 
						vt.containsEdge(e)));
	}
	
//	b. Implemente un algoritmo que dada una persona devuelva un conjunto con todos
//	sus ancestros que aparecen en el grafo. Muestre el grafo configurando su
//	apariencia de forma que se resalte la persona de un color y sus ancestros de otro.
    public static Set<Persona> aB(Graph<Persona, Parentesco> g, Persona p) {
    	Set<Persona> an = new HashSet<Persona>();
    	gAn(g, p, an);
    	return an;
    }

    private static void gAn(Graph<Persona, Parentesco> g, Persona p, 
    		Set<Persona> an) {
    	for (Persona ps : gPs(g, p)) {
    		if (an.add(ps)) {
    			gAn(g, ps, an);
    		}
    	}
	}

	public static void mB(Graph<Persona, Parentesco> g, Persona p,
            Set<Persona> an, String f) {
		GraphColors.toDot(g, 
				f,
				v -> v.toString(),
				e -> "",
				v -> {
					if (an.contains(v)) {
						return GraphColors.color(Color.blue);
					} else if (v.equals(p)) {
						return GraphColors.color(Color.red);
					}
					return GraphColors.color(Color.black);
				},
				e -> GraphColors.color(Color.black));
    }
	
//	c. Implemente un algoritmo que dadas dos personas devuelva un valor entre los
//	posibles del enumerado {Hermanas, Primas, Otras} en función de si esas personas
//	son hermanas, primas hermanas, o ninguna de las dos cosas. Tenga en cuenta que
//	2 personas son hermanas en caso de que tengan al padre o a la madre en común,
//	y primas en caso de tener al menos un abuelo o abuela en común.
    public static ParentescoEnumerado aC(Graph<Persona, Parentesco> g, Persona p1, Persona p2) {
    	Set<Persona> ps1 = new HashSet<Persona>(gPs(g, p1));
    	Set<Persona> ps2 = new HashSet<Persona>(gPs(g, p2));
    	Set<Persona> ab1 = gAs(g, new HashSet<Persona>(ps1));
    	Set<Persona> ab2 = gAs(g, new HashSet<Persona>(ps2));
    	if (!Collections.disjoint(ps1, ps2)) {
    		return ParentescoEnumerado.Hermanas;
    	} else if (!Collections.disjoint(ab1, ab2)) {
    		return ParentescoEnumerado.Primas;
    	}
        return ParentescoEnumerado.Otras;
    }
    
    private static Set<Persona> gAs(Graph<Persona, Parentesco> g, Set<Persona> ps) {
    	Set<Persona> as = new HashSet<Persona>();
    	for (Persona p : ps) {
    		as.addAll(gPs(g, p));
    	}
    	return as;
    }

//    d. Implemente un algoritmo que devuelva un conjunto con todas las personas que
//    tienen hijos/as con distintas personas. Muestre el grafo configurando su apariencia
//    de forma que se resalten las personas de dicho conjunto.
    public static Set<Persona> aD(Graph<Persona, Parentesco> g) {
    	Set<Persona> r = new HashSet<>();
        for (Persona p : g.vertexSet()) {         
        	Set<Persona> hs = gHs(g, p);
            Set<Persona> pja = new HashSet<>();
            for (Persona h : hs) {
                for (Persona ps : gPs(g, h)) {
                    if (!ps.equals(p)) {
                        pja.add(ps);
                    }
                }
            }    
            if (pja.size() > 1) {
                r.add(p);
            }
        }

        return r;
    }

    private static Set<Persona> gHs(Graph<Persona, Parentesco> g, Persona p) {
		return g.outgoingEdgesOf(p).stream()
				.map(g::getEdgeTarget)
				.collect(Collectors.toSet());
	}

	public static void mD(Graph<Persona, Parentesco> g, Set<Persona> p, String f) {
        GraphColors.toDot(g, 
        		f,
        		v -> v.toString(),
        		e -> "",
        		v -> GraphColors.colorIf(Color.blue, p.contains(v)),
        		e -> GraphColors.color(Color.black));
    }
	
//	e. Se desea seleccionar el conjunto mínimo de personas para que se cubran todas
//	las relaciones existentes. Implemente un método que devuelva dicho conjunto.
//	Muestre el grafo configurando su apariencia de forma que se resalten las personas
//	de dicho conjunto.
    public static Set<Persona> aE(Graph<Persona, Parentesco> g) {
        Graph<Persona, Parentesco> gnd = new AsUndirectedGraph<Persona, Parentesco>(g);
        VertexCoverAlgorithm<Persona> vc = new RecursiveExactVCImpl<>(gnd);
        return vc.getVertexCover();
    }

    public static void mE(Graph<Persona, Parentesco> g, Set<Persona> p, String f) {
    	GraphColors.toDot(g, 
    			f,
    			v -> v.toString(),
    			e -> "",
    			v -> GraphColors.colorIf(Color.blue, p.contains(v)),
    			e -> GraphColors.color(Color.black));
    }
    
}
