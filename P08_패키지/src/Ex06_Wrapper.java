
public class Ex06_Wrapper {

	public static void main(String[] args) {
		int sum = 0;
		int[]arr = {1,2,3,4,5};
		for(int i=0; i<arr.length; i++) {
			sum = sum + arr[i];
		}System.out.println("sum :" + sum);
		
		
		
		String[] arr2 = {"1", "2", "3", "4", "5"};
		int sum2 = 0;
	
		for(int i=0; i<arr2.length; i++) {
			sum2 = sum2 + Integer.valueOf(arr2[i]);
		}System.out.println("sum2 :" +sum2);
		
		
		
		String[] str = {"펭구 :70", "모코코 :77", "도라에몽 :100"};
		// 콜론 다음의 숫자를 가져오기		
		System.out.println(str[0].indexOf(":"));
		
		int index=0;
		String sub;
		int result = 0;
		for(int i=0; i<str.length; i++) {
			index = str[i].indexOf(":");
			sub = str[i].substring(index+1);
			result = result + Integer.valueOf(sub);
			System.out.println(str[i] + ", " + "index:" + index + ", " + "sub:" + sub);
			
//			result = Integer.valueOf(str[i].substring(str[i].indexOf(":")));
		}System.out.println("합계 :" + result);
	}

}
