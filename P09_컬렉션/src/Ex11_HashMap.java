import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Ex11_HashMap {

	public static void main(String[] args) {
		Map<String ,Integer> hm = new HashMap<String, Integer>();
		System.out.println(hm.size());
		hm.put("펭구", new Integer(10)); // 키, 값(value)
		hm.put("모코코", 20); // 40 ==> new Integer(40) : 오토박싱
		
		hm.put("배불뚝이", new Integer(30)); 
		hm.put("배불뚝이", 50); 
		System.out.println(hm.size());
		
		// three = 30은 나중에 들어온 three = 50값으로 덮어쓰기 되었다. (키 중복X)
		// 중복값은 덮어씌어진다.
		System.out.println(hm); // {키=값}으로 리턴되도록 오버라이딩 되어있다. 
		
		// get(키) :
		// 키가 있으면 value 출력
		// 키가 없으면 null 출력 
		Integer v = hm.get("three");
		System.out.println(v); // 50
		
		Integer v2 = hm.get("펭구");
		System.out.println(v2); // null
		
		// containsKey : hm안에 three라는 키를 포함하는가?
		// 키가 있으면 true 출력
		// 키가 없으면 false 출력
		boolean c1 = hm.containsKey("three");
		System.out.println(c1); // true
		
		
		// 입력한 이름이 있으면 나이 출력, 없으면 없습니다 출력.
		Scanner sc = new Scanner(System.in);
		System.out.print("이름 입력 :");
		String name = sc.next();
		
		System.out.println("======== q1 ========");
		// 방법1 : contains
		if(hm.containsKey(name)) {	// hashmap(hm)에 name이 포함되어있는가?
			Integer result = hm.get(name); 
			System.out.println(result);
		}else {
			System.out.println("찾는 이름이 없습니다.");
		}
		
		System.out.println("======== q2 ========");
		// 방법2 :if 조건문
		if(hm.get(name) == null) {
			System.out.println("찾는 이름이 없습니다.");
		}else {
			System.out.println(hm.get(name));
		}
		
		System.out.println("=========containsValue==========");
		// hm.containsValue(값) : (값)이 hm에 포함되어 있는거?
		System.out.println(hm.containsValue(50)); // true
		System.out.println(hm.containsValue(111)); // false
		
		
		System.out.println("=======================");
		Map<String ,Integer> goal = new HashMap<String, Integer>();
		goal.put("손흥민", 10);
		goal.put("메시", 7);
		goal.put("호날두", 9);
		
		// keySet : 키만 가져오는 메서드
		Set<String>ks = goal.keySet(); 
//		System.out.println(ks); //[호날두, 손흥민, 메시]
		
		for(String s : ks) {
			System.out.println(s + ":" + goal.get(s));
		}
		

	}

}

// Map : 키와 값을 쌍으로 데이터 표현
// 키(key)   : 중복허용X
// 값(value) : 중복허용O


// hashMap 메서드
// .put (값 넣기)
// .get메서드가 있다.
