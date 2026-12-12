package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.model.Posts;

public interface PostRepository extends JpaRepository<Posts, Integer> {

}
