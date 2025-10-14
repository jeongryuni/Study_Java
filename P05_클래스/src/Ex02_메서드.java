
public class Ex02_메서드 {
	// 메서드란?
	// 특정한 작업을 수행하도록 독립적으로 작성된 프로그램
	// 
	public static void main(String[] args) { 
		// main이라는 이름의 메서드 정의
		System.out.println(1);
		System.out.println(2);
		star(); // 메서드이름() ==> 메서드 호출한다. 호출방법 : 메서드이름() 
		System.out.println(3);
		System.out.println(4);
		star();
		int result2 = sub(40, 10, 7); // sub 메서드 호출
		int result = add(10, 20); // add메서드 호출 => add메서드 정의된곳으로 넘어간다.
		// 10, 20 (전달인자) add뒤에 숫자들

		// 리턴받은 30을 result변수에 담기
		System.out.println("result : " + result);
		System.out.println("result2 : " + result2);

		System.out.println(5);
		star();
	} // main


	public static void star() { // void : 리턴타입 return값에 아무것도 없다면 void
		// 리턴타입이 void면 리턴값이 없다.
		// star라는 이름의 메서드 정의

		System.out.println("*****");
		System.out.println("=====");
		return;


	}

	public static int add(int a, int b) { // add메서드 정의 a=10, b=20
		//리턴되는 값의 타입 int
		// int a, int b 매개변수

		//		System.out.println("a:"+a);
		//		System.out.println("b:"+b); // 메서드가 적용된실행은 main에서 된다.
		int sum = a + b; // sum = 30
		//		System.out.println("sum :"+ sum);

		return sum; // sum변수안에 30을 가지고가기 //호출했던 자리에 들어감 main의 add()자리에
	}

	public static int sub(int c, int d, int e){
		int solve = c - d - e;
		return solve;

	}


}
