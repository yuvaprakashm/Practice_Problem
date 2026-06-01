package net.practice.problem.largestandsecondlargest;

import java.util.Arrays;
import java.util.TreeSet;

public class LargestAndSecondLargest {
	public static void main(String[] args) {
		int[] arr = { 10, 5, 20, 8, 25 };

		int largest = arr[0];

		for (int i = 1; i < arr.length; i++) {

			if (arr[i] > largest) {
				largest = arr[i];
			}
		}

		System.out.println("Largest Element: " + largest);
//	}

//		int largest = Integer.MIN_VALUE;
//		int secondLargest = Integer.MIN_VALUE;
//
//		for (int num : arr) {
//
//			if (num > largest) {
//
//				secondLargest = largest;
//				largest = num;
//
//			} else if (num > secondLargest && num != largest) {
//
//				secondLargest = num;
//			}
//		}
//
//		System.out.println("Largest Element: " + largest);
//		System.out.println("Second Largest Element: " + secondLargest);
//	}

		// Using Sorting
//		Arrays.sort(arr);
//
//		int largest = arr[arr.length - 1];
//		int secondLargest = arr[arr.length - 2];
//
//		System.out.println("Largest Element: " + largest);
//		System.out.println("Second Largest Element: " + secondLargest);
//	}

		// Using TreeSet
//		TreeSet<Integer> set = new TreeSet<>();
//
//		for (int num : arr) {
//			set.add(num);
//		}
//
//		System.out.println("Largest Element: " + set.last());
//		System.out.println("Second Largest Element: " + set.lower(set.last()));
	}
}
