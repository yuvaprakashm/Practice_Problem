package net.practice.problem.stringoperations;

public class ReverseEachWordInString {
	public static void main(String[] args) {
		String str = "Java is easy";
		//Using split() + StringBuilder
		String[] words1 = str.split(" ");

		StringBuilder result1 = new StringBuilder();

		for (String word : words1) {

			String reversedWord = new StringBuilder(word).reverse().toString();

			result1.append(reversedWord).append(" ");
		}

		System.out.println("Reversed Each Word in a String : " + result1.toString().trim());
		
		//Without Using reverse() Method
		String[] words2 = str.split(" ");

		StringBuilder result2 = new StringBuilder();

		for (String word : words2) {

			StringBuilder reversed = new StringBuilder();

			for (int i = word.length() - 1; i >= 0; i--) {
				reversed.append(word.charAt(i));
			}

			result2.append(reversed).append(" ");
		}

		System.out.println("Reversed Each Word in a String : " + result2.toString().trim());
	}
}
