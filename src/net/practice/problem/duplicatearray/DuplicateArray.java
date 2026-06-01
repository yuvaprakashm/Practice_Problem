package net.practice.problem.duplicatearray;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class DuplicateArray {
	public static void main(String[] args) {
		int[] arr1 = { 1, 2, 3, 4, 2, 5, 1 };

		HashSet<Integer> set = new HashSet<>();

		System.out.print("Duplicate Elements: ");

		for (int num : arr1) {

			if (!set.add(num)) {
				System.out.print(num + " ");
			}
		}
		// Using Nested Loop
		int[] arr2 = { 1, 2, 3, 4, 2, 5, 1 };

		System.out.print("Duplicate Elements: ");

		for (int i = 0; i < arr2.length; i++) {

			for (int j = i + 1; j < arr2.length; j++) {

				if (arr2[i] == arr2[j]) {
					System.out.print(arr2[i] + " ");
					break;
				}
			}
		}

		// Using HashMap
		int[] arr3 = { 1, 2, 3, 4, 2, 5, 1 };

		HashMap<Integer, Integer> map = new HashMap<>();

		for (int num : arr3) {
			map.put(num, map.getOrDefault(num, 0) + 1);
		}

		System.out.print("Duplicate Elements: ");

		for (Integer key : map.keySet()) {

			if (map.get(key) > 1) {
				System.out.print(key + " ");
			}
		}
		
		//Using Sorting
		int[] arr4 = { 1, 2, 3, 4, 2, 5, 1 };

		Arrays.sort(arr4);

		System.out.print("Duplicate Elements: ");

		for (int i = 0; i < arr4.length - 1; i++) {

			if (arr4[i] == arr4[i + 1]) {
				System.out.print(arr4[i] + " ");
			}
		}
		
		
	}
}
