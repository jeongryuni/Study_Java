import java.util.Scanner;

public class Ex04_switch_case {
	private static final int case1 = 0;

	/*
 	switch (정수형변수 or 수식 or 문자열 변수) {
		case 값 1:
		case 값 2:
		default (그 밖의 경우)
	}	  
 */
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("정수 입력 : ");
		int num = input.nextInt();
		
		switch(num + 1){
			case 1 : System.out.println("1 입니다.");
					 break;
			case 2 : System.out.println("2 입니다.");
					 break;
			case 3 : System.out.println("3 입니다.");
					 break;
			default : System.out.println("그 밖의 숫자");
		}
	}

}

