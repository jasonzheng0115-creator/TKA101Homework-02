package hw1;

// 請設計一隻Java程式,計算200顆蛋共是幾打幾顆? (一打為12顆)

public class Hw1_2 {
	public static void main(String[] args) {
		int total = 200;
		int dozen = total / 12;
		int egg = total % 12;
		
		System.out.println("200顆蛋總共有 " + dozen + "打 & " + egg + "顆");
		
	}
}