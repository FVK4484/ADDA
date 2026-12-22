package ejercicio4;

import java.util.Comparator;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.alg.connectivity.ConnectivityInspector;
import org.jgrapht.alg.shortestpath.AllDirectedPaths;
import org.jgrapht.alg.shortestpath.FloydWarshallShortestPaths;
import org.jgrapht.alg.tour.HeldKarpTSP;

import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;
import us.lsi.graphs.views.SubGraphView;

public class Ejercicio4 {
	
//	4. Un grupo de amigos desea visitar una serie de ciudades haciendo uso de un tipo de
//	transporte que sólo relaciona algunas de ellas. Se tiene un grafo no dirigido y ponderado
//	cuyos vértices son dichas ciudades y cuyas aristas representan los posibles trayectos entre
//	ellas. De cada Ciudad se conoce su puntuación (valor entero en [1,5]), basada en el interés
//	que tienen dicho grupo de personas en visitarla, y de cada Trayecto se conoce su precio
//	y duración.
	
//	a. Determine cuántos grupos de ciudades hay y cuál es su composición. Dos
//	ciudades pertenecen al mismo grupo si están relacionadas directamente entre sí o
//	si existen algunas ciudades intermedias que las relacionan. Muestre el grafo
//	configurando su apariencia de forma que se coloree cada grupo de un color
//	diferente.
    public static List<Set<Ciudad>> aA(Graph<Ciudad, Trayecto> g) {
        ConnectivityInspector<Ciudad, Trayecto> i = new ConnectivityInspector<Ciudad, Trayecto>(g);
        return i.connectedSets();
    }

    public static void mA(Graph<Ciudad, Trayecto> g, List<Set<Ciudad>> l, String f) {
    	ConnectivityInspector<Ciudad, Trayecto> i = new ConnectivityInspector<Ciudad, Trayecto>(g);
    	GraphColors.toDot(g,
        		f,
        		v -> v.toString(),
        		e -> "",
        		v -> GraphColors.color(aCl((Ciudad) v, l, i)),
        		e -> GraphColors.color(aCl(g.getEdgeSource(e), l, i)));
    }
    
    private static Color aCl(Ciudad v, List<Set<Ciudad>> l, 
    		ConnectivityInspector<Ciudad, Trayecto> i) {
		Color[] vc = Color.values();
		Set<Ciudad> cs = i.connectedSetOf(v);
		return vc[l.indexOf(cs)];
	}
	
//    b. Determine cuál es el grupo de ciudades a visitar si se deben elegir las ciudades
//    conectadas entre sí que maximice la suma total de las puntuaciones. Muestre el
//    grafo configurando su apariencia de forma que se resalten dichas ciudades.
    public static Set<Ciudad> aB(List<Set<Ciudad>> grupos) {
        return grupos.stream()
        		.max(Comparator.comparingInt(gr -> gr.stream()
        				.mapToInt(Ciudad::puntuacion)
        				.sum()))
        		.get();
    }

    public static void mB(Graph<Ciudad, Trayecto> g, Set<Ciudad> gr, String f) {
        GraphColors.toDot(g, 
        		f,
        		v -> v.toString(),
        		e -> "",
        		v -> GraphColors.colorIf(Color.blue, gr.contains(v)),
        		e -> GraphColors.color(Color.black));
    }

//    c. Determine cuál es el grupo de ciudades a visitar si se deben elegir las ciudades
//    conectadas entre sí que den lugar al camino cerrado de menor precio que pase por
//    todas ellas una única vez. Muestre el grafo configurando su apariencia de forma
//    que se resalte dicho camino.
    public static GraphPath<Ciudad, Trayecto> aC(Graph<Ciudad, Trayecto> g) {
        ConnectivityInspector<Ciudad, Trayecto> i = new ConnectivityInspector<>(g);
        HeldKarpTSP<Ciudad, Trayecto> tsp = new HeldKarpTSP<>();

        return i.connectedSets().stream()
        		.filter(gr -> gr.size() >= 3)
        		.map(gr -> SubGraphView.of(g, v -> gr.contains(v)))
        		.map(sg -> tsp.getTour(sg))
        		.filter(Objects::nonNull)
        		.min(Comparator.comparingDouble(GraphPath::getWeight))
        		.orElse(null);
    }

