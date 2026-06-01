package net.practice.problem.firstnonrepeatingcharacter;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNon_RepeatingCharacter {
	public static void main(String[] args) {
		//Using HashMap
		
		// First non-repeating character
		String str = "aabbcdde";

		Map<Character, Integer> hashMap = new HashMap<>();

		// Count frequency
		for (char ch : str.toCharArray()) {
			hashMap.put(ch, hashMap.getOrDefault(ch, 0) + 1);
		}

		// Find first non-repeating character
		for (char ch : str.toCharArray()) {

			if (hashMap.get(ch) == 1) {
				System.out.println("First non-repeating character: " + ch);
				return;
			}
		}

		System.out.println("No non-repeating character");
		
		//Using LinkedHashMap
		
		Map<Character, Integer> linkedHashmap = new LinkedHashMap<>();

		for (char ch : str.toCharArray()) {
			linkedHashmap.put(ch, linkedHashmap.getOrDefault(ch, 0) + 1);
		}

		for (Map.Entry<Character, Integer> entry : linkedHashmap.entrySet()) {

			if (entry.getValue() == 1) {
				System.out.println(entry.getKey());
				break;
			}
		}
	}
}
