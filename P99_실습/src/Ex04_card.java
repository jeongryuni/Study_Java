import java.util.ArrayList;
import java.util.Scanner;

class Card{
	private String name;
	private int tel;
	
	public Card(String name, int tel) {
		this.name = name;
		this.tel = tel;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getTel() {
		return tel;
	}

	public void setTel(int tel) {
		this.tel = tel;
	}

	@Override
	public String toString() {
		return "이름 =" + name + ", 전화 번호 =" + tel;
	}

	
}
public class Ex04_card {

	public static void main(String[] args) {
		
		ArrayList<Card> list = new ArrayList<Card>(); 
		Scanner sc = new Scanner(System.in);
		String name;
		int tel, menu =0;
		
		do {
			boolean findname = false;
			try {
				System.out.println("1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:");
				menu = sc.nextInt();
			}catch(Exception e) {
				System.out.println("1~5사이 숫자를 입력해주세요");
			}	
			
			// 1. 명함추가
			try {
				if(menu == 1) {
					System.out.println("이름 입력 :");
					name = sc.next();
					System.out.println("번호 입력 :");
					tel = sc.nextInt();
					Card c1 = new Card(name, tel);
					list.add(c1);
					System.out.println("이름 :" + c1.getName() + "\t" + "전화번호 :" + c1.getTel());
				}
			}catch(Exception e) {
				System.out.println("잘못 입력하셨습니다.");
			}
			
			// 2. 명함삭제
			if(menu == 2) {
				System.out.println("삭제할 이름 입력 :");
				name = sc.next();
				
				int i;
				for(i=0; i<list.size(); i++) {
					Card c2 = list.get(i);
					if(c2.getName().equals(name)) {
						list.remove(i);
						System.out.println(name + "이 삭제되었습니다.");
						findname = true;
					}
				}if(findname == false) {
					System.err.println("찾지 못함");
				}
			}
			
			// 3. 명함수정
			if(menu == 3) {
				System.out.println("수정할 이름 입력 :");
				name = sc.next();
				
				for(int i=0; i<list.size(); i++) {
					System.out.println("수정할 번호 입력 :");
					tel = sc.nextInt();
					Card c3 = list.get(i);
					if(c3.getName().equals(name)) {
						c3.setTel(tel);	
						System.out.println(name + "의 번호가 수정되었습니다.");
						findname = true;
						
					}
				}if(findname == false) {
					System.err.println("찾지 못함");
				}
			}
			
			// 4.명함조회
			if(menu == 4) {
				for(Card view : list) {
					System.out.println(view);
				}
			}

			
			
			
			// 5. 종료
			if(menu == 5) {
				System.out.println("프로그램을 종료합니다");
				break;
			}
			
		}while(true);

		
	}

}


/*
1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:1
이름을 입력하세요 : 아이유
전화번호를 입력하세요 : 1234

1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:1
이름을 입력하세요 : 박보검
전화번호를 입력하세요 : 3223

1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:4
이름		전화번호
아이유		1234
박보검		3223

1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:2
이름을 입력하세요 : 박보검
삭제되었습니다.

1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:4
이름		전화번호
아이유		1234

1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:2
이름을 입력하세요 : 웬디
이름을 잘못입력하셨습니다.

1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:4
이름		전화번호
아이유		1234

1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:3
이름을 입력하세요 : 아이유
수정하실 전화번호는 : 9876
수정되었습니다.

1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:4
이름		전화번호
아이유		9876

1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:3
이름을 입력하세요 : 슬기
이름을 잘못입력하셨습니다.

1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:6
잘못입력하셨습니다.

1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료:5
프로그램을 종료합니다.
 */