package net.practice.problem.prime;

public class PrimeNumber {
	public static void main(String[] args) {
		// Basic Solution
		int num = 13;
		boolean isPrime = true;

		if (num <= 1) {
			isPrime = false;
		} else {

			for (int i = 2; i < num; i++) {

				if (num % i == 0) {
					isPrime = false;
					break;
				}
			}
		}

		if (isPrime) {
			System.out.println("Prime Number");
		} else {
			System.out.println("Not Prime Number");
		}

		// Optimized Solution

		int num1 = 13;
		boolean isPrime1 = true;

		if (num1 <= 1) {
			isPrime1 = false;
		} else {

			for (int i = 2; i <= Math.sqrt(num1); i++) {

				if (num1 % i == 0) {
					isPrime1 = false;
					break;
				}
			}
		}

		if (isPrime1) {
			System.out.println("Prime Number");
		} else {
			System.out.println("Not Prime Number");
		}

		// Even Better Optimization

		int num2 = 13;

		boolean isPrime2 = true;

		if (num2 <= 1) {
			isPrime2 = false;
		} else {

			for (int i = 2; i * i <= num2; i++) {

				if (num2 % i == 0) {
					isPrime2 = false;
					break;
				}
			}
		}

		System.out.println(isPrime2 ? "Prime Number" : "Not Prime Number");
		
		/*Print Prime Numbers from 1 to 100*/
		
		for (int num3 = 1; num3 <= 100; num3++) {

			boolean isPrime3 = true;

			if (num3 <= 1) {
				isPrime3 = false;
			} else {

				for (int i = 2; i * i <= num3; i++) {

					if (num3 % i == 0) {
						isPrime3 = false;
						break;
					}
				}
			}

			if (isPrime3) {
				System.out.print(num3 + " ");
			}
		}
		
		/*Count Number of Prime Numbers*/
		int limit = 100;
		int count = 0;

		for (int num4 = 2; num4 <= limit; num4++) {

			boolean isPrime4 = true;

			for (int i = 2; i * i <= num4; i++) {

				if (num4 % i == 0) {
					isPrime4 = false;
					break;
				}
			}

			if (isPrime4) {
				count++;
			}
		}

		System.out.println("Prime count: " + count);
	}
}
