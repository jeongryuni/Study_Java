// 추상클래스 과제
// 정규직 계약직 일용직 월급 계산 메서드 필수
// getMinthPay() 추상메서드로 지정
// Employee는 추상클래스로 냅두고 상속된 자녀들이 getMinthPay()를 완성, 이름만 상속해주기
// 정규적 (pay/(double)12) + (bonus/(double)12) 
// 계약직 pay/(double)12 * hireYear 
// 일용직 pay * workDay
// display를 이용해 개인정보 출력, 임금출력

abstract class Employee{
	/*
	사번(empno) 
	이름(name) 
	금액(pay)
	 */
	public String empno;
	public String name;
	public int pay;
	
	public Employee(String empno, String name, int pay) {
		this.empno = empno;
		this.name = name;
		this.pay = pay;
	}
	
	// private일 경우 아래에 대치
//	public int getPay(){
//		return pay;
//	}
	public abstract double getMonthPay();
	
	// 부모가 private일 경우
	// pay메서드 생성
	// pay를 리턴받아 월급계산 
	// pay에 메서드 대치
	
// 부모 display
	
//	public void display() {
//		System.out.println("사번 :" + empno);
//		System.out.println("이름 :" + name);
//		System.out.println("연봉 :" + pay);
//	}
	

}
// 정규직
class FullTime extends Employee{ 
	/*
	사번(empno) 
	이름(name) 
	금액(pay)-연봉 
	보너스(bonus) 
	 */
	private int bonus;

	public FullTime(String empno, String name, int pay, int bonus) {
		super(empno, name, pay);
//		this.empno = empno;
//		this.name = name;
//		this.pay = pay;
		this.bonus = bonus;	
	}

	@Override
	public double getMonthPay() {
		return ((this.pay/(double)12) + (this.bonus/(double)12));	
	}	

	public void display() {
//		super.display();  			// display 상속
		
		System.out.println("사번 :" + empno);
		System.out.println("이름 :" + name);
		System.out.println("연봉 :" + pay);
		System.out.println("보너스 :" + bonus);
	}
}

// 계약직
class Contract extends Employee{
	/*
	사번(empno) 
	이름(name) 
	금액(pay) 
	계약기간(hireYear) 
	 */
	public int hireyear;

	public Contract(String empno, String name, int pay, int hireyear) {
		super(empno, name, pay);
//		this.empno = empno;
//		this.name = name;
//		this.pay = pay;
		this.hireyear = hireyear;
	}

	@Override
	public double getMonthPay() {
		return (pay/(double)12 * hireyear);
	}
	public void display() {
//		super.display();   			// display 상속
		
		System.out.println("사번 :" + empno);
		System.out.println("이름 :" + name);
		System.out.println("연봉 :" + pay);
		System.out.println("계약기간 :" + hireyear);
	}
}

// 일용직
class PartTime extends Employee{
	/*
	사번(empno) 
	이름(name) 
	금액(pay)-일당 
	월 근무일(workDay)  

	 */
	public int workday;

	public PartTime(String empno, String name, int pay, int workday) {
		super(empno, name, pay);
//		this.empno = empno;
//		this.name = name;
//		this.pay = pay;
		this.workday = workday;
	}

	@Override
	public double getMonthPay() {
		return ((double)pay * workday);		
	}
	
	public void display() {
//		super.display(); 			// display 상속
		System.out.println("사번 :" + empno);
		System.out.println("이름 :" + name);
		System.out.println("연봉 :" + pay);
		System.out.println("월 근무일 :" + workday);
	}
	
}



public class Ex11_이정륜 {
	public static void main(String[] args) {
		FullTime f = new FullTime("F01", "인간3", 100, 400);
		Contract c = new Contract("C01", "인간2", 200, 5);
		PartTime p = new PartTime("P01", "인간1", 300, 7);
		
		f.display();
		System.out.println(f.getMonthPay());

		c.display();
		System.out.println(c.getMonthPay());

		p.display(); //display를 이용해 개인정보 출력
		System.out.println(p.getMonthPay());

		// 세 객체가 Employee 이므로 배열로 만들어 위에내용 한번더 출력
		System.out.println("====== 배열 생성 후 출력 ======");
					
		Employee []arr = {p, c, f}; // 업캐스팅
		
//		 Employee에 display를 적었을 경우 display 상속
//		for(int i=0; i<arr.length; i+=1) {
//			arr[i].display();
//			System.out.println(arr[i].getMonthPay());
//		}
		
		System.out.println("===for문===");
		// Employee에 display를 적지 않았을 경우
		// 위에서 display 주석처리
		int i=0;
		try {
		for(i=0; i<=arr.length; i+=1) {
			if(arr[i] instanceof FullTime) {
				((FullTime)arr[i]).display();
				System.out.println(arr[i].getMonthPay());
				System.out.println();
			}
			if(arr[i] instanceof Contract) {
				((Contract)arr[i]).display();
				System.out.println(arr[i].getMonthPay());
				System.out.println();
			}
			else if (arr[i] instanceof PartTime){
				((PartTime)arr[i]).display();
				System.out.println(arr[i].getMonthPay());
				System.out.println();
			}
		}
		}catch(Exception e) {
			System.out.println(i + "번째 인덱스 초과");
		}

		
				
	}
}