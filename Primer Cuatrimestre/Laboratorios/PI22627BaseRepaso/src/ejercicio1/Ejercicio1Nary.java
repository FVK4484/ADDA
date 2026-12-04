package ejercicio1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import us.lsi.tiposrecursivos.TEmpty;
import us.lsi.tiposrecursivos.TLeaf;
import us.lsi.tiposrecursivos.TNary;
import us.lsi.tiposrecursivos.Tree;

public class Ejercicio1Nary {

    public static Set<String> p(Tree<Character> t) {
        return p(t, new ArrayList<Character>(), new HashSet<String>());
    }
    
    public static Set<String> p(Tree<Character> t, List<Character> l, 
    		Set<String> s) {
    	switch (t) {
    		case TEmpty () -> {}
    		case TLeaf (var lb) -> {
    			l.add(lb);
    			if (esP(l)) {
    				s.add(laS(l));
    			}
    			l.removeLast();
    		}
    		case TNary (var lb, var ch) -> {
    			l.add(lb);
    			ch.forEach(n -> p(n, l, s));
    			l.removeLast();
    		}
    	}
    	return s;
    }
    
    private static boolean esP(List<Character> l) {
    	int i = 0;
    	int j = l.size() - 1;
    	while (i < j) {
    		if (!l.get(i).equals(l.get(j))) {
    			return false;
    		}
    		i++;
    		j--;
    	}
    	return true;
    }
    
    private static String laS(List<Character> l) {
    	StringBuilder s = new StringBuilder();
    	for (Character c : l) {
    		s.append(c);
    	}
    	return s.toString();
    }
    
}
