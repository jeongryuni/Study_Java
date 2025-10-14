import java.util.InputMismatchException;
import java.util.Scanner;

public class Ex03_Exception {
	public static void main(String[] args) {
		
		
		
//		(int)(0*100) <= d <=(int)(1*100) : 0 ~ 99
//		(int)(0*100)+1 <= d <=(int)(1*100)+1 : 1 ~ 100		
		// 32~56 난수 발생 (56-32+1) 
//		int d2 = (int)(Math.random() *25)+32;
//		System.out.println(d2);		

		//1 ~ 100 정수난수 발생
		int answer = (int)(Math.random() * 100)+1; 
		Scanner sc = new Scanner(System.in);
		int count=0;
		int num = 0;
		do {
			count ++;
			System.out.print("숫자입력 : ");
			try {
			num = sc.nextInt(); // Error : InputMismatchException
			
			// Exception e = new InputMismatchException();
			}catch(Exception e) {
				System.out.println("문자 잘못입력");
				sc.next(); // 문자로 잘못입력한값을 스캐너에게 넘긴 후 날림 ==> 이후 continue
				continue; // while로 감 ==> do로 이동
			}
			
			if(num == 444) {
				break;
			}
			if(answer>num) {
				System.out.println("더 큰 수를 입력하세요");
			}
			else if(answer<num) {
				System.out.println("더 작은 수를 입력하세요");
			}else {
				System.out.println("정답입니다.");
				System.out.println("시도한 횟수는" + count +"번 입니다.");
				break;
			}
		}while(true);
		System.out.println("프로그램 종료합니다. 정답은:" + answer);
			
		
	}
}

