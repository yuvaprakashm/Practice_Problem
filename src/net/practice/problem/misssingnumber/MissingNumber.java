package net.practice.problem.misssingnumber;

public class MissingNumber {
	public static void main(String[] args) {
		int[] arr = { 3, 0, 1 };

		int n = arr.length;

		// Expected sum from 0 to n
		int expectedSum = n * (n + 1) / 2;

		// Actual sum
		int actualSum = 0;

		for (int num : arr) {
			actualSum += num;
		}

		// Missing number
		int missingNumber = expectedSum - actualSum;

		System.out.println("Missing Number: " + missingNumber);
	}
}
