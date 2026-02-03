package com.yaksha.assessments.controller;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.yaksha.assessments.entity.BlogEntity;
import com.yaksha.assessments.exception.ResourceNotFoundException;
import com.yaksha.assessments.service.BlogService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

	@Autowired
	private BlogService blogService;

	@PostMapping
	public ResponseEntity<BlogEntity> createBlog(@Valid @RequestBody BlogEntity blogEntity) {
		
		
		BlogEntity blog = blogService.createBlog(blogEntity);

		var location = ServletUriComponentsBuilder.fromCurrentRequest() // -> /api/blogs
				.path("/{id}") // -> /api/blogs/{id}
				.buildAndExpand(blog.getId())// -> expand {id}
				.toUri();

//		return ResponseEntity.created(location).body(blog);
		return ResponseEntity.created(null).body(blog);

	}

	@GetMapping("/{id}")
	public ResponseEntity<BlogEntity> getBlogById(@PathVariable Long id){
		BlogEntity blogById = blogService.getBlogById(id);
		return ResponseEntity.ok(blogById);
	}

	@PutMapping
	public ResponseEntity<BlogEntity> updateBlog(@RequestBody BlogEntity blogEntity) {
		BlogEntity updateBlog = blogService.updateBlog(blogEntity);
		return ResponseEntity.ok(updateBlog);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Boolean> deleteBlogById(@PathVariable Long id) {
		Boolean deleteBlog = blogService.deleteBlog(id);
		return ResponseEntity.ok(deleteBlog);
	}

	@GetMapping
	public ResponseEntity<List<BlogEntity>> getAllBlogs() {
		List<BlogEntity> all = blogService.findAll();
		return ResponseEntity.ok(all);
	}
	

	 @ExceptionHandler(ResourceNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleResourceNotFound(ResourceNotFoundException ex) {
	        Map<String, Object> body = new LinkedHashMap<>();
//	        body.put("timestamp", Instant.now().toString());
//	        body.put("status", HttpStatus.NOT_FOUND.value());
//	        body.put("error", "Not Found");
	        body.put("message", ex.getMessage());
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
	    }


}
