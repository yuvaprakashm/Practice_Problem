package net.practice.problem.frequencycount;

import java.util.HashMap;
import java.util.Map;

public class FrquencyCount {
	public static void main(String[] args) {

		// Using HashMap

		String str = "programming";

		Map<Character, Integer> map = new HashMap<>();

		for (char ch : str.toCharArray()) {

			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {

			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}

		// Without HashMap

		String str1 = "programming";

		char[] arr = str1.toCharArray();

		boolean[] visited = new boolean[arr.length];

		for (int i = 0; i < arr.length; i++) {

			if (visited[i])
				continue;

			int count = 1;

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] == arr[j]) {

					count++;
					visited[j] = true;
				}
			}

			System.out.println(arr[i] + " -> " + count);
		}
		
		/*Frequency Count in Array*/
		int[] arr1 = { 1, 2, 2, 3, 1, 4, 2 };

		Map<Integer, Integer> hashMap = new HashMap<>();

		for (int num : arr1) {

			hashMap.put(num, hashMap.getOrDefault(num, 0) + 1);
		}

		System.out.println(hashMap);
	}
}
