package ejercicio1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import us.lsi.tiposrecursivos.BEmpty;
import us.lsi.tiposrecursivos.BLeaf;
import us.lsi.tiposrecursivos.BTree;
import us.lsi.tiposrecursivos.BinaryTree;

public class Ejercicio1Binary {

    public static Set<String> p(BinaryTree<Character> t) {
    	return p(t, new ArrayList<Character>(), new HashSet<String>());
    }
    
    public static Set<String> p(BinaryTree<Character> t, 
    		List<Character> l, Set<String> s) {
    	switch (t) {
    		case BEmpty() -> {}
    		case BLeaf(var lb) -> {
    			l.add(lb);
    			if (esP(l)) {
    				s.add(laS(l));
    			}
    			l.removeLast();
    		}
    		case BTree(var lb, var i, var d) -> {
    			l.add(lb);
    			p(i, l, s);
    			p(d, l, s);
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
