
public class Ex04_문자형 {
	public static void main(String[] args) {
		System.out.println('a');
		System.out.println("a");
		
		int f1 = 10;
		double f2 = 2.34;
		
		char f3;
		f3 = 'A'; // 'char'로 선언된 변수는 작은따옴표(한글자)만 가능
		System.out.println("f3 = " + f3);
		System.out.println("f3 = " + f3);
		System.out.println((f3 + 1)); // 묵시형 형변환(promotion) : A(char:2 =>4) + 1(int:4) 문자가 바이트가 큰쪽으로 변경
		System.out.println((char)66);
		System.out.println((char)(f3 + 1));
		/*
		 * 아스키코드
		 * A : 65
		 * B : 66
		 * C : 67
		 * a : 97
		 * b = 98
		 * c = 99
		 */
	}

}
