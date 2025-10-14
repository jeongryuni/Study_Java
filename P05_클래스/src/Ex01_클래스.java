class Person{
	String name; // 멤버변수
	int age;
	double height;
	static String nation; //공유해서 사용하고 싶을때 static
	final int x=20; // 강제로 값을 넣어야함
}
public class Ex01_클래스 {

	public static void main(String[] args) {
		Person man = new Person(); // 객체 생성1
		System.out.println("man: "+ man); // man : 참조변수
		System.out.println(man.x); // final변수는 변경불가
		
		
		man.name = "김애옹";
		man.age = 27;
		man.height = 169.5;
		Person.nation = "대한민국"; // 공용으로 사용
		
		System.out.println(man.name);
		System.out.println(man.age);
		System.out.println(man.height);
		
		Person woman = new Person(); //객체 생성2
		System.out.println("woman: "+woman);
		woman.name = "이정륜";
		woman.age = 27;
		woman.height = 156.3;
		System.out.println(woman.name);
		System.out.println(woman.age);
		System.out.println(woman.height);
		System.out.println(Person.nation); 
		// static으로 공유되어 클래스이름으로 공통변수 출력
	}
}
