interface RemoteControl2{
	void turnOn();
	void turnOff();
}
 

public class Ex16_익명클래스 {

	public static void main(String[] args) {
		RemoteControl2 r = new RemoteControl2() {
			public void turnOn() {
				System.out.println("Tv 킴");
			}
			public void turnOff() {
				System.out.println("Tv 끔");
			}
		};
		r.turnOn();
		r.turnOff();

	}

}

// 익명클래스
//일회성으로 객체를 만들 때 쓰는 클래스
//클래스 이름을 정의하지 않고 new 키워드 뒤에서 바로 정의 + 객체 생성까지 동시에 함
//인터페이스 구현이나 추상 클래스 상속을 빠르게 할 때 자주 사용