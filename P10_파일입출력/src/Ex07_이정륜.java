import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Scanner;




class Voca{

	public int inputMenu(Scanner sc){
		System.out.println("1.단어입력 2.단어검색 3.종료 : ");
		int menu=0;
		try{
			menu = sc.nextInt();
		}catch(Exception e) {
			System.out.println("숫자 1,2,3중에 선택하세요");	
			sc.next(); // 잘못 입력한 값 버리기
		}
		return menu;
	}



	public void inputWord(){
		FileWriter fw = null;
		BufferedWriter bw = null;

		try {		
			System.out.println("단어/뜻 입력 : ");
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			String word = br.readLine();
			System.out.println(word);

			fw = new FileWriter("word.txt", true); 
			bw = new BufferedWriter(fw, 4); 

			bw.write(word);
			bw.newLine();
			bw.flush();	

			fw.close();
			bw.close();

		} catch(Exception e) {
			e.printStackTrace();
		}

	}
	public void findword() throws Exception{
		System.out.println("검색 단어 입력 : ");
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String word = br.readLine();

		FileReader fr = new FileReader("word.txt");
		

		boolean findword = false;
		while(true) {
			findword = false;
			String line = br.readLine();
			if(line == null)
				break;
			if (line.isEmpty()) continue;
			String word1 = (line.split("/")[0]);
			String word2 = (line.split("/")[1]);

			if(word.equals(word1)) {
				System.out.println(word2);
				findword = true;
				break;
			}else if(word.equals(word2)){
				System.out.println(word1);
				findword = true;}
				break; 

		}
		if(findword == false)	{
			System.out.println("찾는 단어 없음");
		}
	}

}



public class Ex07_이정륜 {

	public static void main(String[] args) throws Exception {
		InputStream is = System.in;
		Scanner sc = new Scanner(System.in);	

		FileWriter fw = null;
		BufferedWriter bw = null; 
		FileReader fr = null;
		BufferedReader br = null;


		int menu;
		while(true) {
			Voca voca = new Voca();
			menu = voca.inputMenu(sc);
			switch(menu) {

			case 1 : 
				voca.inputWord();break;
			case 2:
				voca.findword();break;		
			case 3:
				System.out.println("종료되었습니다.");
				return;
			default: ;
			}

			// switch ~ case
		}// while


	}


}

