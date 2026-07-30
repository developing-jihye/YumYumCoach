package user;

public class LoginStatus {

	// 싱글턴
	// LoginStatus 객체를 하나만 생성
	private static final LoginStatus instance = new LoginStatus();
	// 외부에서 객체를 만들지 못하게 막음
	private LoginStatus() {
	}
	// 하나뿐인 LoginStatus 객체 반환
	public static LoginStatus getInstance() {
		return instance;
	}

	// 현재 로그인한 사용자
	private User loginUser;

	// 로그인 정보 저장
	public void login(User user) {
		this.loginUser = user;
	}

	// 로그아웃
	public void logout() {
		this.loginUser = null;
	}

	// 로그인 여부 확인
	public boolean isLoggedIn() {
		return loginUser != null;
	}

	// 현재 로그인한 사용자 반환
	public User getLoginUser() {
		return loginUser;
	}
}