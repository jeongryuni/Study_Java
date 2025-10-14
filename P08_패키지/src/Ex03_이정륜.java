import java.util.Arrays;
/*
		배열 0번방은 : a의 개수 증가
		배열 1번방은 : b의 개수 증가

		str의 글자 개수 세기 : len();
		0 ~<40 i++
		0번째 글자 가져오기
		1번째 글자 가져오기
		b를 만나면 = 아스키코드 b(98)-97 = 1번방++ 

 */
public class Ex03_이정륜 {

	public static void main(String[] args) {
		String str = "Stars can’t shine without darkness";
		int[] alpha = new int[26]; 
		
		
		char ch;
		// 선생님코드
		for(int i=0; i<str.length(); i++) {
			ch = str.charAt(i);
			if(ch>='A' && ch<='Z') { // 대문자인가?
				alpha[ch-65]++;		 // 아스키코드 - 65
			}else if(ch >='a' && ch<='z'){ // 소문자인가?
				alpha[ch-97]++;			// 아스키코드 - 97
			}
		}
		//
	/*	
		for(int i=0; i<str.length(); i++) { // 문장길이 만큼 반복
			str = str.toLowerCase();		// 소문자로 변환
			int c = str.charAt(i) - 97;		// 문자 하나 뽑아서 아스키코드 값에서 97('a')을 뺌
											// → 'a'=0, 'b'=1, ..., 'z'=25로 변경

			try {							// c(아스키코드 값에서 -75를 뺀 정수)
				alpha[c] +=1 ;				// alpha 배열의 c번째 위치 값에 +1 (해당 알파벳 개수 증가)
			}catch(Exception e) {			// 띄워쓰기 -65 예외처리

			}
		}
		
		*/
		
		System.out.println("==========방법1==========");
		// 방법1) 아스키코드 활용
		String []ascii = new String[26];
		for(int i=97; i<=122; i++) {
			ascii[i-97] =String.valueOf((char)i); 
		}
		for(int i=0; i<alpha.length; i++) {
			System.out.println(ascii[i] + ": "+alpha[i]);
		}
		
		System.out.println("==========방법2==========");
		// 방법2) 문자열 "abcdefghijklmnopqrstuvwxyz" 활용
		for(int i=0; i<alpha.length; i++) {
			String alphabet = "abcdefghijklmnopqrstuvwxyz";
			System.out.println(alphabet.charAt(i) + ":"+alpha[i]);

		}

	}
}







