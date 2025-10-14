class Fruit{
	// setter 값을 설정하는 값
	// getter 넣은 값을 가져와서 출력
	private String name; // private을 사용하면 정보은닉이 된다. ==> setter로 값 입력 / getter로 값 출력
	private int price;
	
	// setter
	public void setName(String n) {
		name = n; // name = 포도
	}
	
	public void setPrice(int p) { // 메서드를 통해서 조건을 설정하여 값을 넣기
		if(p>0)
			price = p;
	}
	
	
	// getter
	public String getName() { // 이름을 출력하는 메서드
		return name;
	}
	public int getPrice(){ // 가격을 출력하는 메서드
		return price;
	}
}

public class Ex11_setter_getter {

	public static void main(String[] args) {
		Fruit f = new Fruit();
//		f.name = "포도";
//		f.price = 3000;
		
		f.setName("포도"); // n변수가 포도를 받아서 name에 저장
		f.setPrice(3000); // 3000을 넘기면 P가 3000을 받음 p변수에 받은 값을 price에 넣음
//		System.out.println("과일 이름 :" + f.name);
//		System.out.println("포도 가격 :" + f.price);
		
		String s1 = f.getName(); // 
		System.out.println(s1);
		
		int s2 = f.getPrice(); // 
		System.out.println(s2);
		
		

	}

}
