import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

class Company{
	private String part;
	private String position;
	private int grade;



	public Company(String part, String position, int grade) {
		super();
		this.part = part;
		this.position = position;
		this.grade = grade;
	}



	public String toString() {
		return part + "/" + position + "/" + grade;
	}


}//Company


public class Ex14_이정륜 {

	public static void main(String[] args) {


		Map<String, Company> c = new HashMap<String, Company>();
		String name, part, position, exit;
		int grade;
		Scanner sc = new Scanner(System.in);

		// 정보입력
		while(true) {	
			try {
				System.out.print("이름 : ");
				name = sc.next();

				System.out.print("부서 : ");
				part = sc.next();

				System.out.print("직급 : ");
				position = sc.next();

				System.out.print("평점 : ");
				grade = sc.nextInt();

				Company com = new Company(part, position, grade);
				c.put(name, com);
			}catch(Exception e) {
				System.out.println("잘못 입력했습니다. 다시 입력하세요");
			}


			System.out.println("계속? y/n");
			exit = sc.next();

			if(exit.equals("n")) {
				System.out.println(c);
				break;
			}else {
				 
			}
		}
		
		//정보찾기
		while(true) {
			boolean findname = false;
			System.out.println("찾는 이름 : ");
			name = sc.next();
			
			// 방법1)
//			Set<String>key = c.keySet();
//			for(String x : key) {
//				if(x.equals(name)) {
//					System.out.println(c.get(name));
//					findname = true;
//				}
//			}
					
			// 방법2)
			// 여기서 c.get(name) 자체가 Company 객체를 반환
			// Company 클래스에서 toString()을 오버라이딩 해놨으니까,
			// 그냥 System.out.println(c.get(name)) 만으로 part/position/grade 문자열이 출력
			if(c.containsKey(name)) {
				System.out.println(c.get(name));
				findname = true;
			}
			if(findname == false) {
				System.out.println("찾는 이름 없음");


			}
			
			// 방법3
			if(c.get(name) == null) {
				System.out.println("찾는이름 없음");
			}else {
				System.out.println(c.get(name));
			}
			
			System.out.println("계속? y/n");
			exit = sc.next();
			if(exit.equals("n")) {
				break;
			}
		}

		// 정보삭제
		while(true) {
			System.out.println("삭제 할 이름 : ");
			name = sc.next();

			if(c.containsKey(name)) {
				c.remove(name);
				System.out.println("삭제되었습니다.");
			}else {
				System.out.println("찾지 못했습니다.");
			}


			System.out.println("계속? y/n");
			exit = sc.next();
			if(exit.equals("n")) { 
				System.out.println("프로그램 종료");
				break;
			}
		}
	}
}

/*
이름 : kim
부서 : 연구부
직급 : 대리
평점 : 7
계속?y

이름 : park
부서 : 인사부
직급 : 과장
평점 : 6
계속?n
{kim=연구부/대리/7, park=인사부/과장/6}

찾는 이름:hong
찾는 이름 없음
계속?y

찾는 이름:park
인사부/과장/6
계속?n
삭제할  이름:jung
찾는 이름 없음

계속?y
삭제할  이름:park
{kim=연구부/대리/7}

계속?n
프로그램을 종료합니다.
 */