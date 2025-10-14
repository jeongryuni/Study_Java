
public class Ex02_별만들기 {

/*	
			*
		   **
		  ***
		 ****
		*****
*/
	public static void main(String[] args) {
		for(int i=1; i<=5; i++) {
			for(int j=5; 1<=j; j--) {
				if(j>i) {
					System.out.print(" ");
				}else {
					System.out.print("*");
				}
			}System.out.println();
		}
		
		
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=5; j++) {
				if(j>=i) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}System.out.println();
		}
		
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=i; j++) {
					System.out.print("*");
				}System.out.println();
			}
		
		for(int i=1; i<=5; i++) {
			for(int j=5; j>=i; j--) {
					System.out.print("*");
				}System.out.println();
			}
	}

}
