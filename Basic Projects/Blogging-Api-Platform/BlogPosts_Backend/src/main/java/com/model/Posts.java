package com.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table (name = "posts")
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
public class Posts {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id ;
	
	@Column(length=60)
	private String title;
	@Column(length=60)
	private String content;
	@Column(length=40)
	private String category;
	
	private Tag tags;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
	public Posts(Integer id , String title,String content,String category, Tag tags,LocalDateTime createdAt ) {
		this.id=id;
		this.title=title;
		this.content=content;
		this.category=category;
		this.tags=tags;
		this.createdAt=createdAt.now();
		
		
	}
	
}
