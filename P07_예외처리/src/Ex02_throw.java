

public class Ex02_throw {
	public static void main(String[] args) {
		try {
			call();
			System.out.println("call메서드에서 정상 처리됨");
		}catch(ArithmeticException e) {
			System.out.println("call메서드에서 예외 발생함");
		}
	}


	public static void call() {
		try {
			int result = 3/0; 	// Error :  ArithmeticException
			System.out.println("연산 성공");
			
			// ArithmeticException e = new ArithmeticException
		}catch(ArithmeticException e) {
			System.out.println("연산중 예외 발생");
			throw e;
			// throw : 예외가 발생한 정보를 넘김
		}
	}

}
