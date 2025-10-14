
public class Ex03_실수형 {
	public static void main(String[] args) {
		double f1; // 선언
		f1 = 1.234; // 초기화
		System.out.println("f1 = " + f1);
		
		double f2 = -0.987;
		float f3 = -0.0987F;
		
		System.out.println("f2 = " + f2);
		System.out.println("f3 = " + f3);
		
		float f4 = 29;
		System.out.println("f4 = " + f4); // 출력: 29.0 → 실수형 자료형이므로 소수점 형태로 출력
		
		// 강제 형변환 (Casting)
		int f5 = (int)3.7; // double → int, 소수점 버림
		System.out.println("f5 = " + f5); 
		
		int f6 = (int)f3; //  float → int, 소수점 버림
		System.out.println("f6 = " + f6); 
		
	}

}
