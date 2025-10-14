import java.util.Calendar;

public class Ex09_Calendar {

	public static void main(String[] args) {
		// 이유 1: Calendar는 추상 클래스
		// abstract 가 붙었기 때문에 new Calendar() 로 직접 객체 생성이 불가능
		// **“객체 생성”이 아니라 “메서드 호출”**
		Calendar cal = Calendar.getInstance(); 
		System.out.println("cal :" + cal.toString());
		System.out.print("오늘 날짜 : ");
	
		// public static final int YEAR=1
		int year = cal.get(Calendar.YEAR);
		System.out.print(year + "년");
		
		//public static final int MONTH=2
		int month = cal.get(Calendar.MONTH);
		System.out.print((month+1) + "월");
		
		System.out.println(cal.get(Calendar.DATE) + "일");
		int day = cal.get(Calendar.DAY_OF_WEEK);
		System.out.println(day);
		String []week = {" ","일","월","화","수","목","금","토"};
		System.out.println(week[day] + "요일");
		// 1:일, 2:월, 3:화, 4:수, 5:목, 6:금, 7:토
		
		int hour = cal.get(Calendar.HOUR);
		int minute = cal.get(Calendar.MINUTE);
		int second = cal.get(Calendar.SECOND);
		
		System.out.println(hour +"시"+minute+"분"+second+"초");
	}
}
