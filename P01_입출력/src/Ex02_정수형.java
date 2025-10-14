
public class Ex02_정수형 {
	public static void main(String[] args) {
		System.out.println("20 + 10");
		System.out.println(20 + 10); // 덧셈
		System.out.println(20 - 10); // 뺄셈
		System.out.println(20 * 10); // 곱셈
		System.out.println(20 / 10); // 몫
		System.out.println(20 % 10); // 나머지
		
		System.out.println("20 + 10 = " + 20 + 10); // 연산자 우선순위
		System.out.println("20 + 10 = " + (20 + 10)); // "" + 문자열 연결
		
		int a; // a는 정수(int)를 담는 용도로 사용 => 선언
		int b; // b는 정수(int)를 담는 용도로 사용 => 선언
		a = 10; // 변수에 값을 넣다 => 초기화
		b = 20; 
		
		int c = 30; // 선언과 동시에 초기화

//		System.out.println(a + d); error : d cannot be resolved to a variable
		System.out.println(a + b + c);
		System.out.println("a + b + c");
		
		System.out.println("a + b + c = " + a + b);
		System.out.println("a + b + c = " + (a + b + c));
		
		long d;
		d = 10000000000000000L;
		

	}

}

/*
 * 📌 단축키 모음
 * 
 * ▶ println 자동 생성 : syso → Ctrl + Space + Enter
 * ▶ 복사              : Ctrl + C
 * ▶ 붙여넣기           : Ctrl + V
 * ▶ 아래에 복사+붙여넣기 : Ctrl + Alt + ↓
 * ▶ 잘라내기           : Ctrl + X
 * ▶ 잘라내기 + 이동    : Alt + ↑ / ↓ (줄 선택 후)
 * 
 * 정수형 자료형
 * int : -21억 ~ 21억
 * long : -900경 ~ 900경
 */