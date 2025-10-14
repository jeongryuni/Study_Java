class Music{
	private String title;
	private String singer;
	private String genre;
	private int price;

	// m1
	public Music(){
		this.title = "감동이야";
		this.singer = "싸이";
		this.genre = "댄스곡";
		this.price = 1000;
	}
	// m2
	public Music(String title, String singer, String genre, int price){
		this.title = title;
		this.singer = singer;
		this.genre = genre;
		this.price = price;	
	}
	 
	// setter : 값 넣기
	public void setTitle(String title) {
		this.title = title;
	}
	public void setSinger(String singer) {
		this.singer = singer;		
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
	// getter : 넣은 값 불러오기
	public String getTitle() {
		return title;
	}
	public String getSinger() {
		return singer;
	}
	public String getGenre() {
		return genre;
	}
	public int getPrice() {
		return price;
	}
	
	public void display() {
		System.out.println("title :" + title);
		System.out.println("singer :" + singer);
		System.out.println("genre :" + genre);
		System.out.println("price :" + price);
	}
}

public class Ex14_이정륜 {

	public static void main(String[] args) {
		
		// 초기화
		Music m1 = new Music(); // m1 생성자 통한 초기화	
		
		Music m2 = new Music("아파트", "로제", "댄스곡", 3000); // m1 생성자 통한 초기화
		 
		Music m3 = new Music(); //m3 setter 통한 초기화
		m3.setTitle("달팽이");
		m3.setSinger("김재환");
		m3.setGenre("발라드");
		m3.setPrice(100);

		
		// 출력
		// m1은 getter로 출력
		System.out.println("==== m1출력 ====");
		System.out.println("title :" + m1.getTitle());
		System.out.println("singer :" + m1.getSinger());
		System.out.println("genre :" + m1.getGenre());
		System.out.println("price :" +m1.getPrice());
		
		// m2, m3는 display() 통해서 한번에 출력
		System.out.println("==== m2출력 ====");
		m2.display();
		System.out.println("==== m3출력 ====");
		m3.display();
		

	}

}
