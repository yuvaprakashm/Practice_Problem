package net.practice.problem.removeduplicates;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {
	
	/* RemoveDuplicates from an Array */
	public static void main(String[] args) {
		// Using LinkedHashSet

		int[] arr = { 1, 2, 2, 3, 4, 4, 5 };

		Set<Integer> set = new LinkedHashSet<>();

		for (int num : arr) {
			set.add(num);
		}

		System.out.println(set);

		// Remove Duplicates from Sorted Array

		int index = 0;

		for (int i = 1; i < arr.length; i++) {

			if (arr[index] != arr[i]) {

				index++;
				arr[index] = arr[i];
			}
		}

		for (int i = 0; i <= index; i++) {
			System.out.print(arr[i] + " ");
		}
		
		/*Remove Duplicates in a String */
		
		
		//Using LinkedHashSet
		String str = "programming";

		Set<Character> setString = new LinkedHashSet<>();

		for (char ch : str.toCharArray()) {
			setString.add(ch);
		}

		StringBuilder result = new StringBuilder();

		for (char ch : setString) {
			result.append(ch);
		}

		System.out.println(result);
		
		//Without Using Set
		
		StringBuilder result1 = new StringBuilder();

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			if (result1.indexOf(String.valueOf(ch)) == -1) {
				result1.append(ch);
			}
		}

		System.out.println(result1);
		
	}
}
