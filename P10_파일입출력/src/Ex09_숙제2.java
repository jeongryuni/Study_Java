import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Ex09_숙제2 {

	public static void main(String[] args) throws IOException {

		Scanner sc = new Scanner(System.in);
		String menu, str;
		BufferedReader br = null; // 키보드와 연결다리(스트림)생성 
		BufferedReader br2 = null; // voca.txt에서 읽어들이기 위한 연결다리 
		BufferedWriter bw = null; // voca.txt에 쓰기위한 연결다리 
		String line = null;
		boolean flag = false;
		
		while(true) {
			System.out.print("1.단어입력 2.단어검색 3.종료 >> ");
			menu = sc.next(); // "1"
			
			switch(menu) { 
			case "1" : 
				System.out.print("단어/뜻 입력>>");
				br = new BufferedReader(new InputStreamReader(System.in));
				str = br.readLine(); // blue sky/푸른 하늘(엔터)
				
				bw = new BufferedWriter(new FileWriter("c:\\sun\\voca.txt",true));
				bw.write(str);
				bw.newLine();
				bw.close();
				
				break;
				
			case "2" : 
				flag = false;
				System.out.print("검색 단어 입력>>");
				br = new BufferedReader(new InputStreamReader(System.in)); //키보드와 연결해서 키보드로 입력한 문자열을 읽어들일수 있도록 했음  
				str = br.readLine(); // ApPle(엔터)
				
				br2 = new BufferedReader(new FileReader("c:\\sun\\voca.txt"));
				while( (line = br2.readLine()) != null) {
					//System.out.println(line); // apple/사과
					String[] token = line.split("/");
					if(token[0].compareToIgnoreCase(str) == 0) {
						System.out.println("단어>"+token[0]);
						System.out.println("뜻>"+token[1]);
						flag = true;
					}
					
				
				}//while
				
				if(flag == false) {
					System.out.println("찾는 단어 없음");
				}
				br2.close();
				break;
				
			case "3" :
				 System.out.println("프로그램을 종료합니다.");
				 System.exit(0);
			}//switch
			
		}//while 



	}



}





/*
단어장에 단어가 계속 추가되도록 하기
1.단어입력 2.단어검색 3.종료
>>1
단어/뜻 입력>>apple/사과
1.단어입력 2.단어검색 3.종료
>>1
단어/뜻 입력>>desk/책상
1.단어입력 2.단어검색 3.종료
>>1
단어/뜻 입력>>blue sky/푸른 하늘
1.단어입력 2.단어검색 3.종료
>>2
검색 단어 입력>>desk
단어>desk
단어의 뜻>책상
1.단어입력 2.단어검색 3.종료
>>2
검색 단어 입력>>chair
찾는 단어 없음
1.단어입력 2.단어검색 3.종료
>>3
프로그램을 종료합니다.
 */