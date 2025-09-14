package com.Blogsphere.BlogApi;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

	public UserRepository uRepo;

	public UserResource() {

		this.uRepo = new UserRepository();
	}

	@GET
	@Path("allUsers")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getAllUsers() throws SQLException {
		try {
			List<User> usersAll = uRepo.getAllUsers();
			return Response.ok(usersAll).build();
		} catch (Exception e) {
			e.printStackTrace();
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Unexpected error: " + e.getMessage())
					.build();
		}
	}

	@GET
	@Path("{id}")
	@Produces(MediaType.APPLICATION_JSON)

	public Response getUserById(@PathParam("id") int id) throws SQLException {

		try {

			User user = uRepo.getUserById(id);
			if (user != null) {
				return Response.ok(user).build();
			} else {
				return Response.status(Response.Status.NOT_FOUND).build();
			}

		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Database error: " + e.getMessage())
					.build();
		}
	}

	@POST
	@Path("addUser")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response addUser(User user) throws SQLException {
		try {
			uRepo.createUser(user);
			return Response.status(Response.Status.CREATED).entity(user).build();

		} catch (Exception e) {

			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Unexpected error: " + e.getMessage())
					.build();
		}
	}

	@GET
	@Path("/{id}/friends")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getFriends(@PathParam("id") int id) {
		try {
			List<User> friends = uRepo.getFriends(id);
			return Response.ok(friends).build();
		} catch (Exception e) {
			return Response.serverError().entity(e.getMessage()).build();
		}
	}
	
	@POST
	@Path("/addFriend/{id}/{friendId}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response addFriend(@PathParam("id") int userId, 
	                          @PathParam("friendId") int friendId) {
	    try {
	        int result = uRepo.addFriend(userId, friendId);
	        if (result > 0) {
	            return Response.ok("{\"message\":\"Friend added successfully\"}").build();
	        } else {
	            return Response.status(Response.Status.BAD_REQUEST)
	                           .entity("{\"error\":\"Failed to add friend\"}")
	                           .build();
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
	                       .entity("{\"error\":\"" + e.getMessage() + "\"}")
	                       .build();
	    }
	}
	
	

	
	

	
	
}
