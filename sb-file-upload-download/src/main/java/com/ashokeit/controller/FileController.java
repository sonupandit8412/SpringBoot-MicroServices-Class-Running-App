package com.ashokeit.controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.tomcat.util.file.ConfigurationSource.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ashokeit.model.FileModal;
import com.ashokeit.repository.FileRepository;
import com.ashokeit.service.FileServiceImplementation;

@Controller
public class FileController {

	@Autowired
	private FileServiceImplementation fileServiceImplementation;
	
	@Autowired
	private FileRepository  fileRepository;
	
	@GetMapping("/")
	public String getData() {
		return "file";
	}
	
	@PostMapping("/upload")
	public String uploadMultipartFile(@RequestParam("files") MultipartFile[] files,Model model,RedirectAttributes redirectAttributes) {
		
		List<FileModal> fileList=new ArrayList<>();
		int count=1;
		
		try {
			for(MultipartFile file:files) {
				String fileContentType = file.getContentType();
				String sourceFileContent=new String(file.getBytes(),StandardCharsets.UTF_8);
				String fileName = file.getOriginalFilename();
				FileModal fileModal=new FileModal(fileName,sourceFileContent,fileContentType);
			
				//add file into file list
				fileList.add(fileModal);
				//System.out.println(fileList);
				count++;
				
			}
			
			//saving all file items into data base
			fileServiceImplementation.saveAllFilesList(fileList);
			

			//model.addAttribute("count",count);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		redirectAttributes.addAttribute("msg", "Value inserted sucessfully..!!");
		//model.addAttribute("allFiles", fileServiceImplementation.getAllFile());
		//System.out.println(fileServiceImplementation.getAllFile());
		return "redirect:/files";
	}
	
	
	@GetMapping("/delete/{id}")
	//@ResponseBody
	public String delete(@PathVariable("id")Long id,RedirectAttributes redirectAttributes) {
		System.out.println("ID: "+id);
		fileServiceImplementation.deleteFile(id);
		redirectAttributes.addAttribute("msg", "Id number "+id+" file deleted sucessfully..!!");
		return "redirect:/files";
		
	}
	
	@GetMapping("/files")
	public String getAllRecord(Model model) {
		
		List<FileModal> allFiles = fileServiceImplementation.getAllFile();
		System.out.println();
		model.addAttribute("allFiles", allFiles);
		return "fileList";
		
	}
/*	
	@GetMapping("/download/{fileId}")
	public void downloadFile(@PathVariable Long fileId, HttpServletResponse response) throws IOException {
	    Optional<FileModal> fileEntityOptional = fileRepository.findById(fileId);

	    if (fileEntityOptional.isPresent()) {
	        FileModal fileEntity = fileEntityOptional.get();
	        String encodedFileContent = fileEntity.getContent(); // Assuming this is the Base64-encoded content

	        try {
	            // Decode the Base64 content
	            byte[] decoded = Base64.getDecoder().decode(encodedFileContent);

	            String fileName = fileEntity.getFileName();

	            // Set the response headers for download
	            response.setContentType("application/octet-stream");
	            response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

	            try (InputStream is = new ByteArrayInputStream(decoded);
	                 OutputStream os = response.getOutputStream()) {
	                // Copy the file content from the input stream to the response output stream
	                byte[] buffer = new byte[1024];
	                int bytesRead;
	                while ((bytesRead = is.read(buffer)) != -1) {
	                    os.write(buffer, 0, bytesRead);
	                }
	            }
	        } catch (IllegalArgumentException e) {
	            // Handle the Base64 decoding exception
	            e.printStackTrace();
	            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	        }
	    } else {
	        // Handle the case where the file is not found
	        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
	    }
	}

*/

	
//	@GetMapping("/download/{fileId}")
//	public void downloadFile(@PathVariable Long fileId, HttpServletResponse response) throws IOException {
//	    Optional<FileModal> fileEntityOptional = fileRepository.findById(fileId);
//
//	    if (fileEntityOptional.isPresent()) {
//	        FileModal fileEntity = fileEntityOptional.get();
//	        String encodedFileContent = fileEntity.getContent(); // Assuming this is the Base64-encoded content
////System.err.println(encodedFileContent);
//	        
//	        
//	        System.out.println("FilePath: " + fileEntity.getFileName());
//
//
//            byte[] input_file =  fileEntity.getContent().getBytes();
//            byte[] encodedBytes = Base64.getEncoder().encode(input_file);
//
//
//            String pdfInBase64 = new String(encodedBytes);
//
//
//            System.out.println("BASE 64 : " + pdfInBase64.toString());
//                byte[] decoded = Base64.getDecoder().decode(encodedBytes);
//                String tempDir = System.getProperty("java.io.tmpdir");
//                String fileName = fileEntity.getFileName();
//                File tempFile = new File(tempDir, fileName);
//
//
//               // fileEntity.transferTo(tempFile);
//                System.out.println("Filename: " + fileName);
//
//
//                response.setContentType("application/octet-stream");
//                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
//
//
//                // Read the file from the temporary location and write it to the response output
//                // stream
//                String tempDir1 = System.getProperty("java.io.tmpdir");
//                File file = new File(tempDir1, fileName);                
//                FileInputStream fis = new FileInputStream(file);
//                ServletOutputStream fos = response.getOutputStream();
//                System.out.println("File Downloded SucessFully");
//                fis.readAllBytes();
//                fos.write(decoded);
//                fos.flush();
//                fos.close();
//
//
//                file.delete();
//	       
//	    }
//	}
	
	
	
	
	 @GetMapping("/download/{fileId}")
	    public ResponseEntity<ByteArrayResource> downloadFile(@PathVariable Long fileId) throws IOException {
	        Optional<FileModal> fileEntityOptional = fileRepository.findById(fileId);

	        if (fileEntityOptional.isPresent()) {
	            FileModal fileEntity = fileEntityOptional.get();

	            // Convert the content (stored as a String) to bytes
	            byte[] contentBytes = fileEntity.getContent().getBytes();
	            
	            ByteArrayResource resource = new ByteArrayResource(contentBytes);
	            
	            
	            return ResponseEntity.ok()
	                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + fileEntity.getFileName())
	                .contentType(MediaType.APPLICATION_OCTET_STREAM)
	                .contentLength(contentBytes.length)
	                .body(resource);
	        } else {
	            // Handle file not found
	            return ResponseEntity.notFound().build();
	        }
	    }
}
