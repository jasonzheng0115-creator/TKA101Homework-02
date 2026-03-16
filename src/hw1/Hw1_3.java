package hw1;

// 請由程式算出256559秒為多少天、多少小時、多少分與多少秒

public class Hw1_3 {
	public static void main(String[] args) {
		int total = 256559, day = 60 * 60 *24, hour = 60 * 60, min = 60;		//單位轉換成sec
		int dayCount, hourCount, minCount, secCount;		//計數
		
		dayCount = total / day;				//總秒數除以一天的秒數後得到的商(為int型態)
		hourCount = total % day / hour;		//總秒數除以(一天的秒數)後取餘數再將單位轉換成小時
		minCount = total % hour / min;		//總秒數除以(一小時的秒數)後取餘數再將單位轉換成分鐘
		secCount = total % min;				//總秒數除以(一分鐘的秒數)後取餘數
		
		System.out.println("256559秒 = " + dayCount + "天 " + hourCount + "小時 " + minCount + "分 " + secCount + "秒");
		
	}
}
