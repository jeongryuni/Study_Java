import java.util.ArrayList;
import java.util.Scanner;

// 1.
public class BookMain {

	Scanner sc = new Scanner(System.in);
	BookDao bdao = new BookDao();

	public BookMain() { // 3. 북메인 생성자
		System.out.println("BookMain()");
		init();
	}
	

	public void init() {
		while(true) {
			System.out.println("===========메뉴 선택하기===========");
			System.out.println("1. 전체 정보 조회");
			System.out.println("2. 조건 조회");
			System.out.println("3. 정보 추가");
			System.out.println("4. 정보 수정");
			System.out.println("5. 정보 삭제");
			System.out.println("6. 프로그램 종료");
			System.out.println(">> 메뉴번호 선택");
			int menu = sc.nextInt();
			switch(menu) {
			case 1: 
				// 전체조회
				ArrayList<BookBean> lists = bdao.getAllBook();
				showBook(lists);
				break;
			case 2:
				// 조건조회
				getBookBySearch();
				break;
			case 3:	
				// 정보추가
				insertData();
				break;
			case 4:
				// 정보수정
				updateBook();
				break;
			case 5:
				// 정보삭제
				deleteBook();
				break;
			case 6: 
				System.out.println("프로그램 종료");
				System.exit(0);		
				break;
			default : System.out.println("1~6입력 가능");	
			return;
			}
		}
	}
	private void deleteBook() {
		int no;
		System.out.println("번호 입력 : ");
		no = sc.nextInt();
		
		
		int cnt = bdao.deleteBook(no);
		if(cnt>0) {
			System.out.println("삭제 상공");
		}else if(cnt == 0) {
			System.out.println("조건에 맞는 레코드없음");
		}else {
			System.out.println("실패");
		}
	}


	private void getBookBySearch() {
		System.out.println("제목:1 저자:2 출판사:3 번호입력>>");
		int search_num = sc.nextInt();
		String column = null;
		
		switch(search_num) {
		case 1 :
			System.out.println("조회할 제목 :");
			column = "title";
			break;
		case 2 :
			System.out.println("조회할 저자 :");
			column = "author";
			break;
		case 3 :
			System.out.println("조회할 출판사");
			column = "publisher";
			break;

		default : 
			return;
		
		}
		
		String search_word = sc.next();
		ArrayList<BookBean>lists = bdao.getBookBySearch(column, search_word);
		if(lists.size() == 0) {
			System.out.println("해당 단어는 존재하지 않음");
		}else {
			showBook(lists);
		}
	}

	// 4. 정보수정
	private void updateBook() {
		int no, price;
		String title, author, publisher, pub_day;
		System.out.println("번호 입력 : ");
		no = sc.nextInt();
	
		System.out.println("title 입력");
		title = sc.next();
		
		System.out.println("author 입력");
		author = sc.next();
		
		System.out.println("publisher 입력");
		publisher = sc.next();
		
		System.out.println("Price 입력");
		price = sc.nextInt();
		
		System.out.println("pub_day 입력");
		pub_day = sc.next();
		
		BookBean bb = new BookBean(no ,title, author, publisher, price, price, pub_day);
		int cnt = bdao.updateData(bb);
		if(cnt>0) {
			System.out.println("수정완료");
		}else if(cnt == 0) {
			System.out.println("조건에 맞는 레코드 없음");
		}else {
			System.out.println("수정 실패");
		}
		
	}


	// 1. 조회
	public void showBook(ArrayList<BookBean> list) {
		System.out.println("번호\t제목\t저자\t출판사\t가격\t출간일");
		
		for(int i=0; i<list.size(); i++) {
			BookBean bb = list.get(i);
			System.out.println(
					bb.getNo() +"\t"
					+bb.getTitle()+"\t"
					+bb.getAuthor()+ "\t"
					+bb.getPublisher()+"\t"
					+bb.getPrice()+"\t"
					+ bb.getPub_day()				
					);			
		}		
	}	
	// 3. insert
	
	private void insertData() {
		
		int price;
		String title, author, publisher, pub_day;

		System.out.println("title 입력");
		title = sc.next();
		
		System.out.println("author 입력");
		author = sc.next();
		
		System.out.println("publisher 입력");
		publisher = sc.next();
		
		System.out.println("Price 입력");
		price = sc.nextInt();
		
		System.out.println("pub_day 입력");
		pub_day = sc.next();
		
		bdao.insertData(title, author, publisher, price, pub_day);
	}//insertData

	


public static void main(String[] args) {
	// 2. 북메인 객체생성
	new BookMain();
}
}
