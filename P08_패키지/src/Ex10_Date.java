import java.util.Date;
import java.util.Scanner;

public class Ex10_Date {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Date now = new Date();
		System.out.println(now);
		
		Date now2 = new Date();
		System.out.println(now.toString());
		System.out.println(now.getYear()+1900+"년");
		
		System.out.println(now.getMonth()+1);
		int dateday = now.getDay(); //5  0:일요일
		
		String []week = {"일","월","화","수","목","금","토"};
		System.out.println(week[now.getDay()] + "요일");
		// 1:일, 2:월, 3:화, 4:수, 5:목, 6:금, 7:토
	}

}
