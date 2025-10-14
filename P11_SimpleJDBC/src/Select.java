import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Select {

	public static void main(String[] args) {
		String driver = "oracle.jdbc.driver.OracleDriver";
		String url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String id = "sqlid";
		String pw = "sqlpw";

		Connection conn = null; // null이면 접속x
		PreparedStatement ps = null;
		ResultSet rs = null;


		// 1. 드라이버 로드
		try {
			// 0. ojdbc8.jar 추가
			// 1. 드라이버 로드
			Class.forName(driver);
			System.out.println("드라이브 로드 성공");
			System.out.println(1);

			// 2. 계정에 접속
			conn = DriverManager.getConnection(url, id, pw); // SQLException
			// conn : sqlid / sqlpw 계정에 접속했다는 정보

			System.out.println(conn); // null이 아니면 접속 성공
			System.out.println("접속 성공");

			// 3. sql문 작성-분석
			String sql = "select * from test";
			ps = conn.prepareStatement(sql);   
			// ps : sql문 분석한 정보가 들어감
			System.out.println(2);

			// 4. sql문 실행
			rs = ps.executeQuery(); // select문 실행
			System.out.println(3);
			while(rs.next()) {
				System.out.println(4);
				// 한줄만 접근
				int num = rs.getInt("num"); // "컬럼명"
				String name = rs.getString("name");
				String addr = rs.getString("addr");
				System.out.println(num + "," + name + "," +addr);
			}

		} catch (ClassNotFoundException e) {
			System.out.println("드라이브 로드 실패");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("접속 실패");
			e.printStackTrace();
		}finally{
			// 접속 끊기 전 사용한 자원 끊기
			if(ps != null) { // ps가 null이 아니면, sql문 분석한 정보가 들어갔다면
				try {
					ps.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if(rs != null) { // rs가 null이 아니면, select문을 실행 했다면}
			try {
				rs.close();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}

			// 5. 접속끊기
			if(conn != null) { //conn이 접속 성공했다면,
				try {
					conn.close();
					System.out.println("접속 끊기 성공");
				} catch (SQLException e) { // 접속끊을떄 발생할 수 있는 에러
					System.out.println("접속 끊기 실패");
					e.printStackTrace();
				}
			}
		}
	}

	}
}

// JDBC : Java Database Connectivity 자바와 db연결
