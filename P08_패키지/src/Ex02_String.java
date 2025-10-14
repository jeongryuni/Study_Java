import java.lang.String;
import java.util.Scanner;
// java.lang 패키지는 import를 안해도 사용가능

public class Ex02_String {

	public static void main(String[] args) {
//		String s1 = new String("Have a Nice Day");//
//		String s2 = new String("Have a Nice Day");//
//		String s2 = "abc";
		
		String s1 = ("Have a Nice Day");//
		String s2 = ("Have a Nice Day");//
		
		// String 클래스는 Object의 toString()을 오버라이딩했어요:
		/*
		 * Object의 toString을 재정의(오버라이딩)해서 문자열 자체를 반환하도록 리턴함
		 @Override
		 public String toString() {
    			return this;   // 문자열 자체를 반환
			}		  
		 */
		System.out.println(s1.toString()); // ==> 따라서 주소를 반환하지 않고 문자열반환
		
		// public int length() {
		//     return value.length >> coder();
		// 
		int len = s1.length(); // String의 메서드 호출 , 문자열 개수 리턴
		System.out.println(len);
		
		
		// boolean java.lang.String.equals(Object anObject)
		// Stirng이 만든 메서드는 boolean으로 문자열을 비교
		// boolean으로 반환해야 함, 변수 boolean타입으로 생성
		boolean x = s1.equals(s2);
		System.out.println(x); // 문자열 비교
		
		if(x == true) {
			System.out.println("두 문자열 같음");
		}else {
			System.out.println("두 문자열 다름");
		}
		
		/*
		아래 주소값 False
		String s1 = new String("HaND");
		String s2 = new String("HaND");
		==> new를 이용해서 문자열을 생성하면 똑같은 문자열도 새로운 주소를 생성한다. 
		
		아래 주소값은 true
		String s1 = ("HaND");
		String s2 = ("HaND");
		==> 리터럴 형태로 문자열을 생성하면 같은 내용의 문자열은 모두 하나의 String인스턴스를 참조한다.
		/
		   
		 == → 주소(참조값) 비교
		.equals() → 실제 문자열 값 비교
		
		 */
		
		// 문자열을 사전순(lexicographical order, 알파벳 순) 으로 비교할 때 사용하는 메서드
		/*
		result == 0 → 두 문자열이 같다
		result < 0 → s1이 s2보다 사전순으로 앞에 있다
		result > 0 → s1이 s2보다 사전순으로 뒤에 있다
		 * 
		 */
		
		// s1: 'N' (대문자 N, 유니코드 값 78)
		// s2: 'D' (대문자 D, 유니코드 값 68)
		// 78 - 68 = 10
		
		
		
		int compareTo = s1.compareTo(s2);
		System.out.println(compareTo); // 10
		
		if(compareTo == 0) {
			System.out.println("두 문자열 같음");
		}else {
			System.out.println("두 문자열 다름");
		}
		
		
		
		boolean e2 = s1 == s2; // 문자열의 주소 비교할때 "==" 이용
		System.out.println(e2);
		
		boolean equals = s1.equals(s2);
		System.out.println(equals); // 문자열 비교
		
		int len1 = s1.length(); // String의 메서드 호출 , 문자열 개수 리턴
		System.out.println(len1);
				
		
		boolean e3 = s1.equalsIgnoreCase(s2); // 대소문자 구분 없이 문자열이 같은지 비교
		System.out.println(e3); 
		
		System.out.println(s1.compareTo(s2));
		int compareTo2 = s1.compareToIgnoreCase(s2); // 대소문자 구분 없이 사전순 비교
		System.out.println(compareTo2); // 0
		
		String concat = s1.concat("하하");
		System.out.println(concat);
		
		int indexOf =s1.indexOf("nice");
		System.out.println("indexOf :" + indexOf); // 문자위치 찾기 앞
		if(indexOf != -1) {
			System.out.println("nice 포함됨");
		}else {
			System.out.println("nice 포함안됨");
		}
		
		
		int lastIndexOf =s1.lastIndexOf("a"); 
		System.out.println(lastIndexOf); // 문자 위치 찾기 뒤
		
		String exst1 = "   abc  DE  F g h ";
		System.out.println("exst1 length :" + exst1.length()); // 18
		System.out.println("exst1 공백삭제 전:" + exst1);
		
		String trim = exst1.trim();
		System.out.println("exst1 공백삭제 후 :" + trim); //공백 삭제
		System.out.println("trim.length :" + trim.length()); //14
		
		
		// 대문자변경
		String toUpperCase =  s1.toUpperCase();
		System.out.println("toUpperCase :" + toUpperCase);
		
		String toLowerCase = s1.toLowerCase();
		System.out.println("toLowerCase : "+toLowerCase);
		
		// "nice" 포함되어 있는지
		boolean contains = s1.contains("nice");
		System.out.println("contains :" + contains); // false
		
		if(contains == true) {
			System.out.println("nice 포함됨");
		}else {
			System.out.println("nice 포함안됨");
		}
		
		
		// 3번쨰 인덱스 가쟈오기
		char charAt = s1.charAt(3);
		System.out.println("charAt :" + charAt);
		
		// 5번째부터 끝까지 가져오기
		String substring1 = s1.substring(5);
		// 5번쨰부터 9번쨰 앞에있는 것까지 가져오기 5~<9
		String substring2 = s1.substring(5, 9);
		
		System.out.println(substring1);
		System.out.println(substring2);
		
		String fullName = "Hello.java"; // a.txt bc.df
		String filenName; // Hello,a,bc
		
		int pos = fullName.indexOf(".");
		System.out.println("pos :" + pos); //.의 위치 : 4
		String fileName = fullName.substring(0, pos); // 0부터 점 앞부분까지
		String ext = fullName.substring(pos+1); // 점 뒤부터 끝까지
		System.out.println("파일명 :" + fileName);
		System.out.println("확장자 :" + ext);
		
		String id = "kim";
		String pw = "1234";
		Scanner sc = new Scanner(System.in);
//		String scid = sc.next();
		
//		do {
//		    System.out.print("id입력: ");
//		    String scid = sc.next();
//		    System.out.print("pw입력: ");
//		    String scpw = sc.next();
//
//		    if (scid.equals(id) && (scpw.equals(pw))) { // 입력값과 등록된 아이디가 완전히 같을 때
//		        System.out.println("등록된 아이디 입니다.");
//		        break; // 루프 종료
//		    } else {
//		        System.out.println("아닙니다.");
//		    }
//		} while (true);
		
		Student str1 = new Student(2020, "인간1"); // s1 = 100번지
		Student str2 = new Student(2023, "인간2"); // s2 = 200번지
		
		System.out.println(str1.equals(str2));
	
			
		
		
		
		
		
		
//		
//		String line = "ww.eerrrr..tt..wwww..ee.";
//		int index = line.indexOf(".");
//		while(index != -1) {
//			System.out.println("'.' 위치: " + index);
//			index = line.indexOf(".", + index + 1);
//		}
//		
		
		
		
		
		
		

	}

}

/*
		✅ 정리
		equals() : 완전히 같은지(대소문자 구분 O)
		equalsIgnoreCase() : 완전히 같은지(대소문자 구분 X)
		compareTo() : 사전순 비교(대소문자 구분 O) → 같으면 0, 앞이면 음수, 뒤면 양수
		compareToIgnoreCase() : 사전순 비교(대소문자 구분 X) → 같으면 0 
		concat() : 문자열 연결
*/
