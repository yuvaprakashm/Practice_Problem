package net.practice.problem.binarysearch;

import java.util.Arrays;

public class BinarySearch {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int target = 30;

        int low = 0;
        int high = arr.length - 1;
        int index = -1;

        // Iterative Binary Search
        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                index = mid;
                break;
            }

            else if (arr[mid] < target) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        if (index != -1) {
            System.out.println("Iterative: Element found at index: " + index);
        } else {
            System.out.println("Iterative: Element not found");
        }

        // Recursive Binary Search
        int result = binarySearch(arr, 0, arr.length - 1, target);

        if (result != -1) {
            System.out.println("Recursive: Element found at index: " + result);
        } else {
            System.out.println("Recursive: Element not found");
        }

        // Built-in Method
        int[] arr1 = {10, 20, 30, 40, 50};
        int target1 = 30;

        int index1 = Arrays.binarySearch(arr1, target1);

        if (index1 >= 0) {
            System.out.println("Built-in: Element found at index: " + index1);
        } else {
            System.out.println("Built-in: Element not found");
        }
    }

    static int binarySearch(int[] arr, int low, int high, int target) {

        if (low > high) {
            return -1;
        }

        int mid = low + (high - low) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        else if (arr[mid] < target) {
            return binarySearch(arr, mid + 1, high, target);
        }

        else {
            return binarySearch(arr, low, mid - 1, target);
        }
    }
}