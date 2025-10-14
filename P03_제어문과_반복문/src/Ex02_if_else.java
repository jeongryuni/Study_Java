import java.util.Scanner;

public class Ex02_if_else {
	public static void main(String[] args) {
		
		// Ex01 : 범위 설정 예제
		int n;
		// n변수에 정수 입력받아 넣고 n변수 출력하기
		Scanner input = new Scanner(System.in);
		System.out.print("정수 :");
		n = input.nextInt();
		System.out.println("n :" + n);
		
		if ((0 < n) && (n <11)) {
			System.out.println("1~10 사이의 정수입니다.");
			
		}else if ((10 < n) && (n <21)) {
			System.out.println("11~20 사이의 정수입니다.");
			
		}else if ((20 < n) && (n <31)) {
			System.out.println("21~30 사이의 정수입니다.");
			
		}else  {
			System.out.println("그 밖의 정수입니다.");
		}

		
		// Ex02 : 범위 설정 예제
		if (n % 5 == 0) {
			System.out.println("5의 배수입니다.");
			
		}else if (n % 10 == 0) {
			System.out.println("10의 배수입니다.");
			
		}else {
			System.out.println("X");
		}
	}
}
