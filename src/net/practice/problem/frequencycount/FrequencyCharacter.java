package net.practice.problem.frequencycount;

import java.util.HashMap;
import java.util.Map;

public class FrequencyCharacter {
	public static void main(String[] args) {
		// Using HashMap
		String str = "programming";

		Map<Character, Integer> map = new HashMap<>();

		// Count frequency
		for (char ch : str.toCharArray()) {

			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		char maxChar = ' ';
		int maxCount = 0;

		// Find max frequency
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {

			if (entry.getValue() > maxCount) {

				maxCount = entry.getValue();
				maxChar = entry.getKey();
			}
		}

		System.out.println(maxChar + " -> " + maxCount);

		// Print All Maximum Frequency Characters

		String str1 = "programming";

		Map<Character, Integer> hashMap = new HashMap<>();

		for (char ch : str1.toCharArray()) {

			hashMap.put(ch, hashMap.getOrDefault(ch, 0) + 1);
		}

		int maxCount1 = 0;

		// Find max frequency
		for (int count : hashMap.values()) {

			if (count > maxCount1) {
				maxCount1 = count;
			}
		}

		// Print all max frequency chars
		for (Map.Entry<Character, Integer> entry : hashMap.entrySet()) {

			if (entry.getValue() == maxCount1) {

				System.out.println(entry.getKey() + " -> " + entry.getValue());
			}
		}
	}
}
