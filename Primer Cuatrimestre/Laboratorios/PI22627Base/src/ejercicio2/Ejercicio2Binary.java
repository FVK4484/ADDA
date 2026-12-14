package ejercicio2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import us.lsi.tiposrecursivos.BEmpty;
import us.lsi.tiposrecursivos.BLeaf;
import us.lsi.tiposrecursivos.BTree;
import us.lsi.tiposrecursivos.BinaryTree;

public class Ejercicio2Binary {

	public static Map<Paridad, List<Integer>> ePP(BinaryTree<Integer> t) {
		return ePP(t, new HashMap<Paridad, List<Integer>>(),new ArrayList<Integer>(), new ArrayList<Integer>());
    }
	
	public static Map<Paridad, List<Integer>> ePP(BinaryTree<Integer> t, Map<Paridad, 
			List<Integer>> m, List<Integer> lp, List<Integer> li) {
		switch (t) {
			case BEmpty() -> {}
			case BLeaf(var lb) -> {}
			case BTree(var lb, var i, var d) -> {
				if (!i.isEmpty() && !d.isEmpty()) {
					if (lb > i.optionalLabel().get() 
							&& lb < d.optionalLabel().get()) {
						if (lb % 2 == 0) {
							lp.add(lb);
						} else {
							li.add(lb);
						}
					}
				}
				ePP(i, m, lp, li);
				ePP(d, m, lp, li);
			}	
		}
		m.put(Paridad.Par, lp);
		m.put(Paridad.Impar, li);
		return m; 
    }
    
}
