import java.util.ArrayList;
import java.util.Scanner;

class Person_ljr{
	private String name;
	private int age;

	public Person_ljr(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "Person_ljr [name=" + name + ", age=" + age + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}

class Student_ljr extends Person_ljr{
	private int java;
	private int jsp;

	public int getJava() {
		return java;
	}

	public void setJava(int java) {
		this.java = java;
	}

	public int getJsp() {
		return jsp;
	}

	public void setJsp(int jsp) {
		this.jsp = jsp;
	}

	public Student_ljr(String name, int age, int java, int jsp) {
		super(name, age);
		this.java = java;
		this.jsp = jsp;


	}
	public double getAvg() {
		return (java + jsp) / 2.0;
	}
}




public class Test_이정륜 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Student_ljr> list = new ArrayList<Student_ljr>();

		boolean findname = false;
		String name, next;
		int age, java, jsp;
		

		while(true) {

			System.out.println("이름 입력 :");
			name = sc.next();
			System.out.println("나이 입력 :");
			age = sc.nextInt();
			System.out.println("자바 입력 :");
			java = sc.nextInt();
			System.out.println("jsp 입력 :");
			jsp = sc.nextInt();

			Student_ljr p = new Student_ljr(name, age, java, jsp);
			list.add(p);
		

			System.out.println("계속?");
			next = sc.next();
			if(next.equals("n")) {
				break;
			}


		}

		// 출력
		for(int i=0;i < list.size(); i++) {
			Student_ljr st = list.get(i);
			System.out.println(st.getName() + " "+ st.getAge()+ " "+ st.getJava() + " "+ st.getJsp() +" "+ st.getAvg());
			
		}
	

		//찾는 이름
		while(true) {
			findname = false;
			System.out.println("찾는 이름 입력 :");
			name = sc.next();
			for(int i=0;i < list.size(); i++) {
				Student_ljr st3 = list.get(i);
				if(st3.getName().equals(name)) {
					System.out.println(st3.getName() + " "+ st3.getAge()+ " "+ st3.getJava() + " "+ st3.getJsp());
					findname = true;
					break;
				}
			}if(findname == false) {
				System.out.println("찾지못함");
		
			}
			System.out.println("계속?");
			next = sc.next();
			if(next.equals("n")) {
				break;
			}
		}
	}
}











// youn1223@daum.net
// 2:15제출

// 아래 스튜던트 객체
// 이름입력 : 스캐너
// 나이입력 : 10
// 자바입력 : 70
// jsp입력 : 90

// 계속 ?y
//아래 스튜던트 객체
//이름입력 : 스캐너
//나이입력 : 10
//자바입력 : 70
//jsp입력 : 90

// 계속n
// arrayList 사용결과
// kim 10,,70, 90, 평균 

// 찾는 이름 : choi
// 30, 66, 99

//찾는 이름 : jung
//찾는이름 없음