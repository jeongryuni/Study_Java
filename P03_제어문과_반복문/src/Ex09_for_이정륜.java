
public class Ex09_for_이정륜 {

	public static void main(String[] args) {
		// Ex01: 별 출력
		for(int i=0; i<5; i++) {
			for(int j=0; j<=i; j++) {
				System.out.print("*");
			}System.out.println();  
		}
		
	
		/*
		별 출력
		***** 
		**** 
		*** 
		** 
		* 
		 	
		 */
			
		for(int i=1; i<=6; i++) {
			for(int j=6; j>i; j--) {
				System.out.print("*");
			} System.out.println(" ");
	}
}
}
