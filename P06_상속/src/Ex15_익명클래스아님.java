interface RemoteControl{
	void turnOn();
	void turnOff();
}
 
// 인터페이스를 상속받을 클래스 Tv
class Tv implements RemoteControl{

	@Override
	public void turnOn() {
		System.out.println("Tv 킴");	
	}

	@Override
	public void turnOff() {
		System.out.println("Tv 끔");		
	}
	
}



public class Ex15_익명클래스아님 {

	public static void main(String[] args) {
		Tv t = new Tv();
		t.turnOn();
		t.turnOff();

	}

}
