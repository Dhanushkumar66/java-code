package FileHandling;

import java.util.HashMap;
import java.util.Map;

public class Frequency {
	
	
	public static void main(String[] args) {
		int[] arr = {1, 2, 2, 3, 1, 4, 2, 3, 4, 4};
		HashMap<Integer,Integer> hm = new HashMap<Integer,Integer>();
		for(int i=0; i<arr.length; i++) {
			hm.put(arr[i], hm.getOrDefault(arr[i], 0)+1);
		}
		System.out.println(hm);
		
		for(Map.Entry<Integer, Integer> entry : hm.entrySet()) {
			System.out.println(entry.getKey() + "-->" + entry.getValue());
		}
	}



}
