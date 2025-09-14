package com.Blogsphere.BlogApi;

import java.sql.SQLException;
import java.util.List;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("Posts")
public class PostResource {

	public PostRepository pRepo;

	public PostResource() {

		this.pRepo = new PostRepository();
	}

	@GET
	@Path("getAllPosts")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getAllPosts() throws SQLException {

		try {

			List<Post> PostList = pRepo.getAllPosts();
			return Response.ok(PostList).build();

		} catch (Exception e) {
			e.printStackTrace();
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Unexpected error: " + e.getMessage())
					.build();
		}
	}

	@GET
	@Path("{id}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getPostById(@PathParam("id") int id) throws SQLException {
		try {

			Post p = pRepo.getPostById(id);
			if (p != null) {
				return Response.ok(p).build();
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
	@Path("addPost")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)

	public Response addPost(Post Post) throws SQLException {
	    try {
	        pRepo.createPost(Post);
	        return Response.status(Response.Status.CREATED).entity(Post).build();
	    } catch (Exception e){
	        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
	                       .entity("Unexpected error: " + e.getMessage())
	                       .build();
	    }
	}
	
	@GET
	@Path("user/{id}")
	@Produces(MediaType.APPLICATION_JSON)
	
	public Response getPostsByUserId(@PathParam("id") int id) throws SQLException {
		
		try {
			
			List<Post> PostByUser =  pRepo.getPostsByUserId(id);
			return Response.ok(PostByUser).build();
					
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Database error: " + e.getMessage()).build();
			}
	}
	
	
	@POST
	@Path("update")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	public Response updatePost(Post Post) throws SQLException {
		
		try {
			pRepo.updatePost(Post);
			return Response.status(Response.Status.CREATED).entity(Post).build();
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Database error: " + e.getMessage()).build();
		}
	}
	
	@DELETE
	@Path("delete/{id}")

	public Response deletePost(@PathParam("id") int id) throws SQLException {
		
		try {
			pRepo.deletePost(id);
			return Response.ok(Response.Status.OK).build();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Database error: " + e.getMessage()).build();
			
		}
		
	}
	
	@GET
	@Path("/timeline/{uid}")
	@Consumes(MediaType.APPLICATION_JSON)
	public Response timeline(@PathParam("uid") int userId)
	{
		try {
			List<Post> PostList = pRepo.timeline(userId);
			return Response.ok(PostList).build();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Database error: " + e.getMessage()).build();
			
		}
	}
	
	
	

}
