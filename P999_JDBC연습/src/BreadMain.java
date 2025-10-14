import java.util.ArrayList;
import java.util.Scanner;

public class BreadMain {
	Scanner sc = new Scanner(System.in);
	BreadDao bdao = new BreadDao(); 

	public BreadMain() {
		init();
	}

	public void init(){

		while(true) {

			System.out.println();
			System.out.println("1. 빵 정보 조회");
			System.out.println("2. 빵 조건 조회");
			System.out.println("3. 빵 정보 추가");
			System.out.println("4. 빵 정보 수정");
			System.out.println("5. 빵 정보 삭제");
			System.out.println("6. 빵 정렬");
			System.out.println("7. 회사별 빵 메뉴 리스트 조회");
			System.out.println("8. 빵가게 빵 평균 가격");
			System.out.println("9. 프로그램 종료");
			System.out.println();

			int menu = sc.nextInt();
			switch(menu) {
			case 1:
				// 1. 빵 정보 조회
				ArrayList<BreadBean>lists =  bdao.getBreadAll();
				display(lists);
				break;
			case 2:
				// 2. 빵 조건 조회
				BreadChoice();
				break;
			case 3:
				// 3. 빵 정보 추가
				insertBread();
				break;
			case 4:
				// 4. 빵 정보 수정
				updateBread();
				break;
			case 5:
				// 5. 빵 정보 삭제
				deleteBread();
				break;
			case 6:
				// 6. 빵 정렬
				orderByBread();
				break;
			case 7:
				// 7. 빵 메뉴 리스트
				BreadList();
				break;
			case 8:
				// 8. 빵가게 빵 평균 가격
				avgBread();
				break;
			case 9:
				System.out.println("프로그램 종료");
				System.exit(0);
				break;
			default:
				System.out.println("1-9사이 입력하세요");
			}
		}

	}


	// 8. 빵가게 빵 평균 가격
	private void avgBread() {
		ArrayList<BreadBean> lists = bdao.avgBread();
		BreadBean bb = new BreadBean();
		System.out.printf("%-15s %8s%n", "회사명", "평균가격");
		for(BreadBean x : lists) {
			System.out.printf("%-15s %8d%n",x.getCompany(), x.getPrice());
		}
		
	}

	// case 7 : 회사별 빵 메뉴 리스트 조회
	private void BreadList() {
		System.out.println("회사명 입력 : ");
		String company = sc.next();
		ArrayList<BreadBean> lists = bdao.groupBread(company);

		if(lists.isEmpty()) {
			System.out.println("없는 회사명 입니다");
		}else {
			for(int i=0; i<lists.size(); i++) {
				BreadBean bb = lists.get(i);
				System.out.println(
						"회사명 : "+ bb.getCompany()	+ "\t빵 :"+bb.getName()
						);
			}
		}


	}


	// case 6 : 빵 정렬
	private void orderByBread() {
		String column;
		System.out.println("정렬 순서 선택");
		System.out.println("1. 번호순");
		System.out.println("2. 제품명순");
		System.out.println("3. 칼로리순");
		System.out.println("4. 회사명순");
		System.out.println("5. 가격순");

		int choice_num = sc.nextInt();
		switch(choice_num) {
		case 1:
			column = "num";
			break;
		case 2:
			column = "name";
			break;
		case 3:
			column = "calorie";
			break;
		case 4:
			column = "company";
			break;
		case 5:
			column = "price";
			break;
		default : System.out.println("1-5사이 입력");
		return;
		}
		System.out.println("1 : 오름차순 \t 2 : 내림차순");
		int choice_num2 = sc.nextInt();
		String column2 = null;
		switch(choice_num2) {
		case 1 : 
			column2 = "asc";
			break;
		case 2:
			column2 = "desc";
			break;
		}
		ArrayList<BreadBean>lists = bdao.orderByBread(column, column2);
		display(lists);
	}

	// case 5 : 빵 정보 삭제
	private void deleteBread() {
		System.out.println("삭제 할 번호 입력 :");
		int delete_num = sc.nextInt();

		bdao.deleteBread(delete_num);

	}

	// case 4 : 빵 정보 수정
	private void updateBread() {
		System.out.println("빵 정보 수정");
		System.out.println("변경할 목록 번호");
		System.out.println("1. 가격 변경");
		System.out.println("2. 제품명 변경");
		System.out.println("3. 칼로리 변경");
		System.out.println("4. 알레르기정보 변경");

		String column;
		int choice_num = sc.nextInt();
		switch(choice_num) {
		case 1: 
			System.out.println("1. 가격 변경");
			column = "price";
			break;
		case 2:
			System.out.println("2. 제품명 변경");
			column = "name";
			break;
		case 3:
			System.out.println("3. 칼로리 변경");
			column = "calorie";
			break;
		case 4:
			System.out.println("4. 알레르기정보 변경");
			column = "allergy_info";
			break;
		default : 
			System.out.println("1-5사이 번호만 입력");
			return;
		}
		System.out.print("수정할 번호 입력 : ");
		String update_num = sc.next();

		System.out.print("수정할 값 입력 : ");
		String update_bread = sc.next();

		bdao.updateBread(column, update_num, update_bread);


	}

	// case 3 : 빵 정보 추가
	private void insertBread() {

		System.out.println("빵 정보 추가");
		System.out.print("제품명 :");
		sc.nextLine();
		String name = sc.nextLine();

		System.out.print("칼로리 :");
		int calorie = sc.nextInt();
		sc.nextLine();

		System.out.print("회사명 :");
		String company = sc.nextLine();

		System.out.print("제품 가격 :");
		int price = sc.nextInt();
		sc.nextLine();

		System.out.print("알레르기 유발 성분 :");
		String allergy_info = sc.nextLine();

		bdao.BreadBean(name, calorie, company, price, allergy_info);

	}

	// case 2 : 빵 조건 조회
	private void BreadChoice() {
		String column = null;

		System.out.println("검색할 조건 선택");
		System.out.println("1. 제품명\t2.회사명");
		int choice_menu = 0;

		while(true) {
			try {
				choice_menu = sc.nextInt();
			}catch(Exception e) {
				sc.next();
				System.out.println("1,2 중에 선택하세요");
				continue;
			}

			switch(choice_menu) {
			case 1:
				column = "name";
				break;
			case 2:
				column = "company";
				break;
			default : System.out.println("1,2 중에 선택하세요");
			continue;
			}
			break;
		}
		System.out.println("키워드 입력하세요");
		String search_word = sc.next();
		ArrayList<BreadBean> lists = bdao.BreadChoice(search_word, column);
		display(lists);

	}

	// 빵 display
	private void display(ArrayList<BreadBean> lists) {
		System.out.printf("%-3s %-15s %-8s %-13s %-8s %-20s%n",
		        "번호", "제품명", "칼로리", "회사명", "가격", "알레르기정보");
		for(int i=0; i<lists.size(); i++) {
			BreadBean bb = lists.get(i);
			System.out.printf("%-3d %-15s %-8d %-13s %-8d %-20s%n",
			        bb.getNum(),
			        bb.getName(),
			        bb.getCalorie(),
			        bb.getCompany(),
			        bb.getPrice(),
			        bb.getAllergy_info()
			);
		}
	}

	public static void main(String[] args) {
		new BreadMain();

	}

}
