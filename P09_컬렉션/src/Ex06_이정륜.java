import java.util.ArrayList;
import java.util.Scanner;
import java.util.Set;

class Card{
	private String name;
	private String tel;

	public Card(String name, String tel) {
		super();
		this.name = name;
		this.tel = tel;
	}

	public String toString() {
		return 	name + "\t\t" + tel; 
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}
	

}//Card

public class Ex06_이정륜 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		ArrayList<Card> list = new ArrayList<Card>();
		
		String name;
		String tel ;
		int menu;

		do {
			System.out.print("1.명함추가 2.명함삭제 3.명함수정 4.명함보기 5.종료    :");
			boolean findname = false;
			menu = sc.nextInt();		
			switch (menu) {	
			
			case 1:
				// 1. 명함추가
				System.out.print("등록할 이름을 입력하세요 :");
				name = sc.next();
				System.out.print("등록할 전화번호를 입력하세요. :");
				tel = sc.next();
				Card m = new Card(name, tel);
				list.add(m); // 명함 추가
				break;


			case 2:
				// 2. 명함 삭제
				System.out.print("삭제할 이름을 입력하세요 :");
				name = sc.next();
				for(int i=0; i<list.size(); i++) {
					Card c = list.get(i);
					if(c.getName().equals(name)) {
						list.remove(i);
						System.out.println(name +" 삭제되었습니다.");
						findname = true;
					}
				}if(findname == false) {
					System.out.println("존재하지 않는 이름입니다.");
					
				}
				break;

			case 3:
				// 3.명함수정
				System.out.print("전화번호를 수정할 이름을 입력하세요 :");
				name = sc.next();
				for(int i=0; i<list.size(); i++) {
					Card c = list.get(i);
					if(c.getName().equals(name)) {
						System.out.print("새로운 전화번호를 입력하세요. :");
						tel = sc.next();
						list.get(i).setTel(tel);
						// set을 이용하여 변경
//						Card c6 = new Card(name, tel);
//						list.set(i, c6);
						System.out.println("수정되었습니다.");
						findname = true;
					}
				}if(findname == false) {
					System.out.println("이름을 잘못입력하셨습니다.");
				}
				break;

			case 4:
				// 4.명함보기
				System.out.println("이름" + "\t\t" + "전화번호");
				for(Card cv : list) {
					System.out.println(cv.getName() + "\t\t" + cv.getTel());
//					System.out.println(cv);
				}
				if(list.isEmpty()) {
					System.out.println("등록된 명함 없음");
				}
		
				break;
			case 5:
				// 5.종료
				System.out.println("프로그램을 종료합니다");
				return;
				
			default: System.out.println("잘못입력하셨습니다.");	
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