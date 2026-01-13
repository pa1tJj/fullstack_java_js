package com.jone.backfront.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.catalina.User;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.jone.backfront.entity.UserEntity;
import com.jone.backfront.model.UserDTO;
import com.jone.backfront.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;
	private final ModelMapper modelMapper;

	public List<UserDTO> getUsers() {
		List<UserDTO> result = new ArrayList<UserDTO>();
		List<UserEntity> userEntities = userRepository.findAll();
		for(UserEntity item : userEntities) {
			UserDTO userDTO = modelMapper.map(item, UserDTO.class);
			userDTO.setFullname(item.getFirstname() + " " + item.getLastname());
			result.add(userDTO);
		}
		return result;
	}
	
	public UserDTO getUserById(Long id) {
		Optional<UserEntity> userEntity = userRepository.findById(id);
		UserDTO userDTO = modelMapper.map(userEntity, UserDTO.class);
		userDTO.setFullname(userEntity.get().getFirstname() + " " + userEntity.get().getLastname());
		return userDTO;
	}
	
	public void addOrUpdate(UserDTO userDTO) {
		UserEntity userEntity = modelMapper.map(userDTO, UserEntity.class);
		int check = 0;
		String firstName = null;
		String lastName = null;
		for(int i = 0; i < userDTO.getFullname().length(); i++) {
			if(userDTO.getFullname().charAt(i) != ' ') {
				check ++;
			}else {
				break;
			}
		}
		firstName = userDTO.getFullname().substring(0, check);
		lastName = userDTO.getFullname().substring(check).trim();
		userEntity.setFirstname(firstName);
		userEntity.setLastname(lastName);
		userRepository.save(userEntity);
	}
	
	public Boolean deleteUser(Long id) {
		if(id == null) return false;
		else {
			userRepository.deleteById(id);
			return true;
		}		
	}
} 
