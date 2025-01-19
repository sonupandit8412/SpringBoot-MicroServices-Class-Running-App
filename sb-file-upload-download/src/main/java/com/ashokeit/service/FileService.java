package com.ashokeit.service;

import java.util.List;

import com.ashokeit.model.FileModal;

public interface FileService {

	public List<FileModal> getAllFile();
	
	public void saveAllFilesList(List<FileModal> fileList);
}
