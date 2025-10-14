interface Camera{ // 반드시 완성되어야 할때 interface
	// 인터페이스를 사용함으로서 개발시간 단축
	// 인터페이스는 하나의 기본틀이라고 할 수있다.
	// 상속받은 인터페이스를 기능부여
	// 상속받은 클래스에서 정확하게 완성시켜 사용
	// 반드시 완성하면서, 상속받을때 사용
	void takePhoto(); // public static 생략
	
}
interface Sports2{
	void exercise();
}

class Shape2{
	private int size;
	private String color;
	
	//setter
	public void setSize(int size) {
		this.size = size;
	}
	
	public void setColor(String color) {
		this.color = color;
	}
	//getter
	
	public int getSize() {
		return size;
	}
	
	public String getColor() {
		return color;
	}
}

class Phone extends Shape2 implements Camera, Sports2{
// shape2를 상속받아 크기 및 색 정보 상속받음
// Camera, Sports2 상속받아 기능 상속 ==> 미완성클래스 상속받아 완성함
// 상속순서 바뀌면 에러
	
	@Override
	public void exercise() {
		System.out.println("운동한다.");		
	}

	@Override
	public void takePhoto() {
		System.out.println("사진찍기");
	}
	
}


public class Ex13_인터페이스 {

	public static void main(String[] args) {
		Phone p = new Phone();
		p.setSize(10);
		p.setColor("blue");
		System.out.println(p.getSize()); //10
		System.out.println(p.getColor()); //blue

	}

}

// 추상클래스 : abstract
// 1. 완성클래스가 있을 수 있다. 
// 2. 다중상속이 불가능하다. 
// 3. 완성된곳의 접근제어자의 범위가 더 넓어야한다.
// 4. 클래스명 앞에 abstract를 붙임


// 인터페이스 : interface
// 1. 완성된 클래스가 있어선 안된다. 
// 2. 다중상속이 가능하다.   상속순서: 클래스 > 인터페이스
// 3. final이 자동으로 붙음, 
// 4. public static이 자동으로 붙음
// 5. 클래스 뒤에 implements 붙여 상속 
