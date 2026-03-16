package hw1;

/*某人在銀行存入150萬,銀行利率為2%,如果每年利息都繼續存入銀行,請用程式計算10年後,
本金加利息共有多少錢 (用複利計算,公式請自行google)*/

public class Hw1_5 {
	public static void main(String[] args) {
		int pv = 150, n = 10;		//單位:萬
		double fv,r = 2;
		
		//複利公式：本利和FV = 本金PV * (1 + 利率R(%))^期數n
		fv = pv * Math.pow((1 + r/100), n);
		
		System.out.printf("%d年後的本利和為 %.2f萬", n, fv);
		
	}
}