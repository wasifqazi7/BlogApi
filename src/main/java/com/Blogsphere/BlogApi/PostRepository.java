package com.Blogsphere.BlogApi;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class PostRepository extends BaseRepository {


	public List<Post> getAllPosts() {

		List<Post> PostList = new ArrayList<Post>();
		String query = "Select * from Posts";

		try (PreparedStatement statement = connection.prepareStatement(query)) {
			try (ResultSet rs = statement.executeQuery()) {

				while (rs.next()) {
					Post p = new Post();
					p.setId(rs.getInt("id"));
					p.setTitle(rs.getString("title"));
					p.setContent(rs.getString("content"));
					p.setUserId(rs.getInt("user_id"));
					PostList.add(p);
				}
			}
		} catch (SQLException e) {
			// TODO: handle exception
			throw new RuntimeException("Error Fetching Posts from database.", e);
		}

		return PostList;
	}

	public Post getPostById(int id) {

		String query = "SELECT * FROM Posts WHERE id = ?";
		Post p = null;

		try (PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, id);
			try (ResultSet rs = statement.executeQuery()) {

				if (rs.next()) {
					p = new Post();
					p.setId(rs.getInt("id"));
					p.setTitle(rs.getString("title"));
					p.setContent(rs.getString("content"));
					p.setUserId(rs.getInt("user_id"));
				}
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Error Fetching Post from database.", e);
		}
		return p;

	}
	

	public void createPost(Post Post) {
		String query = "INSERT INTO Posts (title, content, user_id) VALUES (?, ?, ?)";		
		try(PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setString(1, Post.getTitle());
			statement.setString(2, Post.getContent());
			statement.setInt(3, Post.getUserId());
			statement.executeUpdate();		
			
			
		} catch (SQLException e) {
			// TODO: handle exception
			throw new RuntimeException("Error connecting to the database.", e);
		}
		

	}

	public void updatePost(Post Post) {
		
		// queryBuider = UPDATE Posts SET 
		
	    StringBuilder queryBuilder = new StringBuilder("UPDATE Posts SET ");
	    List<Object> params = new ArrayList<>();
	    
	    if (Post.getTitle() != null && !Post.getTitle().trim().isEmpty()) {
	        queryBuilder.append("title = ?, ");
	     // queryBuider = UPDATE Posts SET title = ?,
	        params.add(Post.getTitle());
	    }
	    
	    if (Post.getContent() != null && !Post.getContent().trim().isEmpty()) {
	        queryBuilder.append("content = ?, ");
	        // queryBuider = "UPDATE Posts SET title = ?, content = ?, "
	        params.add(Post.getContent());
	    }
	    
	    if (params.isEmpty()) {
	        throw new IllegalArgumentException("No fields provided to update.");
	    }
	    
	    // to remove the last comma
	    queryBuilder.setLength(queryBuilder.length() - 2);
	    
	    queryBuilder.append(" WHERE id = ?");
	    params.add(Post.getId());

	    String query = queryBuilder.toString();
		 
		 try(PreparedStatement statement = connection.prepareStatement(query)){
			 
			 for (int i = 0; i < params.size(); i++) {
				    Object param = params.get(i);
				    if (param instanceof String) {
				        statement.setString(i + 1, (String) param);
				    } else if (param instanceof Integer) {
				        statement.setInt(i + 1, (Integer) param);
				    }
				}
			 statement.executeUpdate();
			 
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			 throw new RuntimeException("Error Updating Post to database.", e);
		}
		    
		    

	}

	public void deletePost(int id) {
		
		String query = "DELETE FROM Posts WHERE id = ?";
		try (PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, id);
			statement.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException("Error deleting Post from database.", e);
		}
	}
	
	public void deletePost(int uid, String title) {
		
		String query = "DELETE FROM Posts WHERE user_id = ?, title = ?";
		try (PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, uid);
			statement.setString(2, title);
			statement.executeUpdate();
		} catch (SQLException e) {
			throw new RuntimeException("Error deleting Post from database.", e);
		}
	}


	public List<Post> getPostsByUserId(int userId) {
		List<Post> PostList = new ArrayList<Post>();
		String query = "SELECT * FROM Posts WHERE user_id = ?";
		Post p = null; 
		try(PreparedStatement statement = connection.prepareStatement(query))
		{	
			statement.setInt(1, userId);
			try(ResultSet rs = statement.executeQuery())
			{
				while (rs.next()){
					p = new Post();
					p.setId(rs.getInt("id"));
					p.setTitle(rs.getString("title"));
					p.setContent(rs.getString("content"));
					p.setUserId(rs.getInt("user_id"));
					PostList.add(p);
							
					
				}
			}
		}
		catch (SQLException e) {
			// TODO: handle exception
			throw new RuntimeException("Error Fetching user from database.", e);
			
		}
		return PostList;
	}
	
	
	
	public List<Post> timeline(int userId) {
	    List<Post> Posts = new ArrayList<>();

	    String sql = "SELECT p.id, p.title, p.content, p.user_id, p.created_at, " +
	                 "u.name, u.email " +
	                 "FROM Posts p " +
	                 "JOIN users u ON p.user_id = u.id " +
	                 "JOIN ( " +
	                 "   SELECT user_id, MAX(created_at) AS latest_time " +
	                 "   FROM Posts " +
	                 "   GROUP BY user_id " +
	                 ") latest ON p.user_id = latest.user_id AND p.created_at = latest.latest_time " +
	                 "WHERE p.user_id IN (SELECT friend_id FROM friends WHERE user_id = ?) " +
	                 "ORDER BY p.created_at DESC";

	    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
	        stmt.setInt(1, userId);
	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {
	            Post p = new Post();
	            p.setId(rs.getInt("id"));
	            p.setTitle(rs.getString("title"));
	            p.setContent(rs.getString("content"));
	            p.setUserId(rs.getInt("user_id"));
	            // optionally set createdAt if you add it to your POJO

	            Posts.add(p);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return Posts;
	}

}
