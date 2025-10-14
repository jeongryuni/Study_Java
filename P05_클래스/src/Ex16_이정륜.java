import java.util.Scanner;


class Person2{
	private String name;
	private int age;


	public Person2(String name, int age) {
		this.name = name;
		this.age = age;
	}
	public void display() {
		System.out.println("name :" + name);
		System.out.println("age :" + age);
	}

}


public class Ex16_이정륜 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in); 
		Person2[] p = new Person2[3];

		int i=0;
		for(i=0; i< p.length; i+=1) {
			System.out.print("이름 입력 : ");
			String name = sc.next();
			System.out.print("나이 입력 : ");
			int age = sc.nextInt();

			p[i] =  new Person2(name, age);
		}
		
		for(i=0; i<p.length; i+=1) {
			p[i].display();
		}
		
		for(Person2 x: p) {
			x.display();
		}
	}
}
