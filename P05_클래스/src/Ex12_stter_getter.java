class Human{
	private String name;
	private int age;
	private double height;
	
	// setter : 값을 설정하는 곳
	public void setName(String name){
		this.name = name; // 변수이름이 똑같을 때 this를 붙인다. (멤버변수 name)에 넣어라. 
	}
	public void setHeight(double h) {
		if(0<h) {
			height = h;
		}
	}
	public void setAge(int a) {
		if(0<a) {
			age = a;
		}
	}
	
	
	// getter : 넣은 값을 가져오는 곳
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	public double getHeight(){
		return height;
	}
}

// ======== main ========
public class Ex12_stter_getter {

	public static void main(String[] args) {
		
		Human h = new Human(); // 객체 생성
		
		// 값 입력 : setter 
		h.setName("윤아");
		h.setAge(30);
		h.setHeight(172.9);
		
		
		// 값 출력 : getter
		String name = h.getName();
		int age = h.getAge();
		double height = h.getHeight();
		
		System.out.println("이름 :" + name);
		System.out.println("나이 :" + age);
		System.out.println("키 :" + height);
		
	}

}
