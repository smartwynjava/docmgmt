package com.fastcode.docmgmt.application.file.dto;

import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotNull;

@Getter @Setter
public class UpdateFileInput {

  	@NotNull(message = "id Should not be null")
  	private Long id;
  	
  	private String label;
  	
  	private String name;

  	private String summary;
  	
  	private Long contentLength;
    private Long emailTemplateId;
	private Long emailVariableId;
	private boolean deleted;

}

