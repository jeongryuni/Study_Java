import java.util.Arrays;

public class Ex05_이정륜 {

	public static void main(String[] args) {
		int sum = 0;

		int[] arr = new int[10]; 
		arr[0] = 1;
		arr[1] = 1;
		
		for(int i=2; i<arr.length; i++) {
			arr[i] = arr[i-1] + arr[i-2];
		}
		System.out.println(Arrays.toString(arr));

	}
}
	






// 피보나치 수열
// 0 1 < 기본값으로 넣기
// 1 1 2 3 5 8 13 21 34 55
// 0번 1번에는 1,1을 넣고 시작하기