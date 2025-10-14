class Car{
	String color = "white"; // 인스턴스 변수에 지정해놓으면 이후 입력한 모든 차의 색은 white로 입력
	int door = 4;
	void drive() {
		System.out.println("drive");
	} // drive	
	void stop() {
		System.out.println("stop!");
	} // stop
	
}// Car	
class FireEngine extends Car{
	int door = 6;
	int wheel = 10;
	public void drive() { // 사이렌
		System.out.println("FEdrive"); 
	}
	void water() {
		System.out.println("water 뿌우");
	}
		
	}
 // FireEngine

public class Ex08_다형성 {

	public static void main(String[] args) {
		Car c; // = new FireEngine(); // 업캐스팅 
		FireEngine fe = new FireEngine();
		FireEngine fe2; // 미정
		
		c = fe; // c = (Car)fe; : 업캐스팅 자식이 부모타입으로 변경		
		System.out.println("===== c. =====");
		System.out.println(c.door); // 4
//		System.out.println(c.wheel); // ==> 에러뜨는 이유 : Car 클래스에는 wheel이 없으므로 접근 불가.
		
		System.out.println("===== fe. =====");
		System.out.println(fe.door); // 6
		System.out.println(fe.wheel);
		System.out.println(fe.color); // white 부모에게 상속받음
		
		c.drive(); // c변수에 자식공간에 부모타입으로 관리
		// 업캐스팅 
		// 부모에 drive 가 있다면?
		// 자식의 drive 호출 (오버라이딩)
		
		// FireEngine fe2 = new Car() 
		// 타입이 맞지 않음
		// 타입을 맞춰주어야함		
		
		// 업캐스팅이 되어야만!! 다운 캐스팅을 할 수 있다.
//		System.out.println(c instanceof FireEngine); // True : 업캐스팅을 위에서 하였기 때문에 c를 FireEngine으로 다운캐스팅 가능
		if(c instanceof FireEngine) {
			System.out.println("다운 캐스팅 가능");
		}else {
			System.out.println("다운 캐스팅 불가능");
		}
		
		fe2 = (FireEngine)c; // 자식 = 부모, 다운캐스팅 : 부모를 자식타입으로 내리는 작업 
		fe2.water();
		fe2.drive();
	}

}
