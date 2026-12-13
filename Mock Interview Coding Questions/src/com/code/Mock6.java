package com.code;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Mock6 {
	public static void main(String[] args) {
		ArrayList<Integer> keys = new ArrayList<Integer>(Arrays.asList(1, 2, 3));
		ArrayList<String> values = new ArrayList<String>(Arrays.asList("Ananta", "Raj", "Om"));

		Map<Integer, String> map = new HashMap<Integer, String>();

		for (int i = 0; i < keys.size(); i++) {

			Integer key = keys.get(i);
			String value = values.get(i);
			map.put(key, value);

		}
		
		
//   iterate using Entry

		System.out.println(map);

	}
}
