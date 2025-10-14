
public class Ex04_삼항연산자 {

	public static void main(String[] args) {
		// 조건 ? 조건이 참일 때 : 조건이 거짓일 때 ==> 조건(삼항)연산자
		int x = 11, y = 20;
		int result = x<y ? x : y; //참이면 물음표 뒤 x를 대입, 거짓이면 y변수에 있는것을 넣기
		System.out.println("result : " + result);
		
		String result2; // 문자열 변수를 담을 수 있는 String 자료형
		result2 = x % 2 == 1 ? "홀수" : "짝수";
		System.out.println(result2);

	}

}

/*
이항 연산자
3+4 - * / % && ||

단항 연산자
! ++x--y -9

삼항연산자
? :

*/
