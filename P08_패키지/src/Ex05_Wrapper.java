
public class Ex05_Wrapper {

	public static void main(String[] args) {

		// 1.
		int a = 11;
		Integer int1 = new Integer(11);
		Integer int2 = 22; // 22 => new Integer(22) autoboxing 오토박싱
		System.out.println(int1 + int2);
		
		int int3 = new Integer(21);
		int int4 = new Integer(22);
		System.out.println(int3 + int4);
		
		double d = new Double(1.3);
		
		// int java.lang.Integer.parseInt(String s) throws NumberFormatException
		// ^ 리턴타입이 int
		
		// 문자열을 정수로 바꿔주는 메서드
//		int i = Integer.parseInt("100"); // 문자열
//		int j = Integer.parseInt("200");
		int i = Integer.valueOf("100"); // 
		int j = Integer.valueOf("200"); 
		System.out.println(i+j);
		
		// 문자열을 실수로 바꿔주는 클래스와 메서드
//		double x = Double.parseDouble("1.232323");
//		double y = Double.parseDouble("3.434343");
		double x = Double.valueOf("1.232323");
		double y = Double.valueOf("3.434343");
		System.out.println(x+y);


	}

}
