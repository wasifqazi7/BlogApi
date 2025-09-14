package com.Blogsphere.BlogApi;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CommentRepository extends BaseRepository {

	public List<Comment> getCommentsByPostId(int postId) {
		List<Comment> commentList = new ArrayList<>();
		String query = "SELECT * FROM comments WHERE post_id = ?";
		
		try(PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, postId);
			try(ResultSet rs = statement.executeQuery()) {
				while (rs.next()){
					Comment c = new Comment();
					c.setId(rs.getInt("id"));
					c.setContent(rs.getString("content"));
					c.setUserId(rs.getInt("user_id"));
					c.setPostId(rs.getInt("post_id"));
					commentList.add(c);	
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error fetching comments from database.", e);	
		}	
		return commentList;
	}
	
	public List<Comment> getCommentsByUserId(int userId) {
		List<Comment> commentList = new ArrayList<>();
		String query = "SELECT * FROM comments WHERE user_id = ?";
		
		try(PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, userId);
			try(ResultSet rs = statement.executeQuery()) {
				while (rs.next()){
					Comment c = new Comment();
					c.setId(rs.getInt("id"));
					c.setContent(rs.getString("content"));
					c.setUserId(rs.getInt("user_id"));
					c.setPostId(rs.getInt("post_id"));
					commentList.add(c);	
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error fetching comments from database.", e);	
		}	
		return commentList;
	}
	
	public Comment getCommentById(int id) {
		String query = "SELECT * FROM comments WHERE id = ?";
		Comment c = null;
		
		try(PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, id);
			
			try(ResultSet rs = statement.executeQuery()) {
				if(rs.next()){
					c = new Comment();
					c.setId(rs.getInt("id"));
					c.setContent(rs.getString("content"));
					c.setUserId(rs.getInt("user_id"));
					c.setPostId(rs.getInt("post_id"));
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error fetching comment from database.", e);	
		}	
		return c;
	}
	
	public void createComment(Comment comment) {
		String query = "INSERT INTO comments (content, user_id, post_id) VALUES (?, ?, ?)";
		
		try(PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setString(1, comment.getContent());
			statement.setInt(2, comment.getUserId());
			statement.setInt(3, comment.getPostId());
			statement.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException("Error creating comment in the database.", e);
		}
	}
	
	public void updateComment(Comment comment) {
		String sql = "UPDATE comments SET content = ? WHERE id = ?";
		
		try (PreparedStatement ps = connection.prepareStatement(sql)) {
			ps.setString(1, comment.getContent());
			ps.setInt(2, comment.getId());
			
			int rowsUpdated = ps.executeUpdate();
			if (rowsUpdated == 0) {
				throw new RuntimeException("No comment found with id=" + comment.getId());
			}
		} catch (SQLException e) {
			throw new RuntimeException("Error updating comment in the database.", e);
		}
	}
	
	public void deleteComment(int id) {
		String query = "DELETE FROM comments WHERE id = ?";
		
		try(PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, id);
			int rowsAffected = statement.executeUpdate();
			if (rowsAffected == 0) {
	            throw new RuntimeException("No comment found with id=" + id);
	        }
		} catch (SQLException e) {
			throw new RuntimeException("Error deleting comment from database.", e);
		}
	}
}