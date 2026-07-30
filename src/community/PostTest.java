package community;

import java.util.Arrays;
import java.util.Scanner;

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
		
		System.out.println(um.readById(1));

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
		
		Scanner scanner = new Scanner(System.in);
        IPostManager manager = PostManagerImpl.getPostManagerImpl();
        
        while (true) {
            System.out.println("\n===== 게시판 메뉴 =====");
            System.out.println("1. 글 등록  2. 글 조회  3. 글 삭제  0. 종료");
            System.out.print("메뉴를 선택하세요: ");
            
            int menu = scanner.nextInt();
            scanner.nextLine(); // 버퍼 비우기
            
            if (menu == 1) {
                System.out.print("ID 입력: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                
                System.out.print("제목 입력: ");
                String title = scanner.nextLine();
                
                System.out.print("내용 입력: ");
                String content = scanner.nextLine();
                
                // 직접 입력받은 값으로 Post 객체 생성해서 추가!
                Post newPost = new Post(id, title, content, "작성자", "2024-03-20", "자유", 0, null);
                manager.create(newPost);
                System.out.println(">> 글이 성공적으로 등록되었습니다!");
                
            } else if (menu == 2) {
                System.out.print("조회할 글 ID 입력: ");
                int searchId = scanner.nextInt();
                
                Post post = manager.readById(searchId);
                if (post != null) {
                    System.out.println(">> [조회 결과] 제목: " + post.getTitle() + " | 내용: " + post.getContent());
                } else {
                    System.out.println(">> 해당 ID의 글이 없습니다.");
                }
                
            } else if (menu == 3) {
                System.out.print("삭제할 글 ID 입력: ");
                int deleteId = scanner.nextInt();
                
                boolean isDeleted = manager.delete(deleteId);
                if (isDeleted) {
                    System.out.println(">> 성공적으로 삭제되었습니다.");
                } else {
                    System.out.println(">> 삭제할 글을 찾지 못했습니다.");
                }
                
            } else if (menu == 0) {
                System.out.println("프로그램을 종료합니다.");
                break;
            } else {
                System.out.println("잘못된 번호입니다. 다시 입력해 주세요.");
            }
        }
        
        scanner.close();

	}

}

	



