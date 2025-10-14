import java.util.Scanner;

public class Ex01_물건계산_프로그램 {
	/*
	 [문제] 물건 구매 계산 프로그램

	 Scanner를 사용하여 사용자가 구입할 물건의 이름, 가격, 수량을 입력받아
	 총 금액, 부가세(10%), 최종 결제 금액을 계산하여 출력하는 프로그램을 작성하시오.

	 [입력]
	 1) 물건 이름 (문자열)
	 2) 물건 가격 (정수, 원 단위)
	 3) 수량 (정수)

	 [처리]
	 - 총 금액 = 가격 × 수량
	 - 부가세 = 총 금액 × 0.1
	 - 최종 결제 금액 = 총 금액 + 부가세

	 [출력 예시]
	 상품명 : 키보드
	 단가 : 15000원, 수량 : 2개
	 총 금액 : 30000원
	 부가세 : 3000원
	 최종 결제 금액 : 33000원

	 [힌트]
	 - 문자열 입력 : nextLine() 사용
	 - 금액 계산 시 정수/실수 변환에 주의
	 - printf를 사용하여 원 단위 포맷 출력 가능
	*/
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		String name;
		
		// 변수 선언 
		int price, count;
		
		// 값 입력 
		System.out.print("상품명 :");
		name = input.nextLine();
		
		System.out.print("단가 :");
		price = input.nextInt();
		
		System.out.print("수량 :");
		count = input.nextInt();
		
		// 변수선언
		double surtax, result;
		int total;
		total = price * count;
		surtax = total * 0.1;
		result =total + surtax;
		
		// 출력 
		System.out.println("상품명 : "+ name);
		System.out.println("단가 :" + price);
		System.out.println("총 금액:" + total);
		System.out.println("부가세 :" + (int)surtax);
		System.out.println("최종 결제 금액 :" + (int)result);		
	}
}
