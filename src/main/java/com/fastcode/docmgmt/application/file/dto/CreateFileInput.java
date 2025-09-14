package com.fastcode.docmgmt.application.file.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter @Setter
public class CreateFileInput {

  	private String label;
  	private String name;
  	private String summary;
	private LocalDateTime created;
	private Long contentLength;
    private Long emailTemplateId;
	private Long emailVariableId;
	private boolean deleted;
  //  private String versiono;
}

