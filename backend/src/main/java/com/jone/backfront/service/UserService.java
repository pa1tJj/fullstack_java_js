package com.jone.backfront.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jone.backfront.authentication.impl.MyUserDetails;
import com.jone.backfront.authentication.impl.UserDetailsServiceImpl;
import com.jone.backfront.authentication.jwt.JwtUtils;
import com.jone.backfront.entity.RoleEntity;
import com.jone.backfront.entity.UserEntity;
import com.jone.backfront.model.JwtToken;
import com.jone.backfront.model.UserDTO;
import com.jone.backfront.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;
	private final ModelMapper modelMapper;
	private final JwtUtils jwtUtils;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtToken jwtToken;
	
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
		PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
		String pass = passwordEncoder.encode(userDTO.getPassword());
		userEntity.setPassword(pass);
		userRepository.save(userEntity);
	}
	
	public Boolean deleteUser(Long id) {
		if(id == null) return false;
		else {
			userRepository.deleteById(id);
			return true;
		}		
	}
	
	public JwtToken login(UserDTO userDTO) throws Exception {
		Optional<UserEntity> userEntity = userRepository.findByUsername(userDTO.getUsername());
		if(userEntity.isEmpty()) {
			throw new RuntimeException("Invalid username / password");
		}
		UserEntity user = userEntity.get();
		if(!passwordEncoder.matches(userDTO.getPassword(), user.getPassword())) {
			throw new BadCredentialsException("Wrong username or password");
		}
		UsernamePasswordAuthenticationToken userToken = new UsernamePasswordAuthenticationToken(userDTO.getUsername(), userDTO.getPassword());	
		Authentication authentication = authenticationManager.authenticate(userToken);
		List<String> roles = new ArrayList<String>();
		for(GrantedAuthority it : authentication.getAuthorities()) {
			roles.add(it.getAuthority());
		}
	    jwtToken.setToken(jwtUtils.generateToken(authentication.getName(), roles));
	    jwtToken.setLastname(userRepository.findByUsername(authentication.getName()).get().getLastname());
	    return jwtToken;
	}
} 
