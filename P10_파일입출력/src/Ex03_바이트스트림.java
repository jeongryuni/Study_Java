import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

//바이트스트림 (FileInputStream)
// 스트림은 읽거나, 쓰거나 둘중하나 가능
//- 파일의 내용을 "바이트 단위(0~255)"로 읽어오는 스트림
//- 알파벳, 숫자, 기호, 이진데이터(이미지, 동영상 등)까지 모두 처리 가능
//- 프로그램과 파일 사이에 데이터를 주고받는 "연결 다리(통로)" 역할을 한다.
public class Ex03_바이트스트림 {

	public static void main(String[] args) {

		FileInputStream fis = null; // null값으로 초기화를 해주어야 마지막에 fis를 끊을때 오류가안남 
		FileOutputStream fos = null;
		try {
			// FileInputStream
			// from.txt 파일을 읽기 위한 바이트스트림 생성
			// 연결다리 역할
			// 반드시 FileInputStream 객체를 생성하기 위해 예외처리를 해야함
			// 읽기 위한 다리
			fis = new FileInputStream("from.txt"); 
			
			// FileOutputStream : 쓰기위한 다리 
			// 파일이 자동으로 생김 <- 파일을 미리 만들지않아도 에러안남
			
			// false, X : 새로운 파일 생성
			// true : 기존내용에 내용 추가
			fos = new FileOutputStream("to.txt", true);  
			System.out.println("파일 열기 성공!");

			// Unhandled exception type IOException
			// 예외처리
			int r;
			while(true) {
				// 파일 끝에는 eof라고 있다
				// eof(end of file)를 만나면 -1를 반환한다.
				// 따라서 r이 -1을 만나면 반복문이 끝나도록 함
				r = fis.read(); // ==> 한글자씩 읽기
				//System.out.print(r + " "); // 마지막에 -1

				if(r == -1) 
					break;
				System.out.print((char)r);
				fos.write(r); // G 111, (char)을 기입하지 않아도 자동으로 한글자씩 문자로 바꿈

			}

		} catch (FileNotFoundException e) {
			System.out.println("from.txt 파일을 찾을 수 없습니다.");
			//            e.printStackTrace();
		}catch(IOException e){
			System.out.println("read() 읽는중에 예외 발생");
			e.printStackTrace();
		}finally {
			try {
				fis.close();
				fos.close();
			} catch (IOException e) {
				e.printStackTrace();
			} //fis의 연결다리를 끊는다. Unhandled exception type IOException
		}

	}
}

//바이트스트림 (FileInputStream)
//스트림은 읽거나, 쓰거나 둘중하나 가능
//- 파일의 내용을 "바이트 단위(0~255)"로 읽어오는 스트림
//- 알파벳, 숫자, 기호, 이진데이터(이미지, 동영상 등)까지 모두 처리 가능
//- 프로그램과 파일 사이에 데이터를 주고받는 "연결 다리(통로)" 역할을 한다.

// FileInputStream : 파일을 읽기 위한 다리
// 반드시 FileInputStream 객체를 생성하기 위해 예외처리를 해야함


// FileOutputStream : 쓰기위한 다리 
// 파일이 자동으로 생김 <- 파일을 미리 만들지않아도 에러안남
// false, X : 새로운 파일 생성
// true : 기존내용에 내용 추가
// (char)을 기입하지 않아도 자동으로 한글자씩 문자로 바꿈


//파일 끝에는 eof라고 있다
// eof(end of file)를 만나면 -1를 반환한다.
// 따라서 r이 -1을 만나면 반복문이 끝나도록 함
// r = fis.read(); // ==> 한글자씩 읽기
//System.out.print(r + " "); // 마지막에 -1

/*
Class ClassNotFoundException  

java.lang.Object
java.lang.Throwable
java.lang.Exception
java.lang.ReflectiveOperationException
java.lang.ClassNotFoundException  


Class IOException  

java.lang.Object
java.lang.Throwable
java.lang.Exception
java.io.IOException  

 */ 
