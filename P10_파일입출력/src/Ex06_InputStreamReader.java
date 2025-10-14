import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Ex06_InputStreamReader {
	public static void main(String[] args) throws IOException {

		System.out.println("문자열 입력 : ");
		InputStream is= System.in; // inputStreamtype
		InputStreamReader isr = new InputStreamReader(is);  //바이트 입력 => 문자 입력
		BufferedReader br = new BufferedReader(isr); // 버퍼의 도움을받아서 키보드로 입력한 값을 빠르게 읽도록함
		
//		br = new BufferedReader(new InputStreamReader(System.in));

		String s = br.readLine();
		System.out.println(s); // 공백 포함해서 데이터를 읽어들임
		//throw하면 finally를 못한다.


	}

}
//Scanner sc = new Scanner(System.in);
//		System.out.println("문자열 입력 : ");
//		String s = sc.next();
//		System.out.println(s);

/*
문자열 입력 : 
hello world
hello
*/

// 키보드는 한글입력이 안되지만 입력을 받고싶을때
// 바이트 입력 => 문자 입력 바꿔주기
// InputStream is= System.in; // inputStreamtype : 바이트문자
// InputStreamReader(is) : InputStreamReader객체에 바이트문자(is)를 넣으면 입력받을 수 있다.
