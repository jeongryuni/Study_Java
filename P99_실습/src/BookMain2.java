import java.util.ArrayList;
import java.util.Scanner;

public class BookMain2{
	Scanner sc = new Scanner(System.in);
	BookDao2 bdao = new BookDao2();

	public BookMain2() {
		init();
	}

	public void init() {
		while(true) {
			System.out.println("===========메뉴 선택하기===========");
			System.out.println("1. 전체 정보 조회");
			System.out.println("6. 프로그램 종료");
			System.out.println(">> 메뉴번호 선택");
			int menu = sc.nextInt();
			
			switch(menu) {
			case 1:
				ArrayList<BookBean2> lists = bdao.getAllbook();
				
				break;
			case 2:break;
			case 6:
				System.out.println("프로그램 종료");
				System.exit(0);
				break;
			}
		}
	}





	public static void main(String[] args) {

	}


}