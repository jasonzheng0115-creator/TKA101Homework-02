package hw1;

// 請定義一個常數為3.1415(圓周率),並計算半徑為5的圓面積與圓周長

public class Hw1_4 {
	public static void main(String[] args) {
		final double PI = 3.1415;		//定義常數PI
		
		int r = 5;
		
		double area = PI * Math.pow(r, 2);		//計算次方:Math.pow()
		double len = 2 * PI * r;
		
		System.out.printf("圓面積 = %.2f,圓周長 = %.2f", area, len);		//print"f"
	}
}