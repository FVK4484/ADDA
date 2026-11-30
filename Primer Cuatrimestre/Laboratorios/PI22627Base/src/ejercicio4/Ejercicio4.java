package ejercicio4;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.alg.connectivity.ConnectivityInspector;

import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;

public class Ejercicio4 {

	public static List<Set<Ciudad>> apartadoA(Graph<Ciudad, Trayecto> g) {
        ConnectivityInspector<Ciudad, Trayecto> inspector = new ConnectivityInspector<>(g);
        return inspector.connectedSets();
    }

    public static void mostrarGrafoApartadoA(Graph<Ciudad, Trayecto> g, List<Set<Ciudad>> grupos, String file) {
        Color[] paleta = Color.values();
        Map<Ciudad, Color> mapaColores = new HashMap<>();
        for (int i = 0; i < grupos.size(); i++) {
            Color colorGrupo = paleta[i % paleta.length];
            for (Ciudad c : grupos.get(i)) {
                mapaColores.put(c, colorGrupo);
            }
        }
        GraphColors.toDot(g, 
        		file,
                v -> v.toString(),
                e -> "",
                v -> GraphColors.color(mapaColores.getOrDefault(v, Color.black)),
                e -> GraphColors.color(mapaColores.getOrDefault(g.getEdgeSource(e), Color.black)));
    }

    public static Set<Ciudad> apartadoB(List<Set<Ciudad>> grupos) {
    	return grupos.stream()
    			.max(Comparator.comparingInt(grupo -> grupo.stream()
    					.mapToInt(Ciudad::puntuacion)
    					.sum()))
    			.orElse(Set.of());
    }

    public static void mostrarGrafoApartadoB(Graph<Ciudad, Trayecto> g, Set<Ciudad> grupo, String file) {
    	GraphColors.toDot(g, 
        		file,
        		v -> v.nombre() + "/" + v.puntuacion() + "puntos",
        		e -> "",
        		v -> GraphColors.colorIf(Color.blue, grupo.contains(v)),
        		e -> GraphColors.colorIf(Color.blue, grupo.contains(g.getEdgeTarget(e))));
    }

    public static GraphPath<Ciudad, Trayecto> apartadoC(Graph<Ciudad, Trayecto> g, List<Set<Ciudad>> grupos) {
        // TODO: completar.
        return null;
    }

    public static void mostrarGrafoApartadoC(Graph<Ciudad, Trayecto> g, GraphPath<Ciudad, Trayecto> camino, String file) {
        // TODO: completar.
    }

    public static List<GraphPath<Ciudad, Trayecto>> apartadoD(Graph<Ciudad, Trayecto> g, List<Set<Ciudad>> grupos) {
        // TODO: completar.
        return null;
    }

    public static void mostrarGrafoApartadoD(Graph<Ciudad, Trayecto> g,
            List<GraphPath<Ciudad, Trayecto>> caminos, String file) {
        // TODO: completar.
    }
}
