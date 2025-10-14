import java.util.Enumeration;
import java.util.Vector;

public class Ex08_Vector {

	public static void main(String[] args) {
		Vector<String> v = new Vector<String>();
		
		System.out.println(v.size()); // 0
		v.add("봄"); //요소
		v.add("여름");//요소
		v.add("봄");//요소
		v.add("겨울");//요소
		
		System.out.println(v.size()); // 4
		System.out.println(v); // [봄, 여름, 봄, 겨울]
		
		String s = v.get(0);	// 0번째 인덱스를 가져옴
		System.out.println(s); // 출력결과 : 봄
		
		System.out.println("============Enumeration============");
		// Enumeration : 
		// 제너릭 기술 이용 가능
		// 따라서 <String> 기입
		Enumeration<String> enu = v.elements(); // v.elements : v가 가지고있는 모든 요소를 가지고오기

		// Enumeration의 메서드 :  hasMoreElements()
		// 하나라도 가지고 있으면 true를 반환, 
		
		// arraylist는 불가능하다. <== size를 이용해서 출력가능 or for문
		while(enu.hasMoreElements()) {
			String e = enu.nextElement();
			System.out.println(e);
			
		}
		for(String s2 : v) {
			System.out.println(s2);
		}
		
		System.out.println("============for문===========");
		for(int i=0; i<v.size(); i++) {
//			v.elementAt(i);
			String s2 = v.get(i);
			System.out.println(s2);
		}
				
	}

}
