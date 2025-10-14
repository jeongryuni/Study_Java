//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//
//public class Ex08_delete {
//
//	public static void main(String[] args) {
//		String drive = "oracle.jdbc.driver.OracleDriver";
//		String url = "jdbc:oracle:thin:@localhost:orcl";
//		String id = "sqlid";
//		String pw = "sqlpw";
//		Connection conn = null;
//		try {
//			Class.forName(drive);
//			
//			conn = DriverManager.getConnection(url, id, pw);
//			
//			prepareStatement ps = conn.prepareStatement(sql);
//		} catch (ClassNotFoundException e) {
//			e.printStackTrace();
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		
//	}
//
//}
