package hw3;

import java.util.Scanner;

public class Hw3_1 {
	public static void main(String[] args) {

		int data1 = 0, data2 = 0, data3 = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("請輸入3個整數：");

		if (sc.hasNextInt()) {
			data1 = sc.nextInt();
			data2 = sc.nextInt();
			data3 = sc.nextInt();

			System.out.println();
			System.out.println("邊長1:" + data1 + ", 邊長2:" + data2 + ", 邊長3:" + data3);
		}

		if (data1 == 0 || data2 == 0 || data3 == 0) {
			System.out.println("不是三角形");
		} else if (data1 == data2 && data2 == data3) {
			System.out.println("正三角形");
		} else if (data1 == data2 || data2 == data3 || data3 == data1) {
			System.out.println("等腰三角形");
		} else if (Math.pow(data1, 2) == (Math.pow(data2, 2) + Math.pow(data3, 2))
				|| Math.pow(data2, 2) == (Math.pow(data1, 2) + Math.pow(data3, 2))
				|| Math.pow(data3, 2) == (Math.pow(data1, 2) + Math.pow(data2, 2))) {
			System.out.println("直角三角形");
		} else if (data1 + data2 > data3 && data2 + data3 > data1 && data3 + data1 > data2) {
			System.out.println("其他三角形");
		} else {
			System.out.println("不是三角形");
		}
	}
}
