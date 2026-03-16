package hw2;

// 阿文很熱衷大樂透 (1 ~ 49),但他不喜歡有4的數字,不論是個位數或是十位數。請設計一隻程式,
// 輸出結果為阿文可以選擇的數字有哪些?總共有幾個?

//4
//14
//24
//34
//40 41 42 43 44 45 46 47 48 49

public class Hw2_5 {
	public static void main(String[] args) {		
		int count = 0;
		
		for (int i = 1; i <= 49; i++) {						//1-10內不等於4的數字印出來，並且計數+1
			if (i <= 10 && i != 4) {
				System.out.print(i+ " ");
				count += 1;
			}else if ((i / 10) == 4 || (i % 10) == 4) {		//跳過十位數是4以及個位數是4的數字
				continue;
			}else {
				System.out.print(i + " ");					//剩下的數字印出來，並且計數+1
				count += 1;
			}
		}
		System.out.println("\n總共有 " + count + " 個數字");
	}
}