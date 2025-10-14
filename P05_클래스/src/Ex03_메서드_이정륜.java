public class Ex03_메서드_이정륜 {

	public static void main(String[] args) {
		dan(5); 
		fruit("apple" ,3);

		double result = number(60, 4);
		System.out.println(result);
	}
	// 1. 메서드1 단을 넘기면 매개변수로 받아서 해당 단의 출력하기
	public static void dan(int a){
		for(int i=1; i<=9; i++) {
			int ndan = a * i;
			System.out.println(a +"*"+ i + "=" + ndan);
		}
	}

	// 2. 메서드2로 문자열과 숫자를 넘기면 숫자개수만큼 문자열 출력하기("apple", 3)
	public static void fruit(String word, int b) {
		for (int i=0; i<b; i++) {
			System.out.println(word);
						
		}
	}

	// 3. 메서드3로 두 숫자를 넘기면 두 숫자의 평균을 리턴해서 출력하기
	public static double number(int c, int d) {
		double avg = (double)c / d;
		return avg;
	} 
}

