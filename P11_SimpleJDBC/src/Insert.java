import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Insert {

	public static void main(String[] args) {
		
		String driver = "oracle.jdbc.driver.OracleDriver";
		String url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String id = "sqlid";
		String pw = "sqlpw";
		
		Connection conn = null;
		PreparedStatement ps = null;
		
		// 1. 드라이버 로드
		try {
			Class.forName(driver);
			
			//2. 계정 접속
			conn = DriverManager.getConnection(url, id, pw);
			
			// 3. sql문 작성 - 분석
			int num = 5;
			String name = "태연";
			String addr = "경주";
			//String sql = "insert into test (num, name, addr) values("+ num +",'"+ name + "','" + addr +"')";
			//String sql = "insert into test (num, name, addr) values (4, '슬기', '경기')";
			
			String sql = "insert into test (num, name, addr) values(?,?,?)";
			ps = conn.prepareStatement(sql); // 분석
			
			ps.setInt(1, num); // 1 : 물음표위치
			ps.setString(2, name);
			ps.setString(3, addr);
			
			// 4. select 실행
			int cnt = ps.executeUpdate();
			System.out.println("cnt : " + cnt);
			System.out.println(num + "," + name +"," + addr);
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if(ps != null) {
				try {
					ps.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if(conn != null)
			try { 	// 5. 접속끊기
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}
		
	
		
		

	}

}
