import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Delete {

	public static void main(String[] args) {
		Connection conn = null;
		PreparedStatement ps = null;
		
		String driver = "oracle.jdbc.driver.OracleDriver";
		String url = "jdbc:oracle:thin:@localhost:1521:orcl";
		String id = "sqlid";
		String pw = "sqlpw";
		// 드라이브

			try {
				Class.forName(driver);
				conn = DriverManager.getConnection(url, id, pw);
				int num=30;
								
//				String sql = "delete from test where num=10";
				String sql = "delete from test where num=?";
				ps = conn.prepareStatement(sql);
				ps.setInt(1, num);
				
				int cnt = ps.executeUpdate();
				System.out.println("cnt :" + cnt);
				
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			} catch (SQLException e) {
				e.printStackTrace();
			}finally {
				if(ps!= null) {
					try {
						ps.close();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				
				if(conn != null) 
				{
					try {
						conn.close();
					} catch (SQLException e) {
						e.printStackTrace();
					}
				}
				
			}
		
			
			
	


	}

}
