package net.practice.problem.reversearray;

import java.util.Arrays;
import java.util.Collections;

public class ReverseArray {
	public static void main(String[] args) {
		
		//Two Pointer Approach
		int[] arr = { 1, 2, 3, 4, 5 };

		int left = 0;
		int right = arr.length - 1;

		while (left < right) {

			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;

			left++;
			right--;
		}

		System.out.println(Arrays.toString(arr));
		
		//Using Extra Array
		
		int[] reversed = new int[arr.length];

		int index = 0;

		for (int i = arr.length - 1; i >= 0; i--) {

			reversed[index] = arr[i];
			index++;
		}

		System.out.println(Arrays.toString(reversed));
		
		//Using Collections
		
		Integer[] arr1 = { 1, 2, 3, 4, 5 };

		Collections.reverse(Arrays.asList(arr1));

		System.out.println(Arrays.toString(arr1));
	}
}
