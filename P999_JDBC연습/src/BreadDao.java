import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class BreadDao {
	String driver = "oracle.jdbc.driver.OracleDriver";
	String url = "jdbc:oracle:thin:@localhost:1521:orcl";
	String id = "sqlid";
	String pw = "sqlpw";

	Connection conn = null;
	PreparedStatement  ps = null;
	ResultSet rs = null;

	public BreadDao() {	// 드라이
		try {
			Class.forName(driver);
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public void getConnect() { // 계정 접속
		try {
			conn = DriverManager.getConnection(url, id, pw);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}


	// case 1: 빵 정보 조회
	public ArrayList<BreadBean> getBreadAll() { 
		getConnect();
		ArrayList<BreadBean> lists = new ArrayList<BreadBean>();
		try {
			String sql = "select * from bread order by num";
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();

			while(rs.next()){

				BreadBean bb = new BreadBean();
				bb.setNum(rs.getInt("num"));
				bb.setName(rs.getString("name"));
				bb.setCalorie(rs.getInt("calorie"));
				bb.setCompany(rs.getString("company"));
				bb.setPrice( rs.getInt("price"));
				bb.setAllergy_info(rs.getString("allergy_info"));

				lists.add(bb);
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

	// case 2 : 빵 조건 조회
	public ArrayList<BreadBean> BreadChoice(String search_word, String column) {
		getConnect();
		ArrayList<BreadBean> lists = new ArrayList<BreadBean>();

		String sql = "select * from bread where LOWER("+ column +")like LOWER(?)" ;
		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, "%"+search_word+"%");


			rs = ps.executeQuery();

			while(rs.next()){
				BreadBean bb = new BreadBean();
				bb.setNum(rs.getInt("num"));
				bb.setName(rs.getString("name"));
				bb.setCalorie(rs.getInt("calorie"));
				bb.setCompany(rs.getString("company"));
				bb.setPrice( rs.getInt("price"));
				bb.setAllergy_info(rs.getString("allergy_info"));

				lists.add(bb);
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

	// case 3: 빵 정보 추가
	public void BreadBean(String name, int calorie, String company, int price, String allergy_info) {
		getConnect();

		String sql = "insert into Bread values(bread_seq.nextval, ?,?,?,?,?)";
		try {
			ps = conn.prepareStatement(sql);

			ps.setString(1, name);
			ps.setInt(2, calorie);
			ps.setString(3, company);
			ps.setInt(4, price);
			ps.setString(5, allergy_info);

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

	// case 4 : 빵 정보 수정
	public void updateBread(String column, String update_num, String update_bread) {
		getConnect();

		String sql = "update bread set " +column+"= ? where num = ?";
		try {
			ps = conn.prepareStatement(sql);

			ps.setString(1, update_bread);
			ps.setString(2, update_num);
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

	// case 5 : 빵 정보 삭제
	public void deleteBread(int delete_num) {
		getConnect();
		String sql = "delete from bread where num = ?";

		try {
			ps = conn.prepareStatement(sql);
			ps.setInt(1, delete_num);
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

	// case 6 : 빵 정렬
	public ArrayList<BreadBean> orderByBread(String column, String column2) {
		getConnect();
		ArrayList<BreadBean> lists = new ArrayList<BreadBean>();
		String sql = "select * from bread order by " + column + " " +column2;
		try {
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();

			while(rs.next()){

				BreadBean bb = new BreadBean();
				bb.setNum(rs.getInt("num"));
				bb.setName(rs.getString("name"));
				bb.setCalorie(rs.getInt("calorie"));
				bb.setCompany(rs.getString("company"));
				bb.setPrice( rs.getInt("price"));
				bb.setAllergy_info(rs.getString("allergy_info"));

				lists.add(bb);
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

	// 7. 빵 리스트
	public ArrayList<BreadBean> groupBread(String company2) {
		getConnect();
		ArrayList<BreadBean> lists = new ArrayList<BreadBean>();
		String sql = "select distinct company, name "
				+ "from bread where company= ?";

		try {
			ps = conn.prepareStatement(sql);
			ps.setString(1, company2);
			rs = ps.executeQuery();
			
			while(rs.next()){

				BreadBean bb = new BreadBean();	
				bb.setName(rs.getString("name"));;
				bb.setCompany(rs.getString("company"));

				lists.add(bb);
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

	// 8. 빵 매장별 평균가격
	public ArrayList<BreadBean> avgBread() {
		getConnect();
		ArrayList<BreadBean> lists = new ArrayList<BreadBean>();
		String sql = "select company, avg(price) as avg_price from bread"
				+ " group by company";
		
		try {
			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();
			
			while(rs.next()) {
				BreadBean bb = new BreadBean();	
				bb.setCompany(rs.getString("company"));
				bb.setPrice( rs.getInt("avg_price")); // 별칭 사용
				
				lists.add(bb);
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
	


}


