package user;

public class UserIdNotFoundException extends Exception {
	
	private String name;
	
	public UserIdNotFoundException(String name) {
		super(name + "해당 이름을 가진 사용자가 없습니다.");
		this.name = name;
	}
	
	public String getName() {
		return this.name;
	}
}
