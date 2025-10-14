import java.util.Scanner;

public class Ex05_switch_case {

	public static void main(String[] args) {
		String word;
		Scanner input = new Scanner(System.in);
		System.out.println("문자 입력 : ");
		word = input.next();
		
		System.out.println("입력한 문장 :" + word);
		
		switch(word) {
		case "apple" : System.out.println("사과");
						break;
		case "grape" : System.out.println("포도");
		default : System.out.println("그 밖의 과일");
		}

	}

}
