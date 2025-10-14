import java.util.Scanner;

class Person {
	private String id;
	private String pw;
	private String name;

	public Person(String id, String pw, String name) {
		super();
		this.id = id;
		this.pw = pw;
		this.name = name;
	}

	// getter
	public String getId() {
		return id;
	}

	public String getPw() {
		return pw;
	}

	public String getName() {
		return name;
	}
}// Person

public class Ex04_이정륜 {

	public static void main(String[] args) {
		Person p1 = new Person("qqqq", "1111", "김");
		Person p2 = new Person("wwww", "2222", "이");
		Person p3 = new Person("eeee", "3333", "박");

		Person[] arr = {p1, p2, p3};
		Scanner sc = new Scanner(System.in);
		String scid;


		do {
			System.out.print("id 입력 : ");
			scid = sc.next();

			// 아이디 길이 체크
			if ((scid.length() < 4) || (scid.length() >= 10)) {
				System.out.println("아이디가 너무 길거나 짧습니다.");
				continue; // while 처음으로 돌아감
			}

			// 아이디 입력 및 비교 
			int i;
			for (i = 0; i < arr.length; i++) {
				if(arr[i].getId().equals(scid)) {
					System.out.println("아이디 입력 성공");
					
					// 비밀번호 입력
					while(true) {
						System.out.print("비밀번호 입력 : ");  
						String scpw = sc.next();
						if(arr[i].getPw().equals(scpw)) {
							System.out.println("비밀번호성공");
							System.out.println(arr[i].getName() + "님! 어서오세요");
						
							System.out.println("계속 하십니까 y/n?");
							String result = sc.next();
							if(result.equals("n")) {
								System.out.println("종료");
								return; // 종료
							}else {
								break; //아이디로 나가기
							}
						
						// 비밀번호 잘못입력 
						}else {
							System.out.println("잘못된 비밀번호");
							continue;
						} // 두번째if
					}
				}// 첫번째if
				// 아이디 잘못입력 
			}	if(i == arr.length) {
				System.out.println("아이디 다시 입력하세요");	
			}
		} while (true);
	}
}