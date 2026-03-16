package hw1;

//請寫一隻程式,利用System.out.println()印出以下三個運算式結果:
//5 + 5
//5 + ‘5’
//5 + “5”
//並請用註解各別說明答案的產生原因

public class Hw1_6 {
	public static void main(String[] args) {
		System.out.println(5 + 5);		//數字5的加法運算
		System.out.println(5 + '5');	//字元5的ASCII為53，char < int，因此將字元轉為int型別，計算結果:5 + 53 = 58
		System.out.println(5 + "5");	//第一個5(int)轉換為字串型別後,串接後面的5(String)
	}
}
