import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ex12_HashMap {

	public static void main(String[] args) {
		Map<String, String> dic = new HashMap<String, String>();
		dic.put("pencil", "연필");
		dic.put("banana", "바나나");
		dic.put("desk", "책상");
		dic.put("sky", "하늘");

		System.out.println(dic);

		Scanner sc = new Scanner(System.in);


		do {
			System.out.print("찾는 단어는? 나가기q: ");
			String input = sc.next();

			if (input.equals("q")) {  // 종료 조건을 먼저 확인!
				System.out.println("프로그램 종료!");
				break;
			}
			
			// 키 검색
			if (dic.containsKey(input)) {
				System.out.println(dic.get(input));
			} else {
				System.out.println("없습니다.");
			}
			

		} while (true);

	}
}
