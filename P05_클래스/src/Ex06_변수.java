class Var{
	static int a; // static 변수
	int b; // 인스턴스 변수
	public void increment() {
		// 지역 변수: 메서드 호출 때마다 새로 생성(항상 0에서 시작)
		int c=0; // 반드시 초기화를 해주어야함!! c=0 <초기화
		a+=1;  // 모든 객체에 공통으로 반영
		b+=1;  // 이 객체(v1 등)에만 반영
		c+=1;  // 호출마다 1로 출력됨
		
		System.out.println("static 변수 a: " + a);
		System.out.println("인스턴스 변수 b: " + b);
		System.out.println("지역 변수 c: " + c); // 지역변수는 메서드가 시작할떄마다 c는 계속 0으로 초기화
		System.out.println();
	}
}	
	
	public class Ex06_변수 {

		public static void main(String[] args) {
			System.out.println("객체 1 생성");
			Var v1 = new Var();
			v1.increment();  // a=1, b=1, c=1

			System.out.println("객체 2 생성");
			Var v2 = new Var();
			v2.increment(); //a=2, b=2, c=1

			System.out.println("객체 2 생성");
			Var v3 = new Var();
			v3.increment(); // a=3, b=3, c=1

			System.out.println("객체 2 생성");
			Var v4 = new Var();
			v4.increment(); // a=4, b=4, c=1
		}
	}


