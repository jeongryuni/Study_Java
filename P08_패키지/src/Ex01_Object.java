class Student{
	private int hakbun;
	private String name;
	
	public Student(int hakbun, String name) {
		super();
		this.hakbun = hakbun;
		this.name = name;
	}
	
	// getter : 학번
	public int getHakbun() {
		return hakbun;
	}
	public String getName() {
		return name;
	}
	
	// 오버라이딩 : Object의 toString을 자식에서 변형함
	@Override 
	public String toString() {
		return hakbun + "," + name; //문자열이 하나라도 있으면 통채로 문자열로 변경
		
	}
	// 오버라이딩 : 재정의
	@Override
	public boolean equals(Object obj) { // obj에 s2 들어감 
//		 (Object obj)에 <= (Student this(s1), s2) <=이 형식이 내부적으로 들어감
//		 this = 100번지, obj = 200번지
//		 return this.hakbun == obj.hakbun;
//		 obj는 부모것이라 자식의것을 사용할수없어 오류
//		 부모타입의 변수로 Student 객체를 받음 => 오류
//		 자식의 Student로 다운캐스팅하여 리턴받기

		if(obj instanceof Student) {	// 다운캐스팅
			Student s = (Student)obj;   // 자식클래스 변수 = (자식클래스)부모
			   return this.hakbun == s.hakbun && this.name.equals(s.name);
		}
		else {
			return false;
		}
		
	}
	
}
public class Ex01_Object {

	public static void main(String[] args) {
		Student s1 = new Student(2020, "인간1"); // s1 = 100번지
		Student s2 = new Student(2023, "인간2"); // s2 = 200번지
		
		System.out.println(s1.getHakbun());
		System.out.println(s1.getName());
		
		// s1, s2의 주소리턴
		// toString 문자열의 주소리턴
		String a = s1.toString();
		System.out.println(a);
		System.out.println(s2.toString()); 
		System.out.println(s1); // 참조변수 == 참조변수.toString();
		System.out.println(s2);
		
		// Modifier and Type	|Method
		// boolean				|equals(Object obj)
		// 주소 비교 메서드
		// 참 거짓 리턴
		boolean x = (s1.equals(s2));  //obj가 Student객체를 받아줌
		System.out.println("x :" + x); // s1과 s2의 주소값이 다르므로 false, 들어간 (값)이 같다해도 주소가 다름
		

	}

}
