
public class Ex01_if_else {

	public static void main(String[] args) {
		
		
		// Ex01 : 제어문
		/*
		 * 제어문
		 * if (조건) {
		 *  	조건이 참이면 실행될 문장1;
		 *  	조건이 참이면 실행될 문장2;
		 *  }
		 *  무조건 실행되는 자리
		 */
		
		// 변수 선언 및 초기화
		int num1 = 100, num2 = 20;
		if (num1 > num2) { // 100 > 20 : True
			System.out.println("num1이 더 크다.");
		}
		if (num1 < num2) { // 100 < 20 : False
			System.out.println("num2이 더 크다.");
		}
		System.out.println("무조건 실행되는 자리");
		
		
		// Ex02 : else  위의 조건이 참이 아닐때 실행
		
		int num3 = 200, num4 = 200;
		if (num3 > num4) { // 100 > 20 : True
			System.out.println("num3이 더 크다.");
		}else if (num3 < num4) { // 100 < 20 : False
			System.out.println("num4이 더 크다.");
		}else {
			System.out.println("num3과 num4가 같다.");
		}
		System.out.println("무조건 실행되는 자리");
		
		
	}

}
