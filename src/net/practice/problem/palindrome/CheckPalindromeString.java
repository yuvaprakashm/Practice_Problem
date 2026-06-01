package net.practice.problem.palindrome;

public class CheckPalindromeString {
	public static void main(String[] args) {

		// Using Reverse Logic

		String str = "madam";
		String reversed1 = "";

		for (int i = str.length() - 1; i >= 0; i--) {
			reversed1 = reversed1 + str.charAt(i);
		}

		if (str.equals(reversed1)) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}

		// Using StringBuilder Reverse()
		String reversed2 = new StringBuilder(str).reverse().toString();

		if (str.equals(reversed2)) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}
		
		//Two Pointer Approach
		
		int left = 0;
		int right = str.length() - 1;

		boolean palindrome = true;

		while (left < right) {

			if (str.charAt(left) != str.charAt(right)) {
				palindrome = false;
				break;
			}

			left++;
			right--;
		}

		if (palindrome) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}
	}
}
