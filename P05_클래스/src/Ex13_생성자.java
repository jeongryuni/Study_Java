class Member{
	private String id;
	private String password;

	// 리턴타입을 쓰지않는다.
	// 리턴값도 쓰이지 않는다.
	// 아무것도 쓰이지 않는 생성자가 존재한다.
	//생성자에서는 초기화작업을 많이 한다.
	
	
	// 기본생성자가 필요한 경우 : 매개변수를 받는 생성자가 있을경우, 기본생성자를 직접 생성해야한다.
	// 오버로딩 : 하나의 메서드 이름으로 여러개의 메서드를 만들 수 있다.
	// 생성자 오버로딩 🔽
	public Member() { // 생성자(constructor)정의 : 클래스와 이름이 똑같은 메서드
		System.out.println("Member 생성자1");
		this.id = "park";
		this.password = "9876";
	}
	public Member(String id, String password){
		System.out.println("Member 생성자2");
		this.id = id;
		this.password = password;
	}
	public Member(String id) {
		System.out.println("Member 생성자3");
		this.id = id;
		this.password = "8888"; // 넘기지 않은값은 디폴트로 입력가능 
	}
	
	public void display() {
		System.out.println(id + "," + password);
	}
	
	
	
	// setter 메서드
	public void setId(String id){
		this.id = id;
	}
	public void setPw(String password) {
		this.password = password;
	}
	
	// getter 메서드
	public String getId() {
		return id;
}
	public String getPw() {
		return password;
	}
}
public class Ex13_생성자 {

	public static void main(String[] args) {

		// 객체 생성
		Member m = new Member();
		
		// set 값 입력
		m.setId("kim");
		m.setPw("1234");
		
		// get 값 출력
		m.display();
		System.out.println(m.getId());
		System.out.println(m.getPw());
		
		System.out.println("=====m2=====");
		Member m2 = new Member("hong", "3333");
		System.out.println(m2.getId());
		System.out.println(m2.getPw());
		m2.display();
		
		System.out.println("=====m3=====");
		Member m3 = new Member("jung");
		System.out.println(m3.getId());
		System.out.println(m3.getPw());
		m3.display();

		}
	}


