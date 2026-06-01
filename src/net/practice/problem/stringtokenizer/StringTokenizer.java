package net.practice.problem.stringtokenizer;

public class StringTokenizer {
	public static void main(String[] args) {
		String str = "Java,is a powerful language";

		String[] tokens = str.split("[ ,]+");

		for (String token : tokens) {
			System.out.println(token);
		}
		
		java.util.StringTokenizer st = new java.util.StringTokenizer(str, " ,");

		while (st.hasMoreTokens()) {

			System.out.println(st.nextToken());
		}
		
		String str1 = "He is a very very good boy, isn't he?";

		String[] tokens1 = str1.trim().split("[ !,?._'@]+");

		System.out.println(tokens1.length);

		for (String token : tokens1) {
			System.out.println(token);
		}
	}
}
