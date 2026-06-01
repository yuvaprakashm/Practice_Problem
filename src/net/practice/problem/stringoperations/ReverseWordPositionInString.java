package net.practice.problem.stringoperations;

public class ReverseWordPositionInString {
	public static void main(String[] args) {

		String str = "Java is easy";
		// Using split()
		String[] words = str.split("\\s+");

		StringBuilder result1 = new StringBuilder();

		for (int i = words.length - 1; i >= 0; i--) {
			result1.append(words[i]).append(" ");
		}

		System.out.println("Reverse Word Position : " + result1.toString().trim());
		
		//Without Using split()
		StringBuilder result2 = new StringBuilder();
		String word = "";

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch != ' ') {
				word += ch;
			} else {
				result2.insert(0, word + " ");
				word = " ";
			}
		}
		result2.insert(0, word);
		System.out.println("Reverse Word Position : " + result2.toString().trim());
	}
}
