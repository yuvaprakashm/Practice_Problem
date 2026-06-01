package net.practice.problem.stringoperations;

public class ReverseString {
	public static void main(String[] args) {
		//Using Loop
		String original = "Hello";
		String reverse = "";
		for (int i = original.length() - 1; i >= 0; i--) {
			reverse = reverse + original.charAt(i);
		}
		System.out.println("Reverse : " + reverse);
		
		//Using StringBuilder
		String rev = new StringBuilder(original).reverse().toString();
		System.out.println("Reverse : " + rev);
		
		//Using StringBuilder + Loop
		StringBuilder sb = new StringBuilder();

		for (int i = original.length() - 1; i >= 0; i--) {
			sb.append(original.charAt(i));
		}

		System.out.println("Reverse : " + sb.toString());

		//Using Character Array
		char[] arr = original.toCharArray();

		int left = 0;
		int right = arr.length - 1;

		while (left < right) {

			char temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;

			left++;
			right--;
		}

		System.out.println("Reverse : " + new String(arr));
	}
}
