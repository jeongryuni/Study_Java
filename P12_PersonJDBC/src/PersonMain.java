import java.util.ArrayList;
import java.util.Scanner;

public class PersonMain{ // 콘솔에 하는 작업을 이 클래스에 작업

	Scanner sc = new Scanner(System.in);
	PersonDao pdao = new PersonDao(); // PersonDao.java 파일의 PersonDao 객체생성

	public PersonMain() {
		System.out.println("PersonMain 생성자");
		init();
	}

	private void init() {
		int menu;

		while(true) {
			System.out.println("=== 메뉴 선택하기 ===");
			System.out.println("1. 전체 정보 조회");
			System.out.println("2. 성별로 조회");
			System.out.println("3. 정보 수정");
			System.out.println("4. 정보 삭제");
			System.out.println("5. 정보 추가");
			System.out.println("6. 프로그램 종료");
			System.out.println(">> 메뉴번호입력");

			menu = sc.nextInt();
			
			
			switch(menu) {
			
			// case 1: 정보조회
			case 1: 
				ArrayList<PersonBean> list = pdao.getAllPerson();  
				for(int i=0; i<list.size(); i++) {
					PersonBean pb = list.get(i);
					System.out.println(
							pb.getNum()
							+ "\t" + pb.getName()
							+ "\t" + pb.getAge() 
							+ "\t" + pb.getGender()
							+ "\t" + pb.getBirth()
							);
				}
				break;
			case 2: 
				getPersonByGender();
				break;
			case 3: 
				updateData();
				break;
			case 4: 
				deleteData();
				break;
			case 5: 
				insertData();
				break;
			case 6: 
				System.out.println("프로그램을 종료합니다.");
				System.exit(0);
				break;
			default : System.out.println("1~6번호만 입렭하세요");
			} // switch
		}//while
	}// init

	// case 4: 정보삭제
	private void deleteData() {
		int num;
		System.out.println("번호 입력 :");
		num = sc.nextInt();
		
		pdao.deleteData(num);
	}

	// case 3: 정보수정
	private void updateData() {
		String name, gender, birth;
		int age, num;
		System.out.println("번호는 시퀀스로 자동입력");
		System.out.println("번호 입력 :");
		num = sc.nextInt();
		
		System.out.println("이름 입력");
		name = sc.next();
		
		System.out.println("나이 입력");
		age = sc.nextInt();
		
		System.out.println("성별 입력");
		gender = sc.next();
		
		System.out.println("생일 입력");
		birth = sc.next();
		
		pdao.updateData(num, name, age, gender, birth);
		
		
	}// UpdateData
	
	// case :5 정보추가
	private void insertData() {
		String name, gender, birth;
		int age;
		System.out.println("번호는 시퀀스로 자동입력");
		
		System.out.println("이름 입력");
		name = sc.next();
		
		System.out.println("나이 입력");
		age = sc.nextInt();
		
		System.out.println("성별 입력");
		gender = sc.next();
		
		System.out.println("생일 입력");
		birth = sc.next();
		
		pdao.insertData(name, age, gender, birth);
	}//insertData

	// case 2: 성별 찾기 메서드
	private void getPersonByGender() {
		System.out.println("찾으려는 성별");
		String gender = sc.next();

		ArrayList<PersonBean> list = pdao.getPersonByGender(gender);
		System.out.println("번호\t이름\t나이\t성별\t생년월일");
		displayPerson(list); // display 호출

	}
	// case2 : 성별찾기 메서드의 display
	public void displayPerson(ArrayList<PersonBean> list) {
		System.out.println("번호\t이름\t나이\t성별\t생년월일");
		for(int i=0; i<list.size(); i++) {
			PersonBean pb = list.get(i);
			System.out.println(
					pb.getNum()
					+ "\t" + pb.getName()
					+ "\t" + pb.getAge() 
					+ "\t" + pb.getGender()
					+ "\t" + pb.getBirth()
					);
		}

	}

	public static void main(String[] args) {
		
		new PersonMain();

	}

}
