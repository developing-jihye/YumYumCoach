package community;

import java.util.ArrayList;
import java.util.List;

public class PostManagerImpl implements IPostManager {
	
	private List<Post> postList = new ArrayList<>();
	
	private PostManagerImpl() {} 
	private static PostManagerImpl um = new PostManagerImpl();

	public static PostManagerImpl getPostManagerImpl() {
		return um;
	}
	@Override
	public boolean create(Post post) {
		// TODO Auto-generated method stub
		
		return postList.add(post);
	}

	@Override
	public Post readById(int id) {
		for(int i = 0; i < postList.size(); i++) {
			Post post = postList.get(i);
			if(post.getId() == id) {
				return post;
			}
		}
		return null;
	}

	@Override
	public boolean update(Post post) {
		for(int j = 0; j < postList.size(); j++) {
			Post id = postList.get(j);
			if(post.getId() == id.getId()) {
				postList.set(j, post);
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean delete(int id) {
		for(int k = 0; k < postList.size(); k++) {
			Post post = postList.get(k);
			if(post.getId() == id) {
				postList.remove(k);
				return true;
			}
		}
		return false;
	}

}
