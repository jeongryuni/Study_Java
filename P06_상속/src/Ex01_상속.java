class Sports{ // 기본적으로 Object클래스는 ==> 모든 클래스에 상속된다 class Sports extends Object 
	String name;
	int inwon;

	public Sports(){} //기본생성자
	// 자식 클래스 생성자(Baseball(...))가 실행되면, 가장 먼저 부모 생성자(super(...))를 호출해야 합니다.
	// 만약 자식 클래스에서 super(name, inwon)처럼 특정 부모 생성자를 명시하지 않으면, 자동으로 super(); (기본생성자) 호출이 삽입됩니다.
	// 그런데 부모(Sports)에 기본생성자가 없으면 컴파일 에러가 발생합니다.
	// 따라서 기본 생성자를 생성

	public Sports(String name,int inwon) {
		this.name = name;
		this.inwon = inwon;
	}
	public void display1() { // 부모의 dsiplay
		// 자식의 멤버변수를 부모의 클래스에선 사용할 수없다.
		// 자식은 부모의 멤버변수를 사용 가능하지만 부모는 불가능xxx
		// baseball의 ta를 갖다 쓸 수없음.
		System.out.println("스포츠명:" + name);
		System.out.println("인원수:" + inwon); 
	}
}//Sports

// 야구 클래스 생성
class Baseball extends Sports{ // class 자식클래스 extends
	//	String name;  // 부모에게 물려받음
	//	int inwon;	 // 부모에게 물려받음
	double ta;

	public Baseball(String name,int inwon,double ta){
		//아무것도 없는 부모의 기본생성자를 호출해야 하기때문에 기본생성자가 없을 경우 위에서 생성해야함
		//super(); // 부모 생성자 호출하겠다 => 뜻 ,적지않아도 자동생성
	
		this.name = name;
		this.inwon = inwon;
		this.ta = ta;
	}

	// 오버라이딩(overridng) : 상속
	// 오버로딩 : 하나의 클레스에서 메서드 이름이 같은것
	// 오버라이딩 : 부모와 메서드 이름이 같지만, 부모와 다른 값을 출력하기위해
	// 부모의 타입과 같다. 부모 void -> 자식 void
	// 부모가 매개변수가 없다면 자식도 매개변수가 없다. (매개변수도 같아야함)
	@Override
	
	public void display1() {
		//		System.out.println("스포츠명:" + name); 
		//		System.out.println("인원수:" + inwon); 
		super.display1();  // 자식의 display를 호출하면, 부모의 dsiplay가 함께 출력된다.
		System.out.println("타율:" + ta);
	}

} // 야구 끝

// 축구 클래스 생성
class Football extends Sports{
	int goal;
	
	public Football(String name,int inwon,int goal) {
		this.name = name; // 부모와 같더라도 작성해야 하는 값
		this.inwon = inwon; // 부모와 같더라도 작성해야 하는 값
		this.goal = goal;
	}
	
	public void display3(){
		display1();
		System.out.println("골 수:" + goal);
	}
}// 축구 끝



public class Ex01_상속 {

	public static void main(String[] args) {
		// Sports 호출
		Sports s = new Sports("스포츠", 100);
		System.out.println("======부모의 display======");
		s.display1(); // 부모의 display
		
		
		// Baseball 호출
		Baseball b = new Baseball("야구", 9, 0.345);
		System.out.println("======부모의 display를 오버라이드======");
		b.display1();  // 부모가 물려준 display
//		System.out.println("======자식의 display======");
//		b.display2(); // 자식의 display를 호출했더니 부모의 display까지 호출됨 부모display + (자식display)
		
		// b2 baseball
		System.out.println("======다형성 : 부모(Sports)가 자식(Baseball) 관리======");
		Sports b2 = new Baseball("야구", 9, 0.345);
		b2.display1();
		System.out.println();
		
	
		
		// Football 호출
		Football f = new Football("축구", 11, 3);
		System.out.println("======부모의 display======");
		f.display1();
		System.out.println("======자식의 display======");
		f.display3();
		
		System.out.println("======다형성 : 부모(Sports)가 자식(Football) 관리======");
		Sports f2 = new Football("축구", 11, 3);
		f2.display1();
		
		
		System.out.println("======Sports타입들을 배열로 생성======");
		// 객체는 다르지만 모두 Sports타입이므로 객체로 생성가능
		// 두개는 다른객체지만 부모가 같은 객체이므로 배열로 생성가능
		Sports[] arr = {
				new Baseball("야구", 9, 0.345), 
				new Football("축구", 11, 3)
				};
		int i;
		for(i=0; i<arr.length; i++) {
			arr[i].display1();
		}
		

	}

}
