import java.util.Scanner;

public class Ex01_연산자 {

	public static void main(String[] args) {
		
		int num1, num2;
		Scanner num = new Scanner(System.in);
		System.out.print("정수1 입력 :");
		num1 = num.nextInt();
		
		System.out.print("정수2 입력 :");
		num2 = num.nextInt();
		
		System.out.println(num1 + "+" + num2 + "=" + (num1 + num2));
	
		System.out.println(num1 + "-" + num2 + "=" + (num1 - num2));
		
		System.out.println(num1 + "*" + num2 + "=" + (num1 * num2));
		
		System.out.println(num1 + "/" + num2 + "=" + (num1 / num2));
		
		System.out.printf("%d/%d = %.3f\n", num1, num2,(double)num1 / num2);
		
		System.out.println(17/5);
		System.out.println(17%5);
		
		num.close();
	}

}
