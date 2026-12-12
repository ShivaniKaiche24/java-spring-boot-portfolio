package com.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.exception_handling.ResourceNotFoundException;
import com.model.Posts;
import com.repository.PostRepository;

@Service
@Transactional
public class PostServiceImpl implements IPostService {

	@Autowired
	private PostRepository postRepo;
	
	@Override
	public Posts addBlogPost(Posts post) {
		
		return postRepo.save(post);
	}

	@Override
	public List<Posts> getAllPosts() {
		
		return postRepo.findAll();
	}

	@Override
	public Posts getPostById(int id) {
		return postRepo.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("Invalid Post id"+id));
		
		
	}

	@Override
	public String deletePosts(int id) {
		String msg = "Invalid ID !!! Deletion Unsuccessful";
		if(postRepo.existsById(id)) {
			postRepo.deleteById(id);
			return msg = "Deletion of Post Successful";
		}
		return msg;
	}

	@Override
	public Posts updatePosts(Posts post , int id) {
		Posts updatedPost = postRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Invalid Id " +post.getId()));
	updatedPost.setTitle(post.getTitle());
	updatedPost.setContent(post.getContent());
	updatedPost.setCategory(post.getCategory());
	updatedPost.setTags(post.getTags());
	updatedPost.setUpdatedAt(LocalDateTime.now());
		
		
		return postRepo.save(updatedPost);
	}

	

}
