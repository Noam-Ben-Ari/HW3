package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		Map<Character, Integer> result = new HashMap<>();
		
		for (Map<Character, Set<String>> map : mapsList) {
			
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key = entry.getKey();
				counts.putIfAbsent(key, new HashMap<>());
				Map<String, Integer> strCounts = counts.get(key);
				
				for (String str : entry.getValue()) {
					strCounts.putIfAbsent(str, 0);
					Integer countStr = strCounts.get(str);
					strCounts.put(str, countStr + 1);
				}
			}
		}

		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			Character key = entry.getKey();
			Map<String, Integer> strCounts = entry.getValue();
			
			int maxCount = 0;
			for (Integer count : strCounts.values()) {
				if (count > maxCount) {
					maxCount = count;
				}
			}
			result.put(key, maxCount);
		}
		
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> copy = new ArrayList<>(lst);
		Collections.sort(copy, new weirdComparator(p));
		return copy;
	}

	public static class weirdComparator implements Comparator<Integer> {
		private int p;

		public weirdComparator(int p) {
			this.p = p;
		}

		// Number a comes before number b if Math.cos(a % p) is smaller than Math.cos(b % p)
		// Numbers with the same remainder keep the order that they had in the given list
		@Override
		public int compare(Integer a, Integer b) {
			return Double.compare(Math.cos(a % p), Math.cos(b % p));
		}
	}
}
