package net.practice.problem.palindrome;

public class CheckPalindromeNumber {
	public static void main(String[] args) {
		// Reverse the Number
		int num1 = 121;
		int original1 = num1;
		int reverse1 = 0;

		while (num1 > 0) {

			int digit = num1 % 10;

			reverse1 = reverse1 * 10 + digit;

			num1 = num1 / 10;
		}

		if (original1 == reverse1) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}

		// Improved Code

		int num = -121;

		if (num < 0) {
			System.out.println("Not Palindrome");
			return;
		}

		int original = num;
		int reverse = 0;

		while (num > 0) {

			int digit = num % 10;
			reverse = reverse * 10 + digit;
			num = num / 10;
		}

		if (original == reverse) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}
	}
}
