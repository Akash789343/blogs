package com.yaksha.assessments.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class BlogDTO {

	private Long id;
	
	@NotNull(message = "Blog title should not be null")
	@Size(min = 3, max = 100, message = "Blog title should be min 3 and max 100 characters." )
	private String title;
	
	@NotNull(message = "Blog content should not be null")
	@Size(min = 3, max = 200, message = "Blog content should be min 3 and max 200 characters." )
	private String content;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}
	
}
