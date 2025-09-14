package com.fastcode.docmgmt.domain.file;

import com.fastcode.docmgmt.domain.model.File;
import org.springframework.content.commons.repository.ContentStore;
import org.springframework.content.rest.StoreRestResource;

@StoreRestResource(path="file")
public interface IFileContentStore extends ContentStore<File, String> {

}

