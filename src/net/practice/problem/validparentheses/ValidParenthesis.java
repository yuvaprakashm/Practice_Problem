package net.practice.problem.validparentheses;

import java.util.ArrayDeque;
import java.util.Stack;

public class ValidParenthesis {
	public static void main(String[] args) {
		// Using Stack
		String str = "{[()]}";

		Stack<Character> stack = new Stack<>();

		boolean isValid = true;

		for (char ch : str.toCharArray()) {

			// Opening brackets
			if (ch == '(' || ch == '{' || ch == '[') {
				stack.push(ch);
			}

			// Closing brackets
			else {

				if (stack.isEmpty()) {
					isValid = false;
					break;
				}

				char top = stack.pop();

				if ((ch == ')' && top != '(') || (ch == '}' && top != '{') || (ch == ']' && top != '[')) {

					isValid = false;
					break;
				}
			}
		}

		// If stack still contains elements
		if (!stack.isEmpty()) {
			isValid = false;
		}

		System.out.println(isValid);

		// Using ArrayDeque
		String str1 = "{[()]}";

		ArrayDeque<Character> stack1 = new ArrayDeque<>();

		boolean isValid1 = true;

		for (char ch : str1.toCharArray()) {

			if (ch == '(' || ch == '{' || ch == '[') {
				stack1.push(ch);
			}

			else {

				if (stack1.isEmpty()) {
					isValid1 = false;
					break;
				}

				char top = stack1.pop();

				if ((ch == ')' && top != '(') || (ch == '}' && top != '{') || (ch == ']' && top != '[')) {

					isValid1 = false;
					break;
				}
			}
		}

		if (!stack1.isEmpty()) {
			isValid1 = false;
		}

		System.out.println(isValid1);
	}
}
