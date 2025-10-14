import java.io.File;
import java.io.IOException;

public class Ex02_File {

	public static void main(String[] args) {

		File f1 = new File("A");
		File f2 = new File("B");
		File f3 = new File("C");
		File f4 = new File(f1, "abc.txt"); // A폴더\abc.txt


		if(f1.exists()) { // A폴더가 존재한다면?
			f1.renameTo(f2); // "A"라는 폴더의 이름을 "B"로 변경
			System.out.println("폴더명 변경됨");
		}else { // A폴더가 존재하지 않는다면
			f1.mkdir(); // 만약 없다면 폴더를 생성
			System.out.println("폴더 생성함");


			// createNewFile()
			// 반드시 예외처리를 해야함.
			// Unhandled exception type IOException
			// IOException이 발생하니 반드시 예외처리를 해야함.

			try {
				f4.createNewFile();
				System.out.println("파일생성함");}
			catch(IOException e) {
				System.out.println("파일 생성중 예외 박생");
			}

		}// else
		
		// Delete()
		// 삭제성공 True, 실패 False 
		// 폴더안에 파일이 있으면 삭제실패
		if(f3.exists()) { //만약 f3, C폴더가 존재한다면
			boolean d = f3.delete(); // f3, C폴더 삭제
			System.out.println(d); 
		}
	}

}
