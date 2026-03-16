package hw3;

public class Hw3_3 {
	public static void main(String[] args) {
		
		int[] lottoNum = new int[6];
		int num;
		lottoNum[0] = (int)(Math.random() * 49 + 1);	//第一筆資料不用比對
		

// ----------- v3 -----------------------
		
		boolean flag = false;							//boolean型態的變數flag用來決定是否要重取一個隨機數字
//		do {
			for (int i = 1; i < 6; i++) {
				num = (int)(Math.random() * 49 + 1);
				for (int j = 1;j <= i ; j++) {			//假設要存數值到xxx[3]，只要從xxx[2]往前比較有沒有重複就好
					if (num != lottoNum[j-1]) {				//如果取到的數字與j[-1]不同，flag設為true
						flag = true;
					}else {								//如果取到相同的數值，					
						flag = false;					//flag設為false，
						i -= 1;							//並且把i-1(表示這輪的外層迴圈要重來一次)
						break;							//同時跳出這層迴圈
					}
				}
				if (flag == true) {						//內層迴圈執行完後，如果flag還是true，表示xxx[i]前面的資料都沒有重複的數值
					lottoNum[i] = num;						//放心把之前取到的數值存進[i]
				}
				else {
//					break;
				}			
			}
//		}while (flag == false);							//do-while 要確認一下是否有必要使用!!!!!!!沒有的話要改一下前面的程式碼縮排
		
		for (int i = 0; i <= 5; i++) {
			System.out.println(lottoNum[i]);
		}
		
		

	}
}
