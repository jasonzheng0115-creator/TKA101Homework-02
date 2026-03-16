package hw2;

// 請設計一隻Java程式,輸出結果為以下:
// 1 4 9 16 25 36 49 64 81 100

public class Hw2_4 {
	public static void main(String[] args) {
		int sum =0;
		for (int i = 1; i< 20; i++) {
			if (i %2 == 1) {
				sum += i;
				System.out.print(sum + " ");
			}
		}		
	}
}
