import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class AlbumsDao { // 4번
	Connection conn = null;
	PreparedStatement ps = null;
	ResultSet rs = null;

	String driver = "oracle.jdbc.driver.OracleDriver";
	String url = "jdbc:oracle:thin:@localhost:1521:orcl";
	String id = "sqlid";
	String pw = "sqlpw";

	public AlbumsDao() {

		try {
			Class.forName(driver);
			System.out.println("드라이버 로드 성공");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public void getConnect() {
		try {
			conn = DriverManager.getConnection(url, id, pw);
			System.out.println("계정 접속 성공");
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	// case 1: 전체 조회
	public ArrayList<AlbumsBean> getAllAlbums() { // 7번
		getConnect();
		ArrayList<AlbumsBean> lists = new ArrayList<AlbumsBean>();
		String sql = "select * from albums order by num";
		try {
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();
			while(rs.next()) {
				//				int num = rs.getInt("num");
				//				String song = rs.getString("song");
				//				String singer = rs.getString("singer");
				//				String company = rs.getString("Company");
				//				int price = rs.getInt("price");
				//				String pub_day = String.valueOf(rs.getDate("pub_day"));

				AlbumsBean ab = new AlbumsBean();
				ab.setNum(rs.getInt("num"));
				ab.setSong(rs.getString("song"));
				ab.setSinger(rs.getString("singer"));
				ab.setCompany(rs.getString("company"));
				ab.setPrice(rs.getInt("price"));
				ab.setPub_day(String.valueOf(rs.getDate("pub_day")));

				lists.add(ab);				
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}finally {		

			try {
				if(ps != null)
					ps.close();
				if(rs != null)
					rs.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return lists;
	}


	// case 2: 선택 조회 
	// 12번 
	// 
	public ArrayList<AlbumsBean> getSearchAlbums(String column, String keyword) {
		getConnect();
		ArrayList<AlbumsBean> lists = new ArrayList<AlbumsBean>();
		// where 뒤, like 앞 공백
		String sql = "select * from albums where LOWER + ("+ column +")+ like LOWER(?)";
		try {
			ps = conn.prepareStatement(sql);

			ps.setString(1, "%" + keyword + "%");

			rs = ps.executeQuery(); 

			// 13번 (전체조회와 while이 같음)
			while(rs.next()) {
				System.out.println(1);

				AlbumsBean ab = new AlbumsBean();
				ab.setNum(rs.getInt("num"));
				ab.setSong(rs.getString("song"));
				ab.setSinger(rs.getString("singer"));
				ab.setCompany(rs.getString("company"));
				ab.setPrice(rs.getInt("price"));
				ab.setPub_day(String.valueOf(rs.getDate("pub_day")));
				lists.add(ab);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}finally {
			try {
				if(rs != null)
					rs.close();
				if(ps != null)
					ps.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return lists;

	}
	// case 3
	public ArrayList<AlbumsBean> getAlbumByRange(int from, int to) {
		ArrayList<AlbumsBean> lists = new ArrayList<AlbumsBean>();
		getConnect();
		String sql = "SELECT *\r\n"
				+ "FROM (\r\n"
				+ "    SELECT num, song, singer, company, price, pub_day,\r\n"
				+ "           RANK() OVER (ORDER BY price DESC) AS rank\r\n"
				+ "    FROM albums\r\n"
				+ ")\r\n"
				+ "WHERE rank BETWEEN ? AND ?";

		try {	
			ps = conn.prepareStatement(sql);
			ps.setInt(1, from);
			ps.setInt(2, to);
			rs = ps.executeQuery(); 

			while(rs.next()) {
				System.out.println(1);

				AlbumsBean ab = new AlbumsBean();
				ab.setNum(rs.getInt("num"));
				ab.setSong(rs.getString("song"));
				ab.setSinger(rs.getString("singer"));
				ab.setCompany(rs.getString("company"));
				ab.setPrice(rs.getInt("price"));
				ab.setPub_day(String.valueOf(rs.getDate("pub_day")));
				ab.setRank(rs.getInt("rank"));
				lists.add(ab);
			}			

		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(rs != null)
					rs.close();
				if(ps != null)
					ps.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}return lists;

	}


	// case 4:
	public void insertData(String song, String singer, String company, int price, String pub_day) {
		getConnect();

		String sql = "insert into albums values (bseq.nextval,?, ?, ?, ?, ?)";
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, song);
			ps.setString(2, singer);
			ps.setString(3, company);
			ps.setInt(4, price);
			ps.setString(5, pub_day);

			ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(rs != null)
					rs.close();
				if(ps != null)
					ps.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	//case 5:

	public void updataAlbum(AlbumsBean ab) {
		getConnect();

		String sql = "update albums set song=?, singer=?, company=?, price=?, pub_day=? where num=?";
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, ab.getSong());
			ps.setString(2, ab.getSinger());
			ps.setString(3, ab.getCompany());
			ps.setInt(4, ab.getPrice());
			ps.setString(5, ab.getPub_day());
			ps.setInt(6, ab.getNum());

			ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(rs != null)
					rs.close();
				if(ps != null)
					ps.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}

	}

	// case 6
	public void deleteAlbums(int num) {
		getConnect();

		String sql = "delete from albums where num = ?";
		try {
			ps = conn.prepareStatement(sql);

			ps.setInt(1, num);
			ps.executeUpdate();


		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(rs != null)
					rs.close();
				if(ps != null)
					ps.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	// case 7:
	public ArrayList<AlbumsBean> align(String column, String way) {
		getConnect();
		ArrayList<AlbumsBean> lists = new ArrayList<AlbumsBean>();
		String sql = "select * from albums order by" + " " + column + " " + way;
		try {
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();

			while (rs.next()) {
				AlbumsBean ab = new AlbumsBean();
				ab.setNum(rs.getInt("num"));
				ab.setSong(rs.getString("song"));
				ab.setSinger(rs.getString("singer"));
				ab.setCompany(rs.getString("company"));
				ab.setPrice(rs.getInt("price"));
				ab.setPub_day(String.valueOf(rs.getDate("pub_day")));
				lists.add(ab);
			}			

		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(rs != null)
					rs.close();
				if(ps != null)
					ps.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}return lists;

	}

	// case 8:
	public AlbumsBean group(String group) {
		getConnect();
		AlbumsBean ab = null;
		ArrayList<AlbumsBean> lists = new ArrayList<AlbumsBean>();
		String sql = "select company, avg(price) as avg_price "
				+ "from albums where company = ? group by company";
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, group);
			
			rs = ps.executeQuery();
			
			if(rs.next()) {
				String company = rs.getString("company");
				int avg_price = rs.getInt("avg_price"); // 별칭넣기
				
				ab = new AlbumsBean();
				ab.setCompany(company);
				ab.setPrice(avg_price);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(rs != null)
					rs.close();
				if(ps != null)
					ps.close();
				if(conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}return ab;
		
	}
}


