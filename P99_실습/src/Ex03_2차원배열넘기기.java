
public class Ex03_2차원배열넘기기 {

	public static void main(String[] args) {
		int [][]arr = {
				{1,2,3},
				{4,5,6},
				{7,8,9}
		}; // 2차원 배열 생성
		
		send(arr);

	}

	public static void send(int[][]array) {
		for(int i=0; i< array.length; i+=1) {
			for(int j=0; j<array[i].length; j +=1) {
				System.out.println(array[i][j]);
			}
		}
	}
}
