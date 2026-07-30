package user;

public class User {
	// 인스턴스 변수
	private String userId; // 사용자 아이디
	private String password; // 비밀번호
	private String name; // 사용자 이름
	private double height; // 사용자 키
	private double weight; // 사용자 몸무게
	private String disease; // 기저질환
	private boolean active; // 활성 회원 여부

	// 기본 생성자
	public User() {
	}

	// 전체 생성자
	public User(String userId, String password, String name, double height, double weight, String disease,
			boolean active) {
		super();
		this.userId = userId;
		this.password = password;
		this.name = name;
		this.height = height;
		this.weight = weight;
		this.disease = disease;
		this.active = active;
	}

	// getter setter
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	// toString
	@Override
	public String toString() {
		return "User [userId=" + userId + ", password=" + password + ", name=" + name + ", height=" + height
				+ ", weight=" + weight + ", disease=" + disease + ", active=" + active + "]";
	}
}
