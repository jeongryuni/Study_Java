import java.util.ArrayList;
import java.util.Scanner;


public class Ex03_ArrayList {

	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<String>();
		int size = al.size();
		al.add("펭구");
		al.add("모코코");
		al.add("코니");
		al.add("배불뚝이");
		
		size = al.size(); 
		System.out.println("size :" + size);//4
		System.out.println(al.toString());
		
		// Object 타입으로 모든 타입을 받을 수 있다.
		Object obj = al.get(1);
		System.out.println("obj" + obj);
		
		al.add(1, "꿀벌 배불뚝이");
		System.out.println(al);
		
		int index1 = al.indexOf("꿀벌 배불뚝이"); // indexOf의 인자에는 어떤 클래스든 넣어도 상관없음
		System.out.println(index1); // 1 (앞에서부터 검색)
		
		int index2 = al.lastIndexOf("꿀벌 배불뚝이");
		System.out.println(index2); //  1 (뒤에서부터 검색했지만 같은 값이 하나뿐)
		
		boolean contains = al.contains("판다 배불뚝이"); // 포함여부 확인
		System.out.println(contains); // 판불뚝이는 존재하지 않으므로 false
		
	
		
		System.out.println("===========================");
		
		/*
		 이름 입력 :
		 	가입한 회원입니다. 2가지방법
		 	가입하지 않았습니다. 2가지 방법
		 */
		Scanner sc = new Scanner(System.in);
		System.out.print("이름 입력 :");
		String name = sc.next();
		
		// contains 방법
		if(al.contains(name)) {
			System.out.println("가입한 회원입니다.");
		}else {
			System.out.println("가입하지 않은 회원입니다.");
		}
		
		// indexOf 방법
		if(al.indexOf(name) != -1) {
			System.out.println("가입한 회원입니다.");
		}else {
			System.out.println("가입하지 않은 회원입니다.");
		}
		System.out.println("===========================");
		
		// arraylist에서 삭제하기
		// 만약 중복값이 있을경우 처음만난 값부터 삭제됨
		//al.remove(1);
		al.remove("코니");
		System.out.println(al.toString());
		
		// arraylist 초기화
		al.clear();
		System.out.println(al.toString());
		System.out.println(al.size());
	}

}



//중요한클래스
//배열이란 : 연속된 메모리, 고정된 크기
//배열은 고정된 크기의 메모리를 가져서
//컬렉션은 동적으로 메모리를 확장할 수있다.
//객체만이 저장 대상이다.
//컬렉션과 맵은 인터페이스이므로 메서드의 프로토타입만 존재한다.
//컬렉션 : 집합적인 저장공간으로서의 기능을 구현한 클래스
//맵 : 검색적인 저장공간으로서 기능을 구현한 클래스

//List : 순서가 있는 데이터의 집합. 중복을 허용
//set : 순서를 유지하지 않는 데이터의 집합. 중복 불가
//Map : 키와 값의 쌍으로 이루어진 집합