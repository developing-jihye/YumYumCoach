package community;

public class PostNotFoundException extends Exception {

	private String name;
	
	public PostNotFoundException(String name) {
		// 예외 발생시 콘솔에 출력될 메시지 작성
		super (name + "선택하신 글이 존재하지 않습니다 .");
		this.name = name;
	}
	
	public String getName() {
		return this.name;
}


}
