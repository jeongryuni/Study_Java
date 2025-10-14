// default package : Ex06_import
// 다른 패키지에 있으면 찾지 못하므로 import로 불러와주기
// com.javastudy파일에 있는 Car파일을 불러오기
import com.javastudy.Car;

public class Ex06_import {

	public static void main(String[] args) {
		Car c = new Car("아방떼", 200);
		c.prnCar(); // 실행

	}

}
