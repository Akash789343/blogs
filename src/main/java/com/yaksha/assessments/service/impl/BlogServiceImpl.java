package com.yaksha.assessments.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yaksha.assessments.entity.BlogEntity;
import com.yaksha.assessments.exception.ResourceNotFoundException;
import com.yaksha.assessments.repository.BlogRepository;
import com.yaksha.assessments.service.BlogService;

@Service
public class BlogServiceImpl implements BlogService {

	@Autowired
	private BlogRepository blogRepository;
	
	@Override
	public BlogEntity createBlog(BlogEntity blogEntity) {
		// TODO Auto-generated method stub
		BlogEntity save = blogRepository.save(blogEntity);
		return save;
	}

	@Override
	public BlogEntity getBlogById(Long id) {
		// TODO Auto-generated method stub
		return blogRepository.findById(id).orElseThrow( () -> new ResourceNotFoundException("Blog not Found"));
	}

	@Override
	public BlogEntity updateBlog(BlogEntity blogEntity) {
		// TODO Auto-generated method stub
		
		BlogEntity existingBlogEntity = blogRepository.findById(blogEntity.getId()).orElseThrow( () -> new ResourceNotFoundException("Blog not Found"));
		existingBlogEntity.setTitle(blogEntity.getTitle());
		existingBlogEntity.setContent(blogEntity.getContent());
//		blogRepository.save(existingBlogEntity);
		return blogRepository.save(existingBlogEntity);
	}

	@Override
	public Boolean deleteBlog(Long id) {
		// TODO Auto-generated method stub
		
		boolean existsById = blogRepository.existsById(id);
		if(!existsById) {
			throw new ResourceNotFoundException("Blog not Found");
		}
		blogRepository.deleteById(id);
		return existsById;
	}

	@Override
	public List<BlogEntity> findAll() {
		// TODO Auto-generated method stub
		return blogRepository.findAll();
	}

}
