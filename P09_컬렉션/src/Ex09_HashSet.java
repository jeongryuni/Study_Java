import java.util.HashSet;
import java.util.Iterator;

public class Ex09_HashSet {

	public static void main(String[] args) {
		HashSet<String>hs = new HashSet<String>();
		System.out.println(hs.size());
		hs.add("banana");
		hs.add("orange");
		hs.add("banana");
		hs.add("apple");
		hs.add("grape");
		hs.add("banana");
		System.out.println(hs.size());
		System.out.println(hs); // 바나나를 세번 넣어도 중복이 허용되지 않아 하나의 요소만 들어감
		System.out.println(hs.isEmpty()); //비었으면 : True
		
		
		System.out.println("==========Iterator==========");
		Iterator<String> iter = hs.iterator(); //iterate : 반복하다.
		
		// 반복해서 요소를 하나씩 넣기
		// while(이터가 관리하는게 있나?:boolean리턴) ==> 요소가 존재하면 : 참, 없으면 : 거짓 
		// 요소가 있으면 다음데이터를 하니씩 가져옴
		while(iter.hasNext()) {
			String s = iter.next();
			System.out.println(s);
		}
		
		System.out.println("==========continas==========");
		// 까꿍을 포함하는가? false
		boolean c = hs.contains("까꿍");
		System.out.println(c);
		
		System.out.println("==========remove==========");
		boolean r = hs.remove("apple");
		System.out.println(r); //삭제성공:true, 삭제실패:false
		System.out.println(hs); // [banana, orange, grape]
		
		
	}

}

/*
Set interface 를 상속받음 : 순서x, 중복허용x
get 메서드가 없음 : 순서가 없어서
*/