class Game{
	private String name;
	private String kind;
	private String company;
	private int year;
	
	public Game(){
		
	}
	
	public Game(String name, String kind, String company, int year) {
		this.name = name;
		this.kind = kind;
		this.company = company;
		this.year = year;
	}
	
	public void display() {
		System.out.println("게임명 :" + name);
		System.out.println("게임장르 :" + kind);
		System.out.println("회사 :" + company);
		System.out.println("출시연도 :" + year);
	}	
}// Game


class Server extends Game{
	private String world;
	private int channel;
	
	
	public Server(String name, String kind, String company, int year ,String world, int channel) {
		super(name, kind, company, year);
		this.world = world;
		this.channel = channel;
	}
	public void display() {
		super.display();
		System.out.println("선택 월드 :" + world);
		System.out.println("선택 채널 :" + channel);
	}
	
}// Server

class User extends Server{
	private String nickname;
	private String userclass;
	
	public User(String name, String kind, String company, int year ,String world, int channel, String nickname, String userclass) {
		super(name, kind, company, year, world, channel);
		
	}
	
}// User
public class Ex05_이정륜 {

	public static void main(String[] args) {
		System.out.println("===== Game 클래스 =====");
		Game g = new Game("메이플스토리", "RPG", "nexon" ,2003); 
		g.display();
		System.out.println("===== Server 클래스 =====");
		Server sv = new Server("메이플스토리","RPG", "nexon" , 2003,"루나", 24);
		sv.display();	
		System.out.println("===== User 클래스 =====");
		User u = new User("메이플스토리","RPG", "nexon" , 2003,"루나", 24, "이정륜", "도적");
		u.display();
		
		System.out.println("===== 다형성 =====");
		Game sv2 = new Server("메이플스토리","RPG", "nexon" , 2003,"루나", 24);
		sv2.display();
		
		Game u2 = new User("메이플스토리","RPG", "nexon" , 2003,"루나", 24, "이정륜", "도적");
		u2.display();
		
		// 배열생성
		Game[] gm = {
				new Game("메이플스토리", "RPG", "nexon" ,2003),
				new Server("메이플스토리","RPG", "nexon" , 2003,"루나", 24),
				new User("메이플스토리","RPG", "nexon" , 2003,"루나", 24, "이정륜", "도적")
		};
		
		int i =0;
		for(Game x:gm) {
			for(i=0; i<gm.length; i+=1) {
				x.display();
			}
		}
	}

}
