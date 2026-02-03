package com.yaksha.assessments.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yaksha.assessments.entity.BlogEntity;

public interface BlogRepository extends JpaRepository<BlogEntity, Long> {

	
}
