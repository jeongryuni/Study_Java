
public class Ex08_for {

	public static void main(String[] args) {
		
		// Ex01 : 전체 구구단 만들기(세로)
		System.out.println("==========Ex01==========");
		int i, j;
		
//		  바깥 for문: 단(1~9)
		for (i=1; i<=9; i++) {
			System.out.println(i + "단");
			
			  // 안쪽 for문: 곱하는 수(1~9)
			for(j=1; j<=9; j++) {
				System.out.println(i + "*"+ j +"="+ i*j);
			}
			System.out.println("==============="); // 단이 끝날 때마다 출력
		}
		System.out.println("끝"); // 모든 단이 끝나면 출력
		
		
		// Ex02 : 가로 구구단
		System.out.println("==========Ex02==========");
		for (int m = 1; m <= 9; m++) {
            // 단(2~9)이 안쪽 for문
            for (int n = 2; n <= 9; n++) {
                // \t로 간격 맞춤
                System.out.print(n + " * " + m + " = " + (n * m) + "\t");
            }
            // 안쪽 for문이 끝나면 줄바꿈
            System.out.println();
        }
	}
}
