package hw3;

import java.util.Scanner;

public class Hw3_2 {
	public static void main(String[] args) {
		int bomb = (int)(Math.random() * 10);
//		System.out.println(bomb);
		
		Scanner sc = new Scanner(System.in);
		int num = 0;
		
		do {
			System.out.println("請輸入數字:");
			num = sc.nextInt();
			
			if (num == bomb) {
				System.out.println("答對了，答案就是" + bomb);
			}else if (num < bomb) {
				System.out.println("猜錯了，數字太小囉\n");
			}else if (num > bomb) {
				System.out.println("猜錯了，數字太大囉\n");
			}
		}while (num != bomb);
	}
}
