package com.Blogsphere.BlogApi;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserRepository extends BaseRepository {

	public List<User> getAllUsers() {

		List<User> usersList = new ArrayList<User>();
		String query = "SELECT * FROM users";

		try (PreparedStatement statement = connection.prepareStatement(query)) {
			try (ResultSet rs = statement.executeQuery()) {

				while (rs.next()) {
					User user = new User();
					user.setId(rs.getInt("id"));
					user.setName(rs.getString("name"));
					user.setEmail(rs.getString("email"));
					usersList.add(user);
				}
			}
		} catch (SQLException e) {
			// TODO: handle exception
			throw new RuntimeException("Error Fetching user from database.", e);
		}

		return usersList;

	}

	public User getUserById(int id) {
		String query = "SELECT * FROM users WHERE id = ?";
		User user = null;

		try (PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setInt(1, id);

			try (ResultSet rs = statement.executeQuery()) {
				if (rs.next()) {
					user = new User();
					user.setId(rs.getInt("id"));
					user.setName(rs.getString("name"));
					user.setEmail(rs.getString("email"));
				}

			}

		} catch (SQLException e) {
			// TODO: handle exception
			throw new RuntimeException("Error Fetching user from database.", e);

		}
		return user;

	}

	public void createUser(User user) {
		String query = "INSERT INTO users (name, email) VALUES (?, ?)";

		try (PreparedStatement statement = connection.prepareStatement(query)) {
			statement.setString(1, user.getName());
			statement.setString(2, user.getEmail());

			statement.executeUpdate();

		} catch (SQLException e) {
			// TODO: handle exception
			throw new RuntimeException("Error connecting to the database.", e);

		}

	}
	
	public int addFriend(int userId, int friendId) {
	    String sql = "INSERT INTO friends (user_id, friend_id) VALUES (?, ?)";
	    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
	        stmt.setInt(1, userId);
	        stmt.setInt(2, friendId);
	        return stmt.executeUpdate();
	    } catch (SQLException e) {
	        throw new RuntimeException("Error adding friend to the database.", e);
	    }
	}
	public List<User> getFriends(int userId)
	{
        List<User> friends = new ArrayList<>();
        String sql = "SELECT u.id, u.name, u.email FROM users u " +
                     "JOIN friends f ON u.id = f.friend_id WHERE f.user_id = ?";
        
        try(PreparedStatement statement = connection.prepareStatement(sql))
        {
        	statement.setInt(1, userId);
        	ResultSet rs = statement.executeQuery();
        	
        	while (rs.next()) {
				User user = new User();
				user.setId(rs.getInt("id"));
				user.setName(rs.getString("name"));
				user.setEmail(rs.getString("email"));
				friends.add(user);
				
			}
        	
        } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			throw new RuntimeException("Error getting friends from the database.", e);
		}
        return friends;
         
	}
	

	
	
	
}
