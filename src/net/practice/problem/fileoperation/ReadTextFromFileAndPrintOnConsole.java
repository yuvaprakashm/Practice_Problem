package net.practice.problem.fileoperation;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadTextFromFileAndPrintOnConsole {
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc = new Scanner(new File("D:\\STS_CONFIG.txt"));
		while(sc.hasNextLine()) {
			String line = sc.nextLine();
			System.out.println(line);
		}
	}
}
