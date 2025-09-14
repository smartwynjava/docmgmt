package com.fastcode.docmgmt.application.file.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter @Setter
public class CreateFileOutput {

    private Long ancestorId;
    private Long ancestralRootId;
    private String contentId;
    private LocalDateTime created;
    private Long id;
    private String label;
    private String lockOwner;
    private String mimeType;
    private String name;
    private Long successorId;
    private String summary;
    private Long contentLength;
    private Long emailTemplateId;
	private Long emailVariableId;
	private boolean deleted;
    

}

