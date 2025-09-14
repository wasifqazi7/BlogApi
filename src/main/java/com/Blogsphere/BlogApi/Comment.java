package com.Blogsphere.BlogApi;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Comment {
    private int id;
    private String content;
    private int userId; // Corresponds to user_id
    private int postId; // Corresponds to post_id
    // Constructors, Getters, and Setters
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getPostId() {
		return postId;
	}
	public void setPostId(int postId) {
		this.postId = postId;
	}
    
    
}