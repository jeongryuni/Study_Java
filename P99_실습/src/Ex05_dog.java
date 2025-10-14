import java.util.ArrayList;
import java.util.Scanner;

class Animal_ljr{
	private String species;
	private int age;
	
	public Animal_ljr(String species, int age) {
		super();
		this.species = species;
		this.age = age;
	}

	public String getSpecies() {
		return species;
	}

	public void setSpecies(String species) {
		this.species = species;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
	
}// 부모

class Dog_ljr extends Animal_ljr{
	private int weight;
	private int height;
	
	public Dog_ljr(String species, int age, int weight, int height) {
		super(species, age);
		this.weight = weight;
		this.height = height;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	@Override
	public String toString() {
		     return "종: " + getSpecies() +
		           ", 나이: " + getAge() +
		           ", 체중: " + weight +
		           ", 키: " + height;
	}
	
	public double getAvg() {
		return (getAge() + weight + height)/ (double)3;
	}
	
	
}// 자식

public class Ex05_dog {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ArrayList<Dog_ljr> list = new ArrayList<Dog_ljr>();
		boolean findname = false;
		String species, retry;
		int age, weight, height;
		
		do {
			
			System.out.print("종 입력 : ");
			species = sc.next();		
			System.out.print("나이 입력 : ");
			age = sc.nextInt();
			System.out.print("체중 입력 : ");
			weight = sc.nextInt();
			System.out.print("키 입력 : ");
			height = sc.nextInt();
			
			Dog_ljr al = new Dog_ljr(species, age, weight, height);
			list.add(al);
			System.out.println("계속?");
			retry = sc.next();
			if(retry.equals("n")) {
				break;
			}
		}while(true); // 입력
		
		
		// --- ArrayList 저장 결과 ---
		for(int i=0; i<list.size(); i++) {
			Dog_ljr dog1 = list.get(i);
			System.out.println(dog1 +"," + dog1.getAvg());			
		}
		
		do {
			findname = false;
			System.out.print("찾는 종 입력 : ");
			species = sc.next();	
			
			for(int i=0; i<list.size(); i++) {
				Dog_ljr al2 = list.get(i);
				if(al2.getSpecies().equals(species)) {
					System.out.println(al2.getSpecies()  +" "+ al2.getAge()  +" "+ al2.getWeight() +" " +al2.getHeight());
					findname = true;
				}
			}
			if(findname == false) {
				System.out.println("찾지 못함");
			}
			
			System.out.println("계속?");
			retry = sc.next();
			if(retry.equals("n")) {
				break;
			}
			
		}while(true);
		
		
		
		
		
	}// main

}
