class Calculate2{
//	public int max(int a, int b) {
//		if (a>b)
//			return a;
//		else
//			return b;
//	}
}
public class Ex09_Math {

	public static void main(String[] args) {
		Calculate2 cal = new Calculate2();
		int num1 = 20, num2 = 7;
//		int max = cal.max(num1, num2);
//		int max = Calculate2.max(num1, num2);
		
		// 큰 값 출력
		int max = Math.max(num1, num2);
		System.out.println("큰 값 : "+ max);
		// 작은 값 출력
		int min = Math.min(num1, num2);
		System.out.println("작은 값 : "+ min);
		
		// 절댓값 출력
		int abs = Math.abs(-19);
		System.out.println("절댓값 : " + abs);

		
	}

}
