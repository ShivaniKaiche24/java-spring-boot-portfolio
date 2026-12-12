package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.model.Posts;
import com.service.PostServiceImpl;

@RestController
@RequestMapping("/api/posts")
public class PostController {

	@Autowired
	private PostServiceImpl postService;
	
	@PostMapping
	public Posts newBlogPost(@RequestBody Posts post) {
		return postService.addBlogPost(post);
	}
	
	@GetMapping
	public List<Posts> allPosts(){
		return postService.getAllPosts();
	}
	
	@GetMapping("/{id}")
	public Posts getPost(@PathVariable int id) {
		return postService.getPostById(id);
	}
	
	@DeleteMapping("/{id}")
	public String delPost(@PathVariable int id) {
		return postService.deletePosts(id);
	}
	
	@PutMapping("/{id}")
	public Posts updPost( @RequestBody Posts post , @PathVariable int id ) {
		return postService.updatePosts(post,id);
	}
	
}
