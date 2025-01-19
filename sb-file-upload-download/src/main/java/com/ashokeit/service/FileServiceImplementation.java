package com.ashokeit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokeit.model.FileModal;
import com.ashokeit.repository.FileRepository;
@Service
public class FileServiceImplementation implements FileService{

	@Autowired
	private FileRepository fileRepository;
	
	@Override
	public List<FileModal> getAllFile() {
		// TODO Auto-generated method stub
		return fileRepository.findAll();
	}

	@Override
	public void saveAllFilesList(List<FileModal> fileList) {
		// TODO Auto-generated method stub
		for(FileModal fileModal:fileList) 
             fileRepository.save(fileModal);
	}

	public void deleteFile(Long id) {
		
		fileRepository.deleteById(id);
	}
}
