package community;

public interface IPostManager {
    boolean create(Post post);
    Post readById(int id);
    boolean update(Post post);
    boolean delete(int id);
}
