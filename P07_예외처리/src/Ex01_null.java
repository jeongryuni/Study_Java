
public class Ex01_null {

	public static void main(String[] args) {
		System.out.println("main 시작");
		
		
		try{
		String s = "자바";
//		String s = null;
		System.out.println(s);
		System.out.println(s.length()); // Error : NullPointerException
		
		int[] arr = {10, 20};
		System.out.println(arr[1]); // Error : ArrayIndexOutOfBoundsException
		
		int result = 3/0;
		System.out.println(result); // Error : ArithmeticException
			
		System.out.println("트라이 내부"); // 실행xxx 위에서 에러가 발생함, 에러가 발생즉시 catch로 이동하기 때문
		
		// NullPointerExceptio e = new NullPointerException()
		}catch(NullPointerException e) {
			System.out.println("NullPointerException 에러 발생함");
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndexOutOfBoundsException 에러 발생함");
		}catch(ArithmeticException e) {
			System.out.println("ArithmeticException 에러 발생함");
		}finally {
			System.out.println("finally"); // 예외가 발생하든 안하든 finally는 무조건 실행된다.
		}
		
		System.out.println("main 끝");

	}

}


// 예외처리
// try {
// 에러 감지하는 블럭
// } catch (에러 이벤트변수)

/*
 *  예외처리
 *  try {
 *    에러를 감지하는 블럭
 * } catch(에러 이벤트변수)
 
 
  에러가 발생하면 갑자기 객체가 자동으로 만들어진다.
  객체를 가지고 catch로 넘어온다.
  new NullPointerException()
  
  에러가 발생할 것 같으면 트라이에 코드를 넣어
  발생하는 에러를 캐치에 넣어 예외처리를 함
  캐치로 잡히는 에러는 처음만나는 에러만 잡는다.
  따라서 첫 에러 이후 뒤에 나오는 에러는 잡히지 않는다.
 */
