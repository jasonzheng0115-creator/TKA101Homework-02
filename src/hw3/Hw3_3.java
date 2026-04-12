package hw3;

import java.util.Scanner;

/*阿文很喜歡簽大樂透(1~49),但他是個善變的人,上次討厭數字是4,但這次他想要依心情決定討厭哪個數字,
 * 請您設計一隻程式,讓阿文可以輸入他不想要的數字(1~9),
 * 畫面會顯示他可以選擇的號碼與總數*/

public class Hw3_3 {
	public static void main(String[] args) {
		int n = 0;

		Scanner sc = new Scanner(System.in);

		do {
			System.out.println("請輸入要排除的數字(1-9):");
			if (sc.hasNextInt()) {
				n = sc.nextInt();
				if (n >= 1 && n <= 9) {
					System.out.println("要排除的數字是:" + n);
				} else {
					System.out.println("超過範圍，請重新輸入!");
				}
			}
		} while (n < 1 || n > 9);

		int count = 0;
		
		System.out.println("可以選擇的數字有:");
		for (int i = 1; i <= 49; i++) { // 1-9內不等於n的數字印出來，並且計數+1
			if (i <= 9 && i != n) {
				System.out.print(i + " ");
				count += 1;
			} else if ((i / 10) == n || (i % 10) == n) { // 跳過十位數是n以及個位數是n的數字
				continue;
			} else {
				System.out.print(i + " "); // 剩下的數字印出來，並且計數+1
				count += 1;
			}
		}
		System.out.println("\n總共有 " + count + " 個數字");
		System.out.println();

/******* 給出隨機六個數字 *****************************************************/

		int[] lottoNum = new int[6];
		int num;

		boolean flag = false; // boolean型態的變數flag用來決定是否要重取一個隨機數字

		for (int i = 0; i < 6; i++) {
			num = (int) ((Math.random() * 49) + 1);

			if (num < 10 && num != n) {
				if (i == 0) {
					lottoNum[i] = num;
				} else {
					for (int j = 1; j <= i; j++) {
						if (num != lottoNum[j - 1]) {
							flag = true;
						} else {
							flag = false; // flag設為false
							break; // 同時跳出這層迴圈
						}
					}
					if (flag == true) { // 內層迴圈執行完後，如果flag還是true，表示xxx[i]前面的資料都沒有重複的數值
						lottoNum[i] = num; // 放心把之前取到的數值存進[i]
					} else {
						i -= 1;
					}
				}
			} else if ((num / 10) == n || (num % 10) == n) {
				i -= 1;
				continue;
			} else {
				if (i == 0) {
					lottoNum[i] = num;
				} else {
					for (int j = 1; j <= i; j++) {
						if (num != lottoNum[j - 1]) {
							flag = true;
						} else {
							flag = false; // flag設為false
							break; // 同時跳出這層迴圈
						}
					}
					if (flag == true) { // 內層迴圈執行完後，如果flag還是true，表示num與lottoNum[i]前面的資料都沒有重複的數值
						lottoNum[i] = num; // 放心把之前取到的數值存進[i]
					} else {
						i -= 1;
					}
				}
//				lottoNum[i] = num;
			}
		}

		System.out.println("電腦隨機選號:");
		for (int i = 0; i <= 5; i++) {
			System.out.print(lottoNum[i] + " ");
		}

	}
}