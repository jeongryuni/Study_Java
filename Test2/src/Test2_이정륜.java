import java.util.ArrayList;
import java.util.Scanner;

class Product{
	private String code;
	private int price;



	public String getCode() {
		return code;
	}


	public void setCode(String code) {
		this.code = code;
	}


	public int getPrice() {
		return price;
	}


	public void setPrice(int price) {
		this.price = price;
	}


	public Product(String code, int price) {
		super();
		this.code = code;
		this.price = price;
	}


	@Override
	public String toString() {
		return code + "," + price;
	}




}// 부모

class Book extends Product{
	private String title;
	private String author;



	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getAuthor() {
		return author;
	}


	public void setAuthor(String author) {
		this.author = author;
	}


	public Book(String code, int price, String title, String author) {
		super(code, price);
		this.title = title;
		this.author = author;
	}


	@Override
	public String toString() {
		return   super.toString()+ "," +title + ","+author;
	}


}// 자식


public class Test2_이정륜 {

	public static void main(String[] args) {

		String code, title, author, retry;
		int price;
		boolean findname = false;

		Scanner sc = new Scanner(System.in);
		ArrayList<Book> list = new ArrayList<Book>();

		do {
			System.out.print("코드입력 :");
			code = sc.next();
			System.out.print("가격입력 :");
			price = sc.nextInt();
			System.out.print("제목입력 :");
			title = sc.next();
			System.out.print("저자입력 :");
			author = sc.next();

			Book b = new Book(code, price, title, author);
			list.add(b);
			System.out.println("*******************************");
			System.out.print("계속?");
			retry = sc.next();

			if(retry.equals("n")) {
				break;
			}
		}while(true);

		// ArrayList사용한결과
		System.out.println("ArrayList 사용한 결과");
		for(int i=0; i<list.size(); i++) {
			Book b2 = list.get(i);
			System.out.println(b2);
		}
		
		System.out.println("*******************************");
		
		// 찾는 제목
		while(true) {
			findname = false;
			System.out.print("찾는 제목 :");
			title = sc.next();

			for(int i=0; i<list.size(); i++) {
				Book b3 = list.get(i);
				if(b3.getTitle().equals(title)) {
					System.out.println(b3.getCode() + "," + b3.getPrice() + "," + b3.getAuthor());
					findname =true;
					break;
				}
			}if(findname == false) {
				System.out.println("찾는 제목 없음");
			}

			System.out.print("계속?");
			retry = sc.next();
			if(retry.equals("n")) {
				System.out.println("프로그램을 종료합니다.");
				break;
			}
		}// while


	}

}

