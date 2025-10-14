class Parent{
	int x = 10; 
	void method() {
		System.out.println("P_x : " + x);
		
	}
}

class Child extends Parent{ //부모 상속
	int x = 20; // 인스턴스변수 ) 초기화를 안히면 기본값이 들어감 / 부모와 변수가 같아도 괜찮다. 
	
	void method() {
		// 지역변수
		// 지역변수가 우선순위가 가장 높다. 우선출력
		// 지역변수 특징) Child 안에서만 실행된다. , 초기화를 시켜줘야함
		int x = 30; 
		System.out.println("지역변수_x :" + x); // 만약 지역변수가 없으면 인스턴스 변수가 실행된다.
		System.out.println("c_x :" + this.x); // 멤버변수 this.x 
		System.out.println("c_x :" + super.x); // 부모변수 super.x 
	}
}


public class Ex02_super {

	public static void main(String[] args) {
		Parent p = new Parent();
		p.method(); // Parent의 x출력
		
		Child c = new Child();
		c.method(); // Child의 x출력 + 출력했을때 본인(자식)것이 우선이됨
		
	}

}
