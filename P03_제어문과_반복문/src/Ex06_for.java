import java.util.Scanner;

public class Ex06_for { // 반복문 for
	/*
	for(초기식; 조건식; 증감식;){
			반복할 문장1;
			반복할 문장2;
	}
	*/

	public static void main(String[] args) {
		
		// Ex01 : for문 기본
		System.out.println("=================Ex01=================");
		int i;
		for(i=10; i>1; i--) { 
			System.out.println("JAVA" + i);
					
		}
		System.out.println("for문 밖 i: " + i);
		
		
		// Ex02 : 1 부터 10까지 더하기
		System.out.println("=================Ex02=================");
		int j;
		int sum = 0;
		for (j=1; j<=10; j++) {
			sum = sum + j;
			System.out.println("sum :" +sum );
		}
		
		// Ex03 : 반복값이 10이 되기전까지 더하기
		System.out.println("=================Ex03=================");
		int k;
		int sum2 = 0;
		for (k=1; k <= 10; k=k+2) {
			sum2 = sum2 + k;
			System.out.println("sum2 :" + sum2 +" k값: "+ k);
			
		// Ex04 : 1~100사이의 수 중에서 5의 배수만 풀력하기
		System.out.println("=================Ex04=================");
		int l;
		for (l=1; l<=100; l++) {
			if (l%5==0) {
				System.out.println("5의 배수 출력 : " + l);
			}
		}
		
		// Ex05 : 1~100사이의 수 중에서 5의 배수이면서 7의 배수 출력하기
		System.out.println("=================Ex05=================");
		int m;
		for (m=1; m<=100; m++) {
			if (m%5==0 && m%7==0) {
				System.out.println("5와 7의 공배수 출력 : " + m);
				
			}
		}
		
		// Ex06 : 1~100사이의 수 중에서 짝수의 합, 홀수의 합 출력하기
		System.out.println("=================Ex06=================");
		int n;
		int even = 0, odd=0;
		for (n=1; n<=100; n++) {
			if(n%2==0) {
				even = even + n ;				
			}else {
				odd = odd + n;			
			}
		}
		System.out.println("짝수의 합 :" + even);	
		System.out.println("홀수의 합 :" + odd);			
		}
		
		// Ex07 : 입력한 숫자의 단 만들기
		System.out.println("=================Ex07=================");
		Scanner input = new Scanner(System.in);
		System.out.print("단 입력 : ");
		int dan = input.nextInt();
		int o, sum5 = 0;
		for (o=1; o<10; o++) {
			sum5 = dan * o;
			System.out.println(dan + "*" + o + "=" + sum5);
		}						
	}
}

