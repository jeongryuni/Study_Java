import java.util.Arrays;
import java.util.HashSet;

public class Ex10_HashSet {

	public static void main(String[] args) {
		// 로또 배열
		int i=0;
		int[]arr = new int[6];
		// 1~10정수 난수

		while(true){
			arr[i] =  (int)(Math.random()*11)+1;
			for(int j=0; j<i; j++) {
				if(arr[i] == arr[j]) {
					arr[i] = (int)(Math.random()*11)+1;
					j=-1;
				}
			}
			i++;
			if(i==6)
				break;
		}
		for(i=0; i<arr.length; i++) {
			System.out.print(arr[i] + ", ");
		}
		
		System.out.println();
		
		HashSet<Integer>lt = new HashSet<Integer>();
		int count = 0;
		while(true) {	
			int ran = (int)(Math.random()*11)+1;
			lt.add(ran);
			count ++; // 반복횟수를 세기위한 count변수
			//hashset은 중복을 허용하지 않으므로 사이즈를 원하는 개수만큼 맞춰놓으면 중복값이 없을때까지 사이즈에 알아서 넣는다.
			if(lt.size()==6) 
				break;
		}
		System.out.println(lt);
		System.out.println("반복횟수 : " + count);


	}

}


