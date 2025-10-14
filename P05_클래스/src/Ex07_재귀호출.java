
public class Ex07_재귀호출 {

	public static void main(String[] args) {
		show(3); // 호출
	}
	
	public static void show(int cnt) { // 정의
		System.out.println("cnt : " + cnt);
		if (cnt == 1)
			return;   // 종료 조건

		show(--cnt); // 재귀 호출
	}

}
