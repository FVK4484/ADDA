package ejercicio2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import java.util.Map;

import us.lsi.tiposrecursivos.TEmpty;
import us.lsi.tiposrecursivos.TLeaf;
import us.lsi.tiposrecursivos.TNary;
import us.lsi.tiposrecursivos.Tree;

public class Ejercicio2Nary {

    public static Map<Paridad, List<Integer>> eP(Tree<Integer> t) {
        return eP(t, new HashMap<Paridad, List<Integer>>(), 
        		new ArrayList<Integer>(), new ArrayList<Integer>());
    }
    
    public static Map<Paridad, List<Integer>> eP(Tree<Integer> t, 
    		Map<Paridad, List<Integer>> m, List<Integer> lp, 
    		List<Integer> li) {
    	switch (t) {
    		case  TEmpty () -> {}
    		case TLeaf (var lb) -> {}
    		case TNary (var lb, var ch) -> {
    			List<Tree<Integer>> hs = ch;
    			List<Tree<Integer>> nV = new ArrayList<>();
    			for (Tree<Integer> h : hs) {
    				if (!h.isEmpty()) {
    					nV.add(h);
    				}
    			}
    			if (lb > nV.getFirst().optionalLabel().get() 
    					&& lb < nV.getLast().optionalLabel().get()) {
    				if (lb % 2 == 0) {
    					lp.add(lb);
    				} else {
    					li.add(lb);
    				}
    			}
    			for (Tree<Integer> h: hs) {
    				eP(h, m, lp, li);
    			}
    		}
    	}
    	m.put(Paridad.Par, lp);
    	m.put(Paridad.Impar, li);
        return m;
    }
}
