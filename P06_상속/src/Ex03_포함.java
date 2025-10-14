class Person{
	String name;
	int age;
	
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	public void display() {
		System.out.println("name :" + name);
		System.out.println("age :" + age);
	}
} // Person 끝 

class Student{
	int kor, eng, math;
	
	// 주소가 들어감
	// 포함(Composition): Student가 Person 객체를 멤버로 가짐
	Person p; //(포함!!) : Student에 Person의 변수를 멤버변수로 넣음 p는 임의지정
	
	public Student(String name, int age, int kor, int eng, int math) { // 5개의 인자를 생성자 생성
		p = new Person(name, age); 
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}
	
	public void display() { //오버로딩x, 오버라이딩x
		System.out.println("name :" + p.name);
		System.out.println("age :" + p.age);
		System.out.println("kor :" + kor);
		System.out.println("eng :" + eng);
		System.out.println("math :" + math);
	}
}

public class Ex03_포함 {

	public static void main(String[] args) {
		Student s = new Student("kim", 20, 70, 80, 90);
		s.display();		

	}

}
