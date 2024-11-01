package com.theassay.wealthmax.advisorapp.service;

import com.theassay.wealthmax.advisorapp.constants.FileErrors;
import com.theassay.wealthmax.exception.FileSaveException;
import com.theassay.wealthmax.advisorapp.in.FileDetails;
import com.theassay.wealthmax.advisorapp.enity.FileModel;
import com.theassay.wealthmax.advisorapp.repository.FileRepo;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.theassay.wealthmax.advisorapp.enity.FileModel;
import com.theassay.wealthmax.advisorapp.in.FileDetails;
import com.theassay.wealthmax.advisorapp.repository.FileRepo;
import com.theassay.wealthmax.exception.FileSaveException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class FileService {

	@Autowired
	FileRepo fileRepo;

	public FileModel saveFile(MultipartFile file, FileDetails userJson) {

		String filename = StringUtils.cleanPath(file.getOriginalFilename());
		String extension = StringUtils.getFilenameExtension(filename);

		try {

			if (filename.contains("...")) {
				throw new FileSaveException(FileErrors.INVALID_FILE + filename);
			}

			FileModel model = new FileModel();
			model.setFileName(filename);
			model.setFileDesc(userJson.getFileDesc());
			model.setCategory(userJson.getCategory());
			model.setSub_category1(userJson.getSub_category1());
			model.setSub_category2(userJson.getSub_category2());
			model.setContentType(file.getContentType());
			model.setFileData(file.getBytes());
			model.setExtension(extension);
			model.setDeleted(false);
			return fileRepo.save(model);

		} catch (Exception e) {

			throw new FileSaveException(FileErrors.FILE_NOT_STORED, e);
		}
	}

	public FileModel getFile(String fileName) {
		FileModel model = fileRepo.findByFileName(fileName);
		String encodedString = Base64.getEncoder().encodeToString(model.getFileData());
		model.setFileBase64Data(encodedString);
		return model;
	}
	
	public FileModel updateFile(MultipartFile file,FileDetails userJson) {

		String filename = StringUtils.cleanPath(file.getOriginalFilename());
		String extension = StringUtils.getFilenameExtension(filename);

		try {

			if (filename.contains("...")) {
				throw new FileSaveException(FileErrors.INVALID_FILE + filename);
			}

			FileModel existing = fileRepo.findByFileName(userJson.getFileName());
			FileModel newObj = new FileModel();
			newObj.setId(existing.getId());
			newObj.setFileName(filename);
			newObj.setFileDesc(userJson.getFileDesc());
			newObj.setCategory(userJson.getCategory());
			newObj.setSub_category1(userJson.getSub_category1());
			newObj.setSub_category2(userJson.getSub_category2());
			newObj.setContentType(file.getContentType());
			newObj.setFileData(file.getBytes());
			newObj.setExtension(extension);
			newObj.setDeleted(false);
			copyNonNullProperties(newObj, existing);
			return fileRepo.save(existing);

		} catch (Exception e) {

			throw new FileSaveException(FileErrors.FILE_NOT_STORED, e);
		}
	}

	public FileModel deleteFile(String filename) {

		try {

			if (filename.contains("...")) {
				throw new FileSaveException(FileErrors.INVALID_FILE + filename);
			}

			FileModel model = fileRepo.findByFileName(filename);
			model.setDeleted(true);

			return fileRepo.save(model);

		} catch (Exception e) {

			throw new FileSaveException(FileErrors.FILE_NOT_STORED, e);
		}
	}
	
	public FileDetails getJson(String fileJson, MultipartFile file) {
		FileDetails fileDetails = new FileDetails();
		try {
			ObjectMapper objectMapper = new ObjectMapper();
			fileDetails = objectMapper.readValue(fileJson, FileDetails.class);
		} catch (IOException err) {
			System.out.printf("Error", err.toString());
		}		
		return fileDetails;
	}
	
	public static void copyNonNullProperties(Object src, Object target) {
	    BeanUtils.copyProperties(src, target, getNullPropertyNames(src));
	}

	public static String[] getNullPropertyNames (Object source) {
	    final BeanWrapper src = new BeanWrapperImpl(source);
	    java.beans.PropertyDescriptor[] pds = src.getPropertyDescriptors();

	    Set<String> emptyNames = new HashSet<String>();
	    for(java.beans.PropertyDescriptor pd : pds) {
	        Object srcValue = src.getPropertyValue(pd.getName());
	        if (srcValue == null) emptyNames.add(pd.getName());
	    }
	    String[] result = new String[emptyNames.size()];
	    return emptyNames.toArray(result);
	}
	
	public List<FileModel> getListOfFiles(){
        return fileRepo.findAll();
    }
}
