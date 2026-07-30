package community;

import java.util.ArrayList;

public class Post {
	
	private int id;
	private String title;
	private String content;
	private String author;
	private String date;
	private String category;
	private int likes;
	private ArrayList<Comment> comments;
	
	public Post () {}
	

	public Post(int id, String title, String content, String author, String date, String category, int likes,
			ArrayList<Comment> comments) {
		super();
		this.id = id;
		this.title = title;
		this.content = content;
		this.author = author;
		this.date = date;
		this.category = category;
		this.likes = likes;
		this.comments = comments;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getContent() {
		return content;
	}


	public void setContent(String content) {
		this.content = content;
	}


	public String getAuthor() {
		return author;
	}


	public void setAuthor(String author) {
		this.author = author;
	}


	public String getDate() {
		return date;
	}


	public void setDate(String date) {
		this.date = date;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public int getLikes() {
		return likes;
	}


	public void setLikes(int likes) {
		this.likes = likes;
	}


	public ArrayList<Comment> getComments() {
		return comments;
	}


	public void setComments(ArrayList<Comment> comments) {
		this.comments = comments;
	}


	@Override
	public String toString() {
		return "Post [author=" + author + ", category=" + category + ", comments=" + comments + ", content=" + content
				+ ", date=" + date + ", id=" + id + ", likes=" + likes + ", title=" + title + "]";
	}


}
