class Top3<T>{ //T라는 이름으로 지정한 확정하지 않은 자료가 있음을 설정
	// 안에 이름은 임의지정
	private T data;
	public void setData(T data) {
		this.data = data;
	};
	public T getData() {
		return data;
	}

}// Top


public class Ex02_UseGeneric {
	public static void main(String[] args) {
		// T의 미지정 타입은 new 객체를 생성할때 지정한다.
		// Integer타입의 형태로 지정	
		Top3<Integer> t1 = new Top3<Integer>();
		t1.setData(123);
		Integer a = t1.getData();
		System.out.println(a);

		// String타입의 형태로 지정
		Top3<String> t2 = new Top3<String>();
		t2.setData("generic");
		String b = t2.getData();
		System.out.println(b);
	}
}

// 제너릭
// 객체를 생성할때 미지정타입의 객체의 타입을 설정하여
// 하나의 클래스로 여러타입의 객체를 생성할 수 있다.
