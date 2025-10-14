import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

// Database 작업
public class PersonDao {

	Connection conn = null;
	PreparedStatement ps = null;
	ResultSet rs = null;

	String driver = "oracle.jdbc.driver.OracleDriver";
	String url = "jdbc:oracle:thin:@localhost:1521:orcl";
	String id = "sqlid";
	String pw = "sqlpw";

	public PersonDao() { // 1. 드라이버로드
		System.out.println("PersonDao 생성자");

		try {
			Class.forName(driver);

			System.out.println("드라이브 로드 성공");
		} catch (ClassNotFoundException e) {	
			System.out.println("드라이브 로드 실패");
			e.printStackTrace();
		}

	}//

	public void getConnect() { // 2. 계정 접속
		try {
			conn = DriverManager.getConnection(url, id, pw);
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}



	// 1. 정보조회
	public ArrayList<PersonBean> getAllPerson() { // PersonBean을 리턴
		getConnect(); // 2. 계정접속 메서드 호출
		ArrayList<PersonBean> list = new ArrayList<PersonBean>();

		try {
			String sql = "Select * from person order by num";
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();

			// 컬럼 한줄씩 읽기
			while(rs.next()) {
				int num= rs.getInt("num");
				String name = rs.getString("name");
				int age = rs.getInt("age");
				String gender = rs.getString("gender");
				String birth = rs.getString("birth");

				// PersonBean 파일에 있는 클래스에 묶기
				PersonBean pb = new PersonBean();
				pb.setNum(num);
				pb.setName(name);
				pb.setAge(age);
				pb.setGender(gender);
				pb.setBirth(birth);

				list.add(pb);

			}


		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(ps != null)
					ps.close();
				if(rs!=null)
					rs.close();
				if(conn !=null)
					conn.close();
			}catch(SQLException e) {

			}	
		}
		return list;
	} //getAllPerson


	// case 2: 성별로 조회
	public ArrayList<PersonBean> getPersonByGender(String gender) { // 3.
		getConnect(); // 1번 실행후 작업을 끊어서 계정에 다시 접속
		ArrayList<PersonBean> list = new ArrayList<PersonBean>();
		String sql = "select * from person where gender = ? order by num";
		try {
			// 3.
			ps = conn.prepareStatement(sql);
			ps.setString(1, gender); 


			// 4.
			rs = ps.executeQuery(); //select문 실행
			while(rs.next()) {
				int num = rs.getInt("num");
				String name = rs.getNString("name");
				int age = rs.getInt("age");
				String gender2 = rs.getString("gender"); // 생성자 인자와 젠더이름이 같아서 2로 바꿈
				String birth = rs.getString("birth");

				PersonBean pb = new PersonBean();
				pb.setNum(num);
				pb.setName(name);
				pb.setAge(age);
				pb.setGender(gender2);
				pb.setBirth(birth);

				list.add(pb);

			}// while

		} catch (SQLException e) {

			e.printStackTrace();
		} finally {
			try {
				if(conn != null)
					conn.close();
				if(rs != null)
					rs.close();
				if(ps != null)
					ps.close();
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}return list;
	}

	// 5. 정보 입력
	public void insertData(String name, int age, String gender, String birth) {
		//		확인용 출력
		//		System.out.println(name);
		//		System.out.println(age);
		//		System.out.println(gender);
		//		System.out.println(birth);

		String sql = "insert into person(num, name, age, gender, birth) values (perseq.nextval,?,?,?,?)";
		getConnect(); // 계정접속

		int cnt = -1;
		try {
			ps = conn.prepareStatement(sql); // sql분석

			ps.setString(1, name); // 물음표위치 1
			ps.setInt(2, age);
			ps.setString(3, gender);
			ps.setString(4, birth);

			// sql실행
			cnt = ps.executeUpdate();
			System.out.println("cnt : " + cnt);

		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(ps !=null)
					ps.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

	}
	public void updateData(int num, String name, int age, String gender, String birth) {
		int cnt = -1;
		System.out.println(num);
		System.out.println(name);
		System.out.println(age);
		System.out.println(gender);
		System.out.println(birth);

		getConnect(); 

		String sql = "update person set name=?, age =?, gender =?, birth=? where num =?";
		try {
			ps = conn.prepareStatement(sql);		
			ps.setString(1, name);
			ps.setInt(2, age);
			ps.setString(3, gender);
			ps.setString(4, birth);
			ps.setInt(5, num);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		// 4.
		try {
			cnt = ps.executeUpdate();
			System.out.println("cnt :" + cnt);
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {		
			try {
				if(ps != null)
					ps.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}


	}//updatedata

	public void deleteData(int num) {
		int cnt = -1;
		getConnect(); 

		String sql = "delete from person where num = ?";
		try {
			ps = conn.prepareStatement(sql);
			ps.setInt(1, num);

			cnt = ps.executeUpdate();
			System.out.println("cnt :" + cnt);
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(ps != null)
					ps.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}


	}
}
