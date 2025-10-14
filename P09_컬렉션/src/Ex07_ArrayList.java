import java.util.ArrayList;
import java.util.Scanner;

class Music {
	private String title;
	private String singer;
	private int price;

	public Music(String title, String singer, int price) {
		this.title = title;
		this.singer = singer;
		this.price = price;
	}

	// toString은 반드시 클래스 내부에 있어야 함
	@Override
	public String toString() {
		return "노래 제목 : " + title + ", 가수 : " + singer + ", 가격 : " + price;
	}
}



public class Ex07_ArrayList {

	public static void main(String[] args) {
		// 여러데이터를 한번에 묶어서 객체를 만들기
		ArrayList<Music> list = new ArrayList<Music>();

		Scanner sc = new Scanner(System.in);
		String title, singer, retry;
		int price;
		do {
			System.out.println("제목 입력");
			title = sc.next();
			System.out.println("가수명 입력");
			singer = sc.next();
			System.out.println("가격 입력");
			price = sc.nextInt();

			list.add(new Music(title, singer, price));

			System.out.println("계속(y/n)");
			retry = sc.next();
			if(retry.equals("n")) {
				System.out.println("프로그램을 종료합니다.");
				break;
			}
		}while(true);
		
		int i;
		for(i=0;i<list.size();i++) {
			Music s = list.get(i);
			System.out.println(s);
		}
//		
		//입력한 데이터를 Music객체로 만들어서 ArrayList에 넣고 ArrayList 내용 출력하기
	}
}


