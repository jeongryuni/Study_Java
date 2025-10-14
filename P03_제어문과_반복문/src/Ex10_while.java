import java.util.Scanner;

public class Ex10_while {
	
	public static void main(String[] args) {
		// Ex01
		System.out.println("==========Ex01==========");
		int i;
		for(i=1; i<=5; i++) {
			System.out.println(i);
		}
		System.out.println("끝");
	
/*
 * while(조건){
 * 조건이 참이면 살행할 문장;
 */
		// Ex02
		System.out.println("==========Ex02==========");
		i=1;
		while(i<=5) {
			System.out.println(i);
			i++;
		}
		System.out.println("while문 밖 : " + i);
		
		// Ex03
		System.out.println("==========Ex03==========");
		int num;
		Scanner input = new Scanner(System.in);
		
		while(true) {
			System.out.print("숫자 입력");
			num = input.nextInt();
			
			if (num<0) {
				break;
			}
			System.out.println("while 밖");
		}	
	}
}