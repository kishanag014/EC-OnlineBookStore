package com.nareshit.serviceImpl;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nareshit.entity.FilesEntity;
import com.nareshit.entity.UserRegister;
import com.nareshit.exception.UserNotFoundException;
import com.nareshit.model.UserRequest;
import com.nareshit.model.UserRequestDto;
import com.nareshit.repository.FileRepo;
import com.nareshit.repository.UserRegisterRepo;
import com.nareshit.service.UserRegisterService;

@Service
public class UserRegisterServiceImpl implements UserRegisterService {

    private final FileRepo fileRepo;

	@Autowired
	private UserRegisterRepo userRegisterRepo;

    UserRegisterServiceImpl(FileRepo fileRepo) {
        this.fileRepo = fileRepo;
    }
	
	@Override
	public UserRegister insertUserRegister(UserRequestDto userRequestDto) {
		UserRegister user = new UserRegister();
		try {
			user.setFirstName(userRequestDto.getFirstName());
			user.setLastName(userRequestDto.getLastName());
			user.setEmail(userRequestDto.getLastName());
			user.setPassword(Base64.getEncoder().encodeToString(userRequestDto.getPassword().getBytes()));
			user.setContactId(userRequestDto.getContactId());
			userRegisterRepo.save(user);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return user;
	}

	@Override
	public UserRequest getUserRegisterDetails(Long id) {
	
		UserRegister userRegister =userRegisterRepo.findById(id)
				.orElseThrow(()-> new UserNotFoundException("User not found for id: " + id));
	
				
		return new UserRequest(userRegister.getFirstName(), userRegister.getLastName());
	}

	@Override
	public UserRegister checkUserDetails(UserRequestDto userRequestDto) {
		UserRegister findbyEmail = userRegisterRepo.findByEmail(userRequestDto.getEmail());
		if(findbyEmail!=null) {
			String decode = new String(Base64.getDecoder().decode(findbyEmail.getPassword()));
			if(decode.equals(userRequestDto.getPassword())) {
				return findbyEmail;
			}
		}
		return findbyEmail;
		
//		return Optional.ofNullable(userRegisterRepo.findByEmail(userRequestDto.getEmail()))
//	       .filter(user -> new String(Base64.getDecoder().decode(user.getPassword()))
//	       .equals(userRequestDto.getPassword()))
//        .orElse(null); 

		
	}

	@Override
	@Cacheable(value="getAllUsers")
	public List<UserRegister> getAllUsers() {
		System.err.println("Fetching data from db...");
		return userRegisterRepo.findAll();
	}

	@Override
	public UserRegister uploadMultiUserRegister(UserRequestDto userRequestDto, MultipartFile[] files) {
		UserRegister user = new UserRegister();
		try {
			user.setFirstName(userRequestDto.getFirstName());
			user.setLastName(userRequestDto.getLastName());
			user.setEmail(userRequestDto.getEmail());
			
			user.setPassword(Base64.getEncoder().encodeToString(userRequestDto.getPassword().getBytes()));
			user.setContactId(userRequestDto.getContactId());
			userRegisterRepo.save(user);
			if(files!=null && files.length>0) {
				for(MultipartFile multipartFile: files) {
					FilesEntity fss = new FilesEntity();
					fss.setFileName(multipartFile.getOriginalFilename());
					fss.setFileType(multipartFile.getContentType());
					fss.setData(multipartFile.getBytes());
					fileRepo.save(fss);
				}
			}
			
		}catch(Exception  e) {
			e.printStackTrace();
		}
		return user;
	}

}
