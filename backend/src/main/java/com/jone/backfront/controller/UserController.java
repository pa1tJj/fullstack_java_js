package com.jone.backfront.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jone.backfront.model.UserDTO;
import com.jone.backfront.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService;
	
	@GetMapping("/api/users")
	public List<UserDTO> getUsers() {
		return userService.getUsers();
	}
	
	@PostMapping("/api/users/{id}")
	private UserDTO getEdit(@PathVariable Long id) {
		return userService.getUserById(id);
	}
	
	@PatchMapping("/api/users/edit")
	private ResponseEntity<?> updateUser(@RequestBody UserDTO userDTO) {
		userService.addOrUpdate(userDTO);
		if(userDTO.getId() == null) {
			return ResponseEntity.ok(Map.of("message", "thêm thành công"));
		} else {
			return ResponseEntity.ok(Map.of("message", "cập nhật thành công"));
		}
	}
	
	@DeleteMapping("/api/users/{userId}")
	public ResponseEntity<Map<String, String>> getDeleteUser(@PathVariable Long userId) {
		userService.deleteUser(userId);
		if(userService.deleteUser(userId)) {
		    return ResponseEntity.ok(Map.of("message", "xóa thành công"));
		} else {
			return ResponseEntity.ok(Map.of("message", "xóa thành công")); 
		}		
	}
}
