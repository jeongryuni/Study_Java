
public class Ex01_1차원 {

	public static void main(String[] args) {
		// 배열 : 같은 타입(자료형)의 데이터를 한 묶음으로 관리하는 것
		// 연속된 메모리를 갖는다. (주소가 쭉 연결되어 있다. int = 4byte, double = 8byte)
				
		// 배열 선언 + 초기화
		System.out.println("========배열 선언========");
		
		// 방법 1: 선언과 동시에 값 초기화
		int[] x = {10, 20, 30};
		
		// 방법 2: new 키워드와 함께 값 초기화
//		int[] x = new int[] {10, 20, 30};
//		
//		// 방법 3: 크기만 지정 후 나중에 값 대입
//		int[] x = new int[3]; 
//		x[0] = 10;
//		x[1] = 20;
//		x[2] = 30;
		
		
		// 배열 변수 자체 출력 → 주소값(참조값)
		System.out.println("========배열의 주소 값========");
		System.out.println("x :" + x);
		
		// 인덱스로 요소 출력
		System.out.println("========배열 인덱스로 출력========");
		System.out.println(x[0]);
		System.out.println(x[1]);
		System.out.println(x[2]);
		
		// for문으로 인덱스 접근
		System.out.println("========for문으로 인덱스 접근========");
		for(int i=0; i<=2; i++) {
			System.out.println(x[i]);
		}
		
		// 확장 for문
		System.out.println("========확장 for문으로 인덱스 접근========");
		for(int y:x) {//확장 for문
			System.out.println(y);
		}
		
		// 배열 길이(length) 활용
		System.out.println("========배열 길이(length) 활용========");
		System.out.println(x.length); // (길이)개수:3
		for(int i=0; i<x.length; i++) {
			System.out.println(x[i]);
		}
		
		// Ex01 : 점수배열 총점, 평균 출력하기
		System.out.println("========Ex01========");
		int sum = 0;
		int[] jumsu = {77, 89, 92, 40, 97, 68};
		for(int i=0; i<jumsu.length; i++) {
			System.out.println("점수 목록 : " + jumsu[i]);
			sum = sum +jumsu[i];

		}System.out.println("점수 총합 : "+ sum);
		
		double avg = (double)sum / jumsu.length;
		System.out.printf("평균 : %.2f\n", avg);
		
		// ===== Ex02: 최댓값, 최솟값 =====
		int max, min;
		max = jumsu[0]; // 첫 값으로 초기화 : 초기값을 넣어줘야 비교가능
		min = jumsu[0];
		for(int i=0; i<jumsu.length; i++) {
			if(max < jumsu[i]) {
				max = jumsu[i];
			
			}
			if(min > jumsu[i]) {
				min = jumsu[i];
			}
		}
		System.out.println("max :" + max);
		System.out.println("min :" + min);		
	}	
}
