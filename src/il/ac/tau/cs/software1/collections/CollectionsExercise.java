package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Character key : map.keySet()) {
				counts.putIfAbsent(key, new HashMap<>());
				Map<String, Integer> innerMap = counts.get(key);
				for (String s : map.get(key)) {
					innerMap.put(s, innerMap.getOrDefault(s, 0) + 1);
				}
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Character key : counts.keySet()) {
			Map<String, Integer> innerMap = counts.get(key);
			int maxCount = 0;
			for (Map.Entry<String, Integer> entry : innerMap.entrySet()) {
				if (entry.getValue() > maxCount) {
					maxCount = entry.getValue();
				}
			}
			result.put(key, maxCount);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	private static class WierdComparator implements Comparator<Integer>{
		private final int p;
		
		public WierdComparator(int p){
			this.p = p;
		}
		@Override
		public int compare(Integer a, Integer b){
			return Double.compare(Math.cos(a%p), Math.cos(b%p));
		}
	}
	
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator <Integer> comparator = new WierdComparator(p);
		Collections.sort(result, comparator);
		return result;
	}
}
