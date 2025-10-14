import java.util.Scanner;

public class Ex02_1차원 {

	public static void main(String[] args) {
		
		// 이름 배열 (미리 초기화)
		String[] name = {"윤아", "아이유", "수지"}; 
		
		// 점수 배열 (크기만 지정)
		int[] score = new int[3];
		
		Scanner input = new Scanner(System.in);
		
		// 점수 입력받기
		int i;
		for(i=0; i<name.length; i++) {
			System.out.print(name[i] + "의 점수 :");
			score[i] = input.nextInt();
		}
		
		// 점수 출력
		for(i=0; i<name.length; i++) {
			System.out.println(name[i] + "의 점수" + score[i] + "점");
		}
	}

}
