import java.util.HashMap;
import java.util.Map;
import java.util.Set;

class Movie{
	private String title;
	private int age;

	public Movie(String title, int age) {
		super();
		this.title = title;
		this.age = age;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String toString() {
		return title+"/"+age;
	}

}
public class Ex13_HashMap {

	public static void main(String[] args) {
		Movie m1 = new Movie("좀비딸", 12);
		Movie m2 = new Movie("F1", 12);
		Movie m3 = new Movie("귀멸의 칼날", 12);

		Map<String, Movie> movie = new HashMap<String, Movie>();
		movie.put("롯데시네마", m1); // 
		movie.put("CGV", m2);
		movie.put("메가박스", m3);

		// 롯데시네마 : 좀비딸 /12
		// CGV : 오징어게임/19
		// 메가박수 : 스머프/7

		// keySet() → Map에 저장된 모든 key를 Set 형태로 반환
		Set<String>key = movie.keySet();

		for(String s : key) { // s : key (극장 이름들) 키값을 s에 하나씩 
			// movie.get(s) : value (Movie 객체 → toString() 호출됨)
			System.out.println(s + ":" + movie.get(s));
		}
		
		Movie m4 = new Movie("국제시장", 15);
		movie.replace("메가박스", m4); // 영화F1 => 국제시장으로 변경, 키값이 메가박스가 똑같아서 덮어씌워짐
		
		// remove : 
		// 성공하면 삭제된 영화 출력
		// 실패하면 null 출력
		Movie rm = movie.remove("CGV"); // remove 는 movie객체를 리턴
		System.out.println(rm);
		System.out.println(movie);
		
		movie.clear();
		System.out.println(movie); // 전부 지우기


	}


}
