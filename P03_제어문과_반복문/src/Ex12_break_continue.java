
public class Ex12_break_continue {
	
	// Ex01 : break
	public static void main(String[] args) {
		for(int i=0; i<=10; i++) {
			if(i==5)
				break;	// 5랑 같아지면 멈추기
			System.out.print(i + " "); //0 1 2 3 4 ❤️
		}
		// 5랑 같아지면 반복문을 나옴(빠져나온 위치)
		System.out.println("❤️");
		System.out.println("============");
		
		// Ex02 : continue
		for(int i=0; i<=10; i++) {
			if(i==5)
				continue; // 5랑 같다면 바로아래 코드만 실행하지 말기 (5일때만 실행X)
			System.out.print(i + " "); // 출력 : 0 1 2 3 4 6 7 8 9 10 
		}
	}

}
