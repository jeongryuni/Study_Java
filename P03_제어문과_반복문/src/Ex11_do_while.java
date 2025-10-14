
public class Ex11_do_while {

	public static void main(String[] args) {
		
		// Ex01 : for문 1~5
		System.out.println("==========Ex01==========");
		// 1 ~ 5출력
		for(int i= 1; i<=5; i++) {
			System.out.println(i);
		}
		
		// Ex02 : while문 1~5
		System.out.println("==========Ex02==========");
		int j = 0;
		while(j <=5) {
			System.out.println(j);
			j++;
		}
		
		
		// Ex03 : do while문 1~5
		System.out.println("==========Ex03==========");
		int k = 1;
		do {
			System.out.println(k);
			k++;
		}while(k<=5);
	
	/*
	 do {
	 	반복할 문장;
	 }
	 while(조건) //조건을 뒤에서 비교하여 do문에 한번은 항상 들어옴
	  
	 */

	}

}
