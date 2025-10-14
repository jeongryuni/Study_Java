import java.io.File;

public class Ex01_File {

	public static void main(String[] args) {
		// 파일 객체 생성
		File win = new File("c:\\windows\\"); 
		System.out.println(win.toString());
		boolean result1 = win.isDirectory();
		System.out.println(result1);
		
		// 폴더
		String result2 = win.isDirectory() ? "폴더" : "파일";
		System.out.println(result2);
		
		// 파일
		String result3 = win.isFile() ? "파일" : "폴더";
		System.out.println(result3);
		
		
		// windows폴더안에 들어가있는 파일 출력
		String[] lists = win.list();
		for(int i=0; i<lists.length; i++) {
			
            // [파일 객체 만드는 방법]
            // 방법1) 전체 경로 문자열을 직접 적어주기
            // File kind = new File("c:\\windows\\", lists[i]); // 부모경로 + 파일명

            // 방법2) 이미 생성한 File 객체(win)를 부모로 사용하고, 그 안의 하위 요소 이름을 붙이기
			
//			File kind = new File("c:\\windows\\", lists[i]); //문자열, 문자열
			File kind = new File(win, lists[i]); //(부모 File, 자식 이름)
			if(kind.isFile()) { //만약 windows안에있는 것들이 파일이면?
				System.out.println("파일 : " + lists[i]); // 파일 출력
			}else { 
				System.out.println("폴더 : " + lists[i]); // 아니면 폴더출력
			}
			
		}
	}

}
