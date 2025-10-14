import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Ex04_Buffer {

	public static void main(String[] args) {

		// data.txt에 1~9출력	
		FileInputStream fis = null;
		FileOutputStream fos = null;
		BufferedInputStream bis= null;
		BufferedOutputStream bos = null;
		try {
			// 파일쓰기
			// data.txt파일을 쓰기위한 연결다리
			fos = new FileOutputStream("data.txt", false);
			
			// Buffer : 임시 기억장소
			// fos를 통해서 data.txt까지 가기전에
			// Data.txt까지 가기전에 5개의 요소가 차면 fos로 보낸다.
			// 예) bos에 1,2,3,4,5를 차례대로 집어넣는다. 
			// buffer의 크기가 5이므로 5개까지 들어갈 수 있다.
			// 12345, 6이 들어오려면 자리가부족해진다. 그때 data.txt로 12345가 밀려서 이동된다.
			// 따라서 밀고 들어오는 6이 없으면 12345가 밀리지 않는다.
	
			bos = new BufferedOutputStream(fos, 5);
			
			
			for(int i=1; i<=9; i++) {
				bos.write(i+48);  // 버퍼가 가득 참, 하지만 아직 파일에는 기록 안 됨
				
				// 아스키코드 49~58까지 출력
				// 12345 <는 6이 들어오면서 버퍼에서 data.txt로 이동 
				// 6789 는 버퍼에 남아있다.
				
				
				
			}// 파일 쓰기 끝
			bos.flush(); // 끊어내기 전에 버퍼에 남아있는걸 싹 비우기 (버퍼를 “비운다” = 파일에 밀어넣어 기록한다)
			// bos.flush() → 버퍼에 남아 있던 6~9가 파일에 기록됨
			// 👉 이 시점에서 파일에는 1~9 전부 들어 있음
			
			
			//파일 읽기
			fis = new FileInputStream("data.txt"); // 1차 스트림 : 파일과 직접 연결된 스트림
			bis = new BufferedInputStream(fis,5); // 2차 스트림 : 1차 스트림의 보조역할, 2차스트림을 끊으면 1차스트림도 자동으로 끊긴다.
			
			
			while(true) {
				int r = bis.read(); // bis로 data.txt 파일 하나씩 읽기
				if(r == -1) { // > 아스키코드 49,50,51,52,53, eof를 만나면 멈춤. ==> 여기까지는 12345만 버퍼에서 이동됐다.
					break;
				}System.out.println(r);
			} // 파일 읽기 끝

		}catch (FileNotFoundException e) { // 경로가 없을때 발생하는 에러
			e.printStackTrace();
		}catch(IOException e) {
			e.printStackTrace();

		}finally {
			try {
				bos.close(); 
				// bos.close() → 혹시 남아 있는 게 있다면 또 flush 후 닫기
				// close를 하면서 버퍼에 남아있던 6789도 data.txt로 보내게 되어 data.txt에는 123456789가 남아있음.
				bis.close();
			}catch(IOException e) {
				e.printStackTrace();
			}
		}
	}

}

// BufferedOutputStream : 
