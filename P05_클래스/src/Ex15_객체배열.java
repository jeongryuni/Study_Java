class Book{
	private String title;
	private int price;

	public Book() {
		this.title = "java";
		this.price = 2000;
	}
	public Book(String title) {
		this.title = title;
		this.price = 3000;
	}

	public Book(String title, int price) {
		this.title = title;
		this.price = price;
	}

	public void display() {
		System.out.println(title + "," + price);
	}
}



public class Ex15_객체배열 {

	public static void main(String[] args) {
		// 객체 3개를 배열로 만들 수 있다.

		// 배열 생성 방법 1)
		Book b1 = new Book();
		Book b2 = new Book();
		Book b3 = new Book();

		// 배열 생성 방법 2)
		// new 클래스이름() : 객체생성하면 자동으로 생성자가 호출된다. 
		// 생성자는 클래스와 이름이 똑같은 메서드
		Book[] bk = {new Book(), new Book("Oracle"), new Book("Spring", 5000)};
		// 배열 생성 방법 3)
		Book[] bk2 = new Book[3];
		bk2[0] = new Book();
		bk2[1] = new Book();
		bk2[2] = new Book();

		System.out.println(bk.length); //3

		// for문으로 출력
		for(int i=0; i <bk.length; i+=1) {
			bk[i].display();}

		// 확장 for문
		for(Book b: bk) {
			b.display();
		}

	}

}
