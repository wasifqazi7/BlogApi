package com.Blogsphere.BlogApi;


import java.util.List;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("comments")
public class CommentResource {
		
	private CommentRepository commentRepository;
	
	public CommentResource (){
		
		commentRepository = new CommentRepository();
	}
	
	@GET
	@Path("getCbyP/{id}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getCommentsByPostId(@PathParam("id") int id)
	{
		
		try {
			List<Comment> comments = commentRepository.getCommentsByPostId(id);
			return Response.ok(comments).build();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Unexpected error: " + e.getMessage()).build();
		}
		
	}
	
	@GET
	@Path("getCbyU/{id}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getCommentsByUserId(@PathParam("id") int id)
	{
		try {
			List<Comment> comments = commentRepository.getCommentsByUserId(id);
			return Response.ok(comments).build();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Unexpected error: " + e.getMessage()).build();
		}
	}
	
	@GET
	@Path("{id}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getCommentsById(@PathParam("id") int id)
	{
		try {
            Comment comment = commentRepository.getCommentById(id);
            return Response.ok(comment).build();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Unexpected error: " + e.getMessage()).build();
		}
	}
	
	
	@POST
	@Path("addComment")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	public Response addComment(Comment comment){
		
		try {
		commentRepository.createComment(comment);
		return Response.status(Response.Status.OK).build();
		}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Database Error: " + e.getMessage()).build();
		}
	}
	
	
	@POST
	@Path("updateComment")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	public Response updateComment(Comment comment)
	{
		
		try {
			commentRepository.updateComment(comment);
			return Response.status(Response.Status.CREATED).build();

			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace(); // <-- check the console logs
	        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
	                       .entity("Database Error: " + e.getMessage()).build();
		}
		
	}
	
	@DELETE
	@Path("deleteComment/{id}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response deleteComment(@PathParam("id") int id) {
	    try {
	        commentRepository.deleteComment(id);
	        return Response.noContent().build(); // 204 No Content
	    } catch (Exception e) {
	        e.printStackTrace();
	        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
	                       .entity("Database Error: " + e.getMessage())
	                       .build();
	    }
	}

	
	
	
	
}
