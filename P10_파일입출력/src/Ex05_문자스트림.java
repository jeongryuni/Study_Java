import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;

public class Ex05_문자스트림 {

	public static void main(String[] args) {
		FileWriter fw = null;
		BufferedWriter bw = null; 
		FileReader fr = null;
		BufferedReader br = null;
		try {
			// Class System
			// System.out. 은 static PrintStream 타입
			// 하나의 클래스에서 여러 메소드로 오버로딩 되었다.
			System.out.println(123);
			PrintStream ps = System.out; //PrintStream = console창을 가르킴	
			ps.println(456);
			
			// 파일생성 및 작성
			// fw : ex05 java파일과 wirte.txt를 이어줌
			fw = new FileWriter("write.txt", false); 
			bw = new BufferedWriter(fw, 4); 
			bw.write("안녕하세요"); // bw로 쓰기
			bw.newLine(); // 엔터
			bw.write("안녕하세요"); // bw로 쓰기
			
			// 파일에서 한글 읽기
			
			// 이 시정메서는 아직 파일에 그록되지 않음.
			fr = new FileReader("write.txt");
			br = new BufferedReader(fr, 4);
			
			bw.flush(); // 버퍼에 남아있던것 파일로 밀어넣기.
			// 반복해서 한글자씪 읽어들이기
			
			int r;
			while((r = br.read()) != -1) { // r이 -1이 아니면 참이 되면서 문자를 바꿔서 출력된다.
				System.out.print((char)r); // bw.close에서 기록 된다 
										// 따라서 기록이 되기전에 읽는 문장을 쓰면 출력이 안된다.
											// 하지만 flush로 밀어넣으면 출력가능 
			}
			while(true) {
				String line = br.readLine(); // 한줄씩 읽고 라인변수에 넣기
				if(line == null)
					break;
				System.out.println(line);
			}
			
			// . read : 한글자씩 읽기
			// . readLine : 한줄씩 읽기, 엔터전까지 읽어들인다.
			
			
		}catch(IOException e) { 
			// IoException e = new FileNotFoundException(); 다형성으로 부모가 자식의 오류를 잡아줌
			// FileNotFoundException 은 IoException의 자식
			// 따라서 부모인 IoException으로 예외처리가 된다.
			e.printStackTrace();
		}finally {
			try {
				bw.close(); // 파일에 기록되는 부분
				br.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

}
