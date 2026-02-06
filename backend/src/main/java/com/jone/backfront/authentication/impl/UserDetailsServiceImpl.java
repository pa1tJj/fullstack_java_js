package com.jone.backfront.authentication.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jone.backfront.entity.RoleEntity;
import com.jone.backfront.entity.UserEntity;
import com.jone.backfront.repository.UserRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService{
	@Autowired
	private UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<UserEntity> optionalUser = userRepository.findByUsername(username);
		UserEntity user = optionalUser.get();
		List<GrantedAuthority> role = new ArrayList<>();
		for(RoleEntity item : user.getRoles()) {
			role.add(new SimpleGrantedAuthority("ROLE_" + item.getCode()));
		}
		return new MyUserDetails(user.getUsername(), user.getPassword(), true, true, true, true, role);
	}

}
