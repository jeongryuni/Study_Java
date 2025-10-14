import java.util.ArrayList;
import java.util.Scanner;

public class AlbumsMain { 

	Scanner sc = new Scanner(System.in);
	AlbumsDao adao = new  AlbumsDao(); // 3번

	public AlbumsMain() { // 2번
		init();			// 5번
	}

	public void init() { // 6번
		int num, price;

		while(true) {
			System.out.println("1. 모든 정보 조회");
			System.out.println("2. 조건 조회");
			System.out.println("3. 등수 조회");
			System.out.println("4. 정보 추가");
			System.out.println("5. 정보 수정");
			System.out.println("6. 정보 삭제");
			System.out.println("7. 정렬");
			System.out.println("8. 그룹메서드 정의");
			System.out.println("9. 프로그램 종료");
			int menu;
			menu = sc.nextInt();
			switch(menu) {
			// 정보 조회
			case 1:
				// adao.getAllAlbums()가 list를 리턴하므로 ArrayList<AlbumsBean>에 담기
				ArrayList<AlbumsBean> lists = adao.getAllAlbums(); //8번
				getAllAlbums(lists); // 9
				break;

			case 2:
				// 정보 검색	
				getSearchAlbums();
				break;
			case 3:
				getAlbumByRange();
				break;
			case 4: 
				insertData();
				break;
			case 5:
				updataAlbums();
				break;
			case 6:
				deleteAlbums();
				break;
			case 7:
				align();
				break;
			case 8:
				group();
				break;
			case 9:
				System.exit(0);
				System.out.println("프로그램 종료");
				break;
			default:
				System.out.println("1-9만 입력 가능");
			}
		}
	}

	// case 8
	private void group() {
		System.out.println("그룹화할 회사명 입력 : ");
		String group = sc.next();
		AlbumsBean ab = adao.group(group);

		if(ab == null) {
			System.out.println("없는 회사명 입니다");
		}else {
			System.out.println("회사명\t 앨범 가격 평균");
			System.out.println(ab.getCompany() +"\t"+ ab.getPrice());
		}

	}	


	private void align() {
		System.out.println("정렬할 항목 선택");
		System.out.print("번호 : 1  제목 : 2 가수명 : 3 번호입력 >>");
		String column = null, way = null;

		int align_num = sc.nextInt();
		switch(align_num) {
		case 1: column = "num"; break;
		case 2: column = "song"; break;
		case 3: column = "singer"; break;
		default : System.out.println("1~3만 입력가능"); return;
		}


		System.out.println("정렬 방법 선택");
		System.out.print("오름차순 :1 내림차순 :2 번호입력>>");
		int align_way = sc.nextInt();

		switch(align_way) {
		case 1 : way = "asc"; break;
		case 2 : way = "desc"; break;
		default :System.out.println("1~2만 입력"); return;
		}
		ArrayList<AlbumsBean> lists= adao.align(column, way);
		showAlbums(lists);
	}

	private void showAlbums(ArrayList<AlbumsBean> lists) {
		display(lists);

	}

	private void deleteAlbums() {	
		System.out.println("번호 입력");
		int num = sc.nextInt();

		adao.deleteAlbums(num);
	}

	private void updataAlbums() {
		int price, num;
		String song, singer, company, pub_day;
		System.out.println("수정할 번호");
		num = sc.nextInt();

		System.out.println("song 입력");
		song = sc.next();

		System.out.println("singer 입력");
		singer = sc.next();

		System.out.println("company 입력");
		company = sc.next();

		System.out.println("Price 입력");
		price = sc.nextInt();

		System.out.println("pub_day 입력");
		pub_day = sc.next();


		//adao.updataAlbum(num, song, singer, company, price, pub_day);
		AlbumsBean ab = new AlbumsBean(num, song, singer, company, price, pub_day);
		adao.updataAlbum(ab);

	}

	private void insertData() {
		int price;
		String song, singer, company, pub_day;

		System.out.println("song 입력");
		song = sc.next();

		System.out.println("singer 입력");
		singer = sc.next();

		System.out.println("company 입력");
		company = sc.next();

		System.out.println("Price 입력");
		price = sc.nextInt();

		System.out.println("pub_day 입력");
		pub_day = sc.next();

		adao.insertData(song, singer, company, price, pub_day);

	}


	private void getAlbumByRange() {
		System.out.println("시작 등수");
		int from = sc.nextInt();

		System.out.println("끝 등수");
		int to = sc.nextInt();

		ArrayList<AlbumsBean> lists = adao.getAlbumByRange(from, to);
		System.out.println("등수\t번호\t제목\t가수\t회사가격\t출시");
		for(int i=0; i<lists.size(); i+=1) {
			AlbumsBean ab = lists.get(i);
			System.out.println(
					ab.getRank()
					+ "\t" +ab.getNum()		
					+ "\t" + ab.getSong()
					+ "\t" + ab.getSinger()
					+ "\t" + ab.getCompany()
					+ "\t" + ab.getPrice()
					+ "\t" + ab.getPub_day()
					);
		}	
	}


	// case 2 : 정보조회 
	private void getSearchAlbums() { // 11번
		System.out.println("제목 :1, 가수 :2, 회사 :3 검색");
		System.out.println("검색 항목 입력 : ");

		int search_num = sc.nextInt();
		String column = null; 
		String keyword;
		switch(search_num) {
		case 1: 
			System.out.println("검색할 제목 입력:");
			column = "song";
			break;

		case 2:
			System.out.println("검색할 가수 입력:");
			column = "singer";
			break;

		case 3:	
			System.out.println("검색할 회사명 입력");
			column = "company";
			break;

		default :
			System.out.println("1-3만 입력가능");
		}
		keyword = sc.next(); //검색할 단어 
		ArrayList<AlbumsBean> lists = adao.getSearchAlbums(column, keyword);
		display(lists);

		// 검색할 컬럼과 단어를 넘김
		// adao.getSearchAlbums(column, keyword);로 넘겨서 검색하고
		// ArrayList로 리턴받아 출력
	}



	// case 1 : 정보 전체조회
	private void getAllAlbums(ArrayList<AlbumsBean> lists) {//10번
		display(lists);
	}

	// 정보조회 display
	private void display(ArrayList<AlbumsBean> lists) { // 
		System.out.println("순서\t제목\t가수\t회사\t가격\t출시");
		for(int i=0; i<lists.size(); i+=1) {
			AlbumsBean ab = lists.get(i);
			System.out.println(
					ab.getNum() 
					+ "\t" + ab.getSong()
					+ "\t" + ab.getSinger()
					+ "\t" + ab.getCompany()
					+ "\t" + ab.getPrice()
					+ "\t" + ab.getPub_day()
					);
		}	
	}

	public static void main(String[] args) { 
		new AlbumsMain(); // 1번

	}

}
