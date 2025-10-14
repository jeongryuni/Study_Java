class Animal{ // Animal 메서드생성
	public void move(){
		System.out.println("동물이 움직인다.");
	}
}

class Person3 extends Animal{
	public void move() {
		System.out.println("사람이 걷는다.");
	}
}

class Bird extends Animal{
	public void move() {
		System.out.println("새가 날아간다.");
	}
}

public class Ex07_다형성 {

	public static void main(String[] args) {
		Animal a = new Animal(); // 객체 생성
		a.move(); // 메서드 호출
		Person3 p = new Person3();
		p.move();
		Bird b = new Bird();
		b.move(); // Bird에는 move2밖에 없지만 부모가 물려준 move를 이용;
		
		System.out.println("====== 다형성 ======");
		
		// 자동형변환 : (double)3 : int => double 자동변경
		// 담는 공간이 더블이면 자동으로 바뀐다. 
		double i = 3; 
		System.out.println(i);
		
		// Person3의 부모 Animal의 타입으로 불러도 된다.
		// 부모상속관계에만 있을떄 가능
		// 자동형변환 : (Animal)new Person3()
		// 
		// ==> 자식을 부모 타입으로 변경, 자식을 부모타입의 변수로 관리 : 업캐스팅(자동작업)
		Animal p2 = new Person3();  //자식을 부모가관리 (다형성) ..p2가 자식개체를 관리 
		p2.move();
		
		Animal b2 = new Bird(); // (Animal)new Bird() : 업캐스팅
		b.move();
		// animal이 자식개체도 관리 ==> 다형성 
		// 애니멀이 아닌 다른타입도 관리 ==> 다형성
		
		// 다형성 : 하나의 참조변수로 여러 타입의 객체를 참조할 수 있는 것
		// 부모타입의 변수가 자식을 관리,
		// p2 => person3의 move 출력 => animal이 move를 가지고 있는지 확인 => 확인 후 => person3 move 출력!
		// b2 => bird의 move 출력 => 버드를 애니멀타입으로 관리한다 => 부모가 move를 가지고있는지 확인 => 확인 후 bird move출력! 
		// ==> 만약? 부모가 move를 가지고있지 않으면? => 확인 불가 => 자식 것도 출력 불가능
		

	}

}
