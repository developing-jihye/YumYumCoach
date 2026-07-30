package user;

import java.util.Scanner;

public class UserUi {

	private Scanner sc = new Scanner(System.in);

	// UserManagerImpl 객체 생성
	private IUserManager userManager = UserManagerImpl.getInstance();
	private LoginStatus loginStatus = LoginStatus.getInstance();

	public void start() {

		System.out.println("------------------");
		System.out.println("1. 회원가입");
		System.out.println("2. 로그인");
		System.out.println("3. 로그아웃");
		System.out.println("------------------");
		System.out.print("메뉴 선택 : ");

		int menu = Integer.parseInt(sc.nextLine());

		switch (menu) {
		case 1:
			createUser();
			break;

		case 2:
			login();
			break;
			
		case 3:
			logout();
			break;

		default:
			System.out.println("프로그램을 종료합니다.");
		}
	}

	// 회원가입 처리
	private void createUser() {

		System.out.print("userId : ");
		String userId = sc.nextLine();

		System.out.print("password : ");
		String password = sc.nextLine();

		System.out.print("name : ");
		String name = sc.nextLine();

		System.out.print("height : ");
		double height = Double.parseDouble(sc.nextLine());

		System.out.print("weight : ");
		double weight = Double.parseDouble(sc.nextLine());

		System.out.print("disease : ");
		String disease = sc.nextLine();

		// 회원가입한 사용자는 기본적으로 활성 회원
		boolean active = true;

		// 입력받은 값으로 User DTO 객체 생성
		User user = new User(
				userId,
				password,
				name,
				height,
				weight,
				disease,
				active
		);

		// User 객체를 Manager에 전달
		boolean result = userManager.create(user);

		System.out.println("------------------");
		if (result) {
			System.out.println("회원가입이 완료되었습니다.");
		} else {
			System.out.println("회원가입에 실패했습니다.");
		}
	}
	
	// 로그인 처리
	private void login() {

		if (loginStatus.isLoggedIn()) {
			System.out.println("이미 로그인되어 있습니다.");
			System.out.println(
					"현재 사용자: "
					+ loginStatus.getLoginUser().getName()
			);
			return;
		}

		System.out.print("userId : ");
		String userId = sc.nextLine();

		System.out.print("password : ");
		String password = sc.nextLine();

		try {
			User loginUser = userManager.login(userId, password);

			if (loginUser != null) {

				// 로그인한 사용자 정보를 LoginStatus에 저장
				loginStatus.login(loginUser);

				System.out.println(
						loginUser.getName()
						+ "님, 로그인되었습니다."
				);

			} else {
				System.out.println(
						"비밀번호가 틀렸거나 비활성 회원입니다."
				);
			}

		} catch (UserIdNotFoundException e) {
			System.out.println("존재하지 않는 사용자입니다.");
		}
	}
	
	// 로그아웃 처리
	private void logout() {

		if (!loginStatus.isLoggedIn()) {
			System.out.println("현재 로그인 상태가 아닙니다.");
			return;
		}

		String name = loginStatus.getLoginUser().getName();

		loginStatus.logout();

		System.out.println(name + "님, 로그아웃되었습니다.");
	}
}