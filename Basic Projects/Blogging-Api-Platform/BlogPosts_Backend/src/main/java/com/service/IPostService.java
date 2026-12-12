package com.service;

import java.util.List;

import com.model.Posts;

public interface IPostService {

	// create a new blog post
	Posts addBlogPost(Posts post);
	
	// get all posts 
	List<Posts> getAllPosts();
	
	// get post by Id 
	Posts getPostById(int id);
	
	// delete existing blog post
	String deletePosts(int id);
	
	//update posts
	Posts updatePosts(Posts post , int id);
}
