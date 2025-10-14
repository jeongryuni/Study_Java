abstract class Shape{ // 추상클래스
	public Shape(){
		System.out.println("Shape생성자");
	}
	public abstract void draw(); // abstract(추상 메서드) : 미완성 메서드 정의
	public abstract void delete(); // abstract(추상 메서드)
}

// 두가지 미완성클래스를 상속받고 자식에 메서드를 완성해주면 완성된 클래스가 된다.
// 만약 상속받았을때 부모의 미완성메서드를 하나라도 완성하지 못하면 오류가 난다.

// public - proctected - default - private
// 완성된곳의 접근제어자의 범위가 더 넓어야한다.

class Circle extends Shape{
	public Circle() {
		System.out.println("Circle 생성자");
	}
	public void draw() {
		System.out.println("원을 그린다"); // Shape에선 미완성인 draw가 Circle에서 완성되어 오류나지 않음.
	}
	public void delete() {
		System.out.println("원을 지운다"); // Shape에선 미완성인 delete가 Circle에서 완성되어 오류나지 않음.
	}
}

class Triangle extends Shape{ 
	public Triangle() {
		System.out.println("Triangle 생성자");
	}
	@Override
	public void draw() {
		System.out.println("삼각형을 그린다");
	}
	public void delete() {
		System.out.println("삼각형을 지운다");
	}
}



public class Ex10_추상클래스 {

	public static void main(String[] args) {
//		Shape s = new Shape(); // 미완성이 있는 추상클래스는 객체를 생성할 수 없다.
		Circle c = new Circle();
		Triangle t = new Triangle();
		
//		c.draw();
//		t.delete();
	}
}
