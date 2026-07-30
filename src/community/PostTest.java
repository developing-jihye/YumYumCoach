package community;

import java.util.Arrays;

public class PostTest {
	public static void main(String[] args) {
		Post post1 = new Post();
		post1.setId(1);
		post1.setTitle("단백질 보충제 추천해주세요");
		post1.setContent("운동을 시작한 지 3개월이 되었는데, 단백질 보충제를 찾고 있습니다. 추천해주실 만한 제품이 있을까요?");
		post1.setAuthor("김철수");
		post1.setDate("2024-03-20");
		post1.setCategory("질문");
		post1.setLikes(15);
		
		// System.out.println(post1);

		Post post2 = new Post(2, "식단 관리 꿀팁 공유합니다", 
				"1년 동안 식단 관리를 하면서 알게 된 꿀팁들을 공유합니다. 1. 아침 식사는 꼭 하기 2. 물을 충분히 마시기 3. 식사 전에 물 한 잔 마시기 4. 야채를 먼저 먹기", 
				"이영희", "2024-03-19", "정보", 45, null);
		
		// System.out.println(post2);
		
		Post post3 = new Post(3, "오늘의 식단 공유합니다", 
				"아침: 오트밀 + 바나나 + 그릭요거트\\n점심: 닭가슴살 샐러드 + 고구마\\n저녁: 연어 구이 + 브로콜리 + 현미밥", 
				"박지민", "2024-03-18", "식단", 30, null);
		
		// System.out.println(post3);
		
		IPostManager um = PostManagerImpl.getPostManagerImpl();

		um.create(post1);
		um.create(post2);
		um.create(post3);
		
		System.out.println(um.readById(3));
		
//		// 예외가 발생할수 있는 메소드인 searchByName은 처리가 필요.
//		try {
//			System.out.println(Arrays.toString(um.searchByName("황")));
//		} catch (Exception exception) {
//			exception.printStackTrace();
//		}
//		
//		System.out.println(Arrays.toString(um.getUsers()));
//		System.out.println(um.getAgeAvg());
//
//		System.out.println(um.equals(um2));

	}

}

	



