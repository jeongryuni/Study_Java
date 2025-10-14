class Calculate{
	int x; // 인스턴스 변수
	int y; // 인스턴스 변수
	static int z; // static변수
	
	// 더하기 리턴하는 메서드 정의
	public int add() {  //인스턴스 메서드
		return x+y;
	}
	// 곱하기 리턴하는 메서드 정의
	public int multi() {  //인스턴스 메서드
		return x*y;
	}
	// 큰 값을 리턴하는 메서드 정의
	public int max() {  //인스턴스 메서드
		if(x>y) {
			return x;
		}else {
			return y;
		}
	}
	// 메서드에도 static을 붙일 수 있다.
	// static 메서드: 객체 생성 없이 호출 가능
	public static void star() { //static메서드
		System.out.println("*");
		System.out.println(z); //static변수 안에서는 static변수만 사용할 수 있다.  
	}
}

public class Ex04_메서드 {

	public static void main(String[] args) {
		Calculate c1 = new Calculate(); // 객체(인스턴스)생성
		c1.x=  2;
		c1.y = 3;
		System.out.println(c1.x);
		System.out.println(c1.y);
		
		// 다른 클래스의 메서드를 호출하고 리턴값 사용하기
		// → 객체를 생성한 후, 해당 객체의 메서드를 통해 호출
		
		// 더하기 메서드 호출
		int result = c1.add();
		System.out.println("add : " + result);
		
		// 곱하기 메서드 호출
		int result2 = c1.multi();
		System.out.println("multi : "+ result2 );
		
		// 큰 값을 리턴하는 메서드 호출
		int maxNum = c1.max();
		System.out.println("maxNum : " + maxNum);
		
		// 클래스 이름으로 메서드를 접근할 수 있다.
		c1.star();
		Calculate.star();

	}

}
