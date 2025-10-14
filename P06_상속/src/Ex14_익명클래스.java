class Test{
	int x=10;
	void display() {
		System.out.println("Test x:" + x);
	}
}

class Test2 extends Test{ 
	void display() {
		System.out.println("Test x:"+ x * x);
	}
}

// 새로운 클래스를 만들지않고 출력하는 기능을 똑같이 이용

public class Ex14_익명클래스 {

	public static void main(String[] args) {
		Test t1 = new Test();
		t1.display();


		Test2 t2 = new Test2();
		t2.display();

		// 클래스를 새로 만들지 않고 display메서드를 새로 완성할 수 있음.
		// 익명클래스
		new Test() { //객체 불러오기
			void display() { //수정할 메서드 작성
				System.out.println("Test x:" + x * x * x); 
			}
		}.display(); //메서드 호출
	}
}


