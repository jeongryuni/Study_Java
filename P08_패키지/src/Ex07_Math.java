import java.io.InputStream;
import java.util.Arrays;
import java.util.Scanner;

public class Ex07_Math {

	public static void main(String[] args) {
		// 1 ~ 45 정수 난수
		int[] lotto = new int[6];
		for(int i=0; i<lotto.length; i++) {
			lotto[i]=(int)(Math.random()*45)+1;
			for(int j=0; j<i; j++) {
				if(lotto[i] == lotto[j]) {
					lotto[i]=(int)(Math.random()*45)+1;
					j=-1; // 중복된 숫자를 다시뽑으니 앞에서부터 다시 비교할수 있도록 초기화함
				}else {
				}
			}
		}System.out.println(Arrays.toString(lotto));

		
		// 
		int[] my = new int[6];
		Scanner sc = new Scanner(System.in);
		
		for (int i = 0; i < my.length; i++) {
            System.out.print("숫자 " + (i + 1) + " 입력: ");
            my[i] = sc.nextInt();
        }

        // 3. 맞은 개수 세기
        int match = 0;
        for (int i = 0; i < my.length; i++) {
            for (int j = 0; j < lotto.length; j++) {
                if (my[i] == lotto[j]) {
                    match++;
                }
            }
        }

        // 4. 결과 출력
        System.out.println("\n=== 결과 확인 ===");
        System.out.println("컴퓨터 번호 : " + Arrays.toString(lotto));
        System.out.println("내 번호     : " + Arrays.toString(my));
        System.out.println("맞은 개수   : " + match);

        // 5. switch-case로 당첨 등수 판별
        switch (match) {
            case 6:
                System.out.println("🎉 1등! 전부 맞았습니다!");
                break;
            case 5:
                System.out.println("🎉 2등! 아쉽게 1개 모자랍니다!");
                break;
            case 4:
                System.out.println("🎉 3등! 꽤 잘 맞췄네요!");
                break;
            case 3:
                System.out.println("4등! 소액 당첨입니다!");
                break;
            case 2:
                System.out.println("5등! 번호 2개 맞음!");
                break;
            default:
                System.out.println("꽝! 다시 도전하세요 😅");
        }	
	}
}
