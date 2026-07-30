package user;

import java.util.ArrayList;
import java.util.List;

public class UserManagerImpl implements IUserManager {
	
	private List<User> userList = new ArrayList<>();
	private final int MAX_SIZE = 100;

	// 싱글턴 
	// 클래스 내부에서 객체 하나 직접 만든다.
	private static final UserManagerImpl instance = new UserManagerImpl();
	// 기본 생성자 private으로 막는다.
	private UserManagerImpl() {}
	// 외부에서 사용할 수 있는 메서드 제공
	public static UserManagerImpl getInstance() {
		return instance;
	}
	
	// 사용자 등록
	@Override
	public boolean create(User user) {
		if (userList.size() < MAX_SIZE) {
			userList.add(user);
			return true;
		} else {
			System.out.println("수용 가능 사용자 수를 초과하였습니다.");
			return false;
		}
	}

	// 본인 정보 조회
	@Override
	public User searchByUserId(String userId) throws UserIdNotFoundException {
		for (int i = 0; i < userList.size(); i++) {
			if (userList.get(i).getUserId().equals(userId)) {
				return userList.get(i);
			}
		}
		throw new UserIdNotFoundException(userId);
	}

	// 본인 정보 수정
	@Override
	public User update(String userId, User user) throws UserIdNotFoundException{
		for (int i = 0; i < userList.size(); i++) {
			if (userList.get(i).getUserId().equals(userId)) {
				userList.set(i, user);
				return userList.get(i);
			}
		}
		throw new UserIdNotFoundException(userId);
	}

	// 사용자 탈퇴
	@Override
	public boolean delete(String userId) throws UserIdNotFoundException{
		for (int i = 0; i < userList.size(); i++) {
			if (userList.get(i).getUserId().equals(userId)) {
				userList.remove(i);
				return true;
			}
		}
		throw new UserIdNotFoundException(userId);
	}
	
	
	@Override
	public User login(String userId, String password) throws UserIdNotFoundException {
		
		// 기존 회원 조회 기능 재사용
		User user = searchByUserId(userId);

		// 비밀번호가 일치하고 활성 회원이면 로그인 성공
		if (user.getPassword().equals(password) && user.isActive()) {
			return user;
		}
		throw new UserIdNotFoundException(userId);
	}

	
}
