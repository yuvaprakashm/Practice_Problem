package net.practice.problem.movezeros;

import java.util.Arrays;

public class MoveZeros {
	public static void main(String[] args) {
		int[] arr = { 0, 1, 0, 3, 12 };
		// Two Pointer Approach
		int index1 = 0;

		// Move non-zero elements forward
		for (int i = 0; i < arr.length; i++) {

			if (arr[i] != 0) {
				arr[index1] = arr[i];
				index1++;
			}
		}

		// Fill remaining positions with zero
		while (index1 < arr.length) {
			arr[index1] = 0;
			index1++;
		}

		System.out.println(Arrays.toString(arr));

		// Swap Method
		int index = 0;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] != 0) {

				int temp = arr[index];
				arr[index] = arr[i];
				arr[i] = temp;

				index++;
			}
		}

		System.out.println(Arrays.toString(arr));
	}
}
