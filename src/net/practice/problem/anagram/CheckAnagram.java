package net.practice.problem.anagram;

import java.util.Arrays;

public class CheckAnagram {
	public static void main(String[] args) {
		// Sorting Method

		String str1 = "listen";
		String str2 = "silent";

		// Convert to lowercase
		str1 = str1.toLowerCase();
		str2 = str2.toLowerCase();

		// Length check
		if (str1.length() != str2.length()) {
			System.out.println("Not Anagram");
			return;
		}

		char[] arr1 = str1.toCharArray();
		char[] arr2 = str2.toCharArray();

		Arrays.sort(arr1);
		Arrays.sort(arr2);

		if (Arrays.equals(arr1, arr2)) {
			System.out.println("Anagram");
		} else {
			System.out.println("Not Anagram");
		}
		
		//Using Frequency Count
		
		String strOne = "listen";
		String strTwo = "silent";

		strOne = strOne.toLowerCase();
		strTwo = strTwo.toLowerCase();

		if (strOne.length() != strTwo.length()) {
			System.out.println("Not Anagram");
			return;
		}

		int[] count = new int[26];

		for (int i = 0; i < strOne.length(); i++) {

			count[strOne.charAt(i) - 'a']++;

			count[strTwo.charAt(i) - 'a']--;
		}

		boolean isAnagram = true;

		for (int num : count) {

			if (num != 0) {
				isAnagram = false;
				break;
			}
		}

		if (isAnagram) {
			System.out.println("Anagram");
		} else {
			System.out.println("Not Anagram");
		}
	}
}