    public static void mC(Graph<Ciudad, Trayecto> g, GraphPath<Ciudad, Trayecto> ca, String f) {
        GraphColors.toDot(g, 
                f,
                v -> v.toString(),
                e -> e.precio().toString() + " euros",
                v -> GraphColors.colorIf(Color.blue, ca != null && ca.getVertexList().contains(v)),
                e -> GraphColors.colorIf(Color.blue, ca != null && ca.getEdgeList().contains(e)));
    }
    
//    d. De cada grupo de ciudades, determinar cuáles son las 2 ciudades (no conectadas
//    directamente entre sí) entre las que se puede viajar en un menor tiempo. Muestre
//    el grafo configurando su apariencia de forma que se resalten las ciudades y el
//    camino entre ellas.
    public static List<GraphPath<Ciudad, Trayecto>> aD(Graph<Ciudad, Trayecto> g) {
        
        var fw = new FloydWarshallShortestPaths<>(g);
        var grupos = new ConnectivityInspector<>(g).connectedSets();

        return grupos.stream()
            .map(grupo -> grupo.stream()
                .flatMap(c1 -> grupo.stream()
                    .filter(c2 -> !c1.equals(c2) && !g.containsEdge(c1, c2))
                    .map(c2 -> fw.getPath(c1, c2)))
                .min(Comparator.comparingDouble(GraphPath::getWeight))
                .orElse(null))
            .toList();
    }

    public static void mD(Graph<Ciudad, Trayecto> g, List<GraphPath<Ciudad, Trayecto>> caminos, String f) {
        Set<Ciudad> extremos = caminos.stream()
                .filter(Objects::nonNull)
                .flatMap(p -> Stream.of(p.getStartVertex(), p.getEndVertex()))
                .collect(Collectors.toSet());

        Set<Trayecto> aristas = caminos.stream()
                .filter(Objects::nonNull)
                .flatMap(p -> p.getEdgeList().stream())
                .collect(Collectors.toSet());

        GraphColors.toDot(
                g,
                f,
                v -> v.toString(),
                e -> e.duracion() + " min",
                v -> GraphColors.colorIf(Color.red, extremos.contains(v)),
                e -> GraphColors.colorIf(Color.blue, aristas.contains(e))
        );
    }
    
 // e. Camino crítico (camino dirigido de máxima duración)
    public static GraphPath<Ciudad, Trayecto> aE(Graph<Ciudad, Trayecto> g) {
        
        var alg = new AllDirectedPaths<>(g);

        Set<Ciudad> origenes = g.vertexSet().stream()
                .filter(v -> g.inDegreeOf(v) == 0)
                .collect(Collectors.toSet());
        Set<Ciudad> destinos = g.vertexSet().stream()
                .filter(v -> g.outDegreeOf(v) == 0)
                .collect(Collectors.toSet());

        return alg.getAllPaths(origenes, destinos, true, null).stream()
                .max(Comparator.comparingDouble(GraphPath::getWeight))
                .orElse(null); 
    }

    public static void mE(Graph<Ciudad, Trayecto> g, GraphPath<Ciudad, Trayecto> critico, String f) {
        GraphColors.toDot(
                g,
                f,
                v -> v.toString(),
                e -> e.duracion() + " min",
                v -> GraphColors.colorIf(Color.red, critico != null && critico.getVertexList().contains(v)),
                e -> GraphColors.colorIf(Color.red, critico != null && critico.getEdgeList().contains(e))
        );
    }
    	
}
