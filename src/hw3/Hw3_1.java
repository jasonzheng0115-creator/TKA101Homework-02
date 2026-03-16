package hw3;

import java.util.Scanner;

public class Hw3_1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int data1 = sc.nextInt();
		int data2 = sc.nextInt();
		int data3 = sc.nextInt();
		
		System.out.println("input num:");
		if (sc.hasNextInt()) {
			data1 = sc.nextInt();
			data2 = sc.nextInt();
			data3 = sc.nextInt();
		}
		System.out.println(data1 + data2 + data3);
	}
}
