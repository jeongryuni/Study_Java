class Person2{
	private String name;
	private int age;
	
	
	public Person2(){

	}
	

    public Person2(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void display() {
        System.out.println("name: " + name);
        System.out.println("age: " + age);
    }
}


class Worker extends Person2{ // Person의 name, age상속
	//	private String name;
	//	private int age;
	private String company;
	private String part;	
	
	
	// Worker 기본생성자 생성
	public Worker() { // 기본생성자 필수
		super();
	}
	public Worker(String name, int age, String company, String part) {
        super(name, age);          //
        this.company = company;
        this.part = part;       
	}
	@Override
	public void display() {
		super.display();
		System.out.println("company :" + company);
		System.out.println("part :" + part);
	}
}

// Teacher는 기본생성자가 있다.
class Teacher extends Worker { // 다중상속 : Worker 상속, person(name, age) + Worker(company, part) 상속
	//	private String name;
	//	private int age;
	//	private String company;
	//	private String part;
	private String subject;
	
	public Teacher(String name, int age, String company, String part, String subject) {
		super(name, age, company, part);
		this.subject = subject;
	}
	
	@Override
	public void display() { 
		super.display(); // worker의 display
		System.out.println("subject :" + subject);		
	}	
}

public class Ex04_상속 {

	public static void main(String[] args) {
		System.out.println("===== Person2 =====");
		 Person2 p = new Person2("제니", 30);
	     p.display();
	     
	     System.out.println("===== Worker (Person2를 상속받음) =====");
	     Worker w = new Worker("지수", 40, "메타빌드", "연구부");
	     w.display();
	     
	     System.out.println("===== Teacher (Worker를 상속받음)=====");
	     Teacher t = new Teacher("로제", 50, "메타고", "생활지도부", " 음악");
	     t.display();

	}

}
