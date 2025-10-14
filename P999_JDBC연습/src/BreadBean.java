
public class BreadBean {
	private int num;
	private String name;
	private int calorie;
	private String company;
	private int price;
	private String allergy_info;
	
	public BreadBean(int num, String name, int calorie, String company, int price, String allergy_info) {
		super();
		this.num = num;
		this.name = name;
		this.calorie = calorie;
		this.company = company;
		this.price = price;
		this.allergy_info = allergy_info;
	}

	public BreadBean() {
		
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getCalorie() {
		return calorie;
	}

	public void setCalorie(int calorie) {
		this.calorie = calorie;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getAllergy_info() {
		return allergy_info;
	}

	public void setAllergy_info(String allergy_info) {
		this.allergy_info = allergy_info;
	}
	
	
}
