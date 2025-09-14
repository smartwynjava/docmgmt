package com.fastcode.docmgmt.application.file;

import com.fastcode.docmgmt.application.file.dto.*;
import com.fastcode.docmgmt.domain.model.File;
import com.fastcode.docmgmt.application.file.dto.*;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IFileMapper {

   File createFileInputToFile(CreateFileInput fileDto);

   CreateFileOutput fileToCreateFileOutput(File entity);

    File updateFileInputToFile(UpdateFileInput fileDto);

   	UpdateFileOutput fileToUpdateFileOutput(File entity);

   	FindFileByIdOutput fileToFindFileByIdOutput(File entity);

}

