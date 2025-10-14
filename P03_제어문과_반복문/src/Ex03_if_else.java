import java.util.Scanner;

public class Ex03_if_else {
	/*
	// 예제문제 1: 학점 구하기 
	 
	이름 입력=>윤아
	국어 점수=>77
	영어 점수=>88
	수학 점수=>98
	---------------------------
	이름	국어	영어	수학
	---------------------------
	윤아	77	88	98
	---------------------------
	총점: 263
	평균: 87.67
	---------------------------
	학점=B
	
	평균이 90점 이상이면 학점=A
	평균이 80~89점 이상이면 학점=B
	평균이 60점 미만이면 학점=F
	*/
	public static void main(String[] args) {

		// 입력 
		Scanner input = new Scanner(System.in);
		System.out.print("이름 입력 :");
		String name = input.next();
		System.out.printf("이름 : %s\n",name);
		
		System.out.print("국어 점수 입력 :");
		int kor = input.nextInt();
		
		System.out.print("영어 점수 입력 :");
		int eng = input.nextInt();
		
		System.out.print("수학 점수 입력 :");
		int math = input.nextInt();
		
		// 점수 출력		
		System.out.println("-----------------------------");
		System.out.println("이름\t국어\t영어\t수학");
		System.out.println("-----------------------------");
		System.out.println(name+"\t"+kor+"\t"+eng+"\t"+math);
		
		int total = kor + eng + math;
		double avg = (double)total / 3;
		System.out.println("-----------------------------");
		System.out.printf("총점 : %d\n", total);
		System.out.printf("평균 : %.2f\n", avg);
		
		
		// 학점 조건문
		String grade;
		
		if (90 <= avg) {
			grade = "A";
			System.out.println("학점 : " + grade);
			
		}else if (80<= avg){
			grade = "B";
			System.out.println("학점 : " + grade);
		
		}else if (70<= avg){
			grade = "C";
			System.out.println("학점 : " + grade);
			
		}else if (60<= avg){
			grade = "D";
			System.out.println("학점 : " + grade);	
			
		}else {
			grade = "F";
			System.out.println("학점 : " + grade);
		}
		

		switch ((int) avg / 10) {
		    case 10: // 평균이 100점인 경우
		    	grade = "A";
		    	break;
		    case 9:  // 90~99
		        grade = "A";
		        break;
		    case 8:  // 80~89
		        grade = "B";
		        break;
		    case 7:  // 70~79
		        grade = "C";
		        break;
		    case 6:  // 60~69
		        grade = "D";
		        break;
		    default: // 0~59
		        grade = "F";
		}

		System.out.println("학점 : " + grade);

		
	}

}
