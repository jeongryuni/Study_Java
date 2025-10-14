import java.util.Arrays;
import java.util.StringTokenizer;
//컨트롤+쉬프트+o 누르면 자동으로 import 작성


public class Ex08_StringTokenizer {

	public static void main(String[] args) {
		// 앞에있는 문자열을 쉼표로 나눈다. ','로 나눔, 구분자
		StringTokenizer str = new StringTokenizer("2025/08|22,10:57 쉼표뒤에 구분자 작성, 미작성시 디폴트 공백",",/:|"); 
		System.out.println(str); // java.util.StringTokenizer@2f92e0f4
		System.out.println(str.toString()); // java.util.StringTokenizer@2f92e0f4

		// 정수를 리턴 : 문자가 쉼표로 나누어, 2개가 출력
		// 파싱 : 구분자로 문자열을 끊어내는 방법
		int count = str.countTokens();
		System.out.println(count);

		// str.hasMoreTokens() : boolean 반환
		// hasMoreTokens() : 남아 있는 토큰이 있으면 true 반환.
		// nextToken() : 다음 토큰을 꺼내옴.
		// 반복하면서 문자열을 하나씩 잘라 출력.
		while(str.hasMoreTokens()) {
			String token = str.nextToken();
			System.out.println(token);
		}

		System.out.println("=================");
		String[] str2 = {"펭구 :70", "모코코 :77", "도라에몽 :100"};

		int i, sum=0;
		for(i=0; i<str2.length; i++) {
			StringTokenizer st = new StringTokenizer(str2[i], ":");
			while(st.hasMoreTokens()) {
				st.nextToken(); // 펭구는 버리기
				String t = st.nextToken(); // 점수는 변수에 담기
				sum += Integer.parseInt(t);

			}
		}System.out.println(sum);

		// split : 지정한 구분자를 기준으로 나눔
		// split()
		sum=0;
		for(i=0;i<str2.length;i+=1) {
			String[] split = str2[i].split(":");
			sum += Integer.parseInt(split[1]);
		}
		System.out.println(sum);
	}
}
