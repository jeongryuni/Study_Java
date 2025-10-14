import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class BookDao { // DB

	String driver = "oracle.jdbc.driver.OracleDriver";
	String url = "jdbc:oracle:thin:@localhost:1521:orcl";
	String id = "sqlid";
	String pw = "sqlpw";
	Connection conn = null;
	PreparedStatement ps = null;
	ResultSet rs = null;

	public BookDao(){
		try {
			Class.forName(driver);
			System.out.println("드라이버 로드 성공"); 
		} catch (ClassNotFoundException e) {
			System.out.println("드라이버 로드 실패"); 
			e.printStackTrace();
		}
	} 

	public void getConnect() {

		try {
			conn = DriverManager.getConnection(url, id, pw);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// 1. 조회
	public ArrayList<BookBean> getAllBook() {
		getConnect();
		ArrayList<BookBean> lists = new ArrayList<BookBean>();
		try {
			String sql = "select * from book order by no";
			ps = conn.prepareStatement(sql);

			rs = ps.executeQuery();
			while(rs.next()) {
				int no = rs.getInt("no");
				String title = rs.getString("title");
				String author = rs.getString("author");
				String publisher = rs.getString("publisher");
				int price = rs.getInt("price");
				//String pub_day = rs.getString("pub_day");

				//Date d = rs.getDate("pub_day");
				//String pub_day = String.valueOf(d);

				String pub_day = String.valueOf(rs.getDate("pub_day"));

				//String s = String.valueOf(11); // 11=>"11"

				BookBean bb = new BookBean();
				bb.setNo(no);
				bb.setTitle(title);
				bb.setAuthor(author);
				bb.setPublisher(publisher);
				bb.setPrice(price);
				bb.setPub_day(pub_day);

				lists.add(bb);

			}//while
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(conn!=null)
					conn.close();
			}catch(SQLException e) {

			}
		}

		return lists;
	}//getAllBook

	public ArrayList<BookBean> getBookBySearch(String column,String search_word) {
		//		title,리
		//		author,정
		//		publisher,출판
		getConnect();
		ArrayList<BookBean> lists = new ArrayList<BookBean>();
		try {
			//3.sql문 작성
			//select * from book where title like '%리%'
			//select * from book where author like '%정%'
			//select * from book where publisher like '%출판%'
			String sql = "select * from book where "+column +" like ?";
			ps = conn.prepareStatement(sql);
			ps.setString(1,"%"+search_word+"%"); //%리%

			//4
			rs = ps.executeQuery();
			while(rs.next()) {
				int no = rs.getInt("no");
				String title = rs.getString("title");
				String author = rs.getString("author");
				String publisher = rs.getString("publisher");
				int price = rs.getInt("price");
				Date t = rs.getDate("pub_day");
				String pub_day= String.valueOf(t);

				BookBean bb = new BookBean();
				bb.setNo(no);
				bb.setTitle(title);
				bb.setAuthor(author);
				bb.setPublisher(publisher);
				bb.setPrice(price);
				bb.setPub_day(pub_day);

				lists.add(bb);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(rs!=null)
					rs.close();
				if(ps!=null)
					ps.close();
				if(conn!=null)
					conn.close();
			}catch(SQLException e) {

			}
		}

		return lists;

	}//getBookBySearch

	public void insertData(String title,String author, String publisher, int price, String pub_day) {
		getConnect();
		int cnt=-1;
		String sql = "insert into book values(bseq.nextval,?,?,?,?,?)";

		try {
			ps = conn.prepareStatement(sql);

			ps.setString(1, title);
			ps.setString(2, author);
			ps.setString(3, publisher);
			ps.setInt(4, price);
			ps.setString(5, pub_day);

			cnt = ps.executeUpdate();
			System.out.println("cnt : " + cnt);			

		} catch (SQLException e) {
			e.printStackTrace();
		}finally {

			try {
				if(ps != null)
					ps.close();
				if(conn !=null)
					conn.close();

			} catch (SQLException e) {
				e.printStackTrace();
			}

		}
	}

	public int updateData(BookBean bb) {
//		System.out.println(bb.getNo());
//		System.out.println(bb.getTitle());
//		System.out.println(bb.getAuthor());
//		System.out.println(bb.getPublisher());
//		System.out.println(bb.getPrice());
//		System.out.println(bb.getPub_day());
//		확인용 출력
		int cnt = -1;
		getConnect(); 

		try {
			String sql = "update book set title=?, author=?,  publisher=?, price=?, pub_day=? where no = ?";
			conn.setAutoCommit(false);
			ps = conn.prepareStatement(sql);

			ps.setString(1, bb.getTitle());
			ps.setString(2, bb.getAuthor());
			ps.setString(3, bb.getPublisher());
			ps.setInt(4, bb.getPrice());
			ps.setString(5, bb.getPub_day());
			ps.setInt(6, bb.getNo());

			cnt = ps.executeUpdate(); // 실행
			conn.commit();
		}catch (SQLException e) {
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
		return cnt;
	}

	public int deleteBook(int no) {
		int cnt = -1;
		getConnect();
	
		String sql = "delete from book where no=?";
		try {
			conn.setAutoCommit(false);
			ps = conn.prepareStatement(sql);
			ps.setInt(1, no);

			cnt = ps.executeUpdate();
			System.out.println("cnt :" + cnt);
			conn.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			try {
				conn.rollback();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		} finally {

			try {
				if(ps != null)
					ps.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return cnt;


	}

}















