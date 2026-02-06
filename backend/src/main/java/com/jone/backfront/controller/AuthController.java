package com.jone.backfront.controller;

import org.apache.catalina.core.ApplicationContext;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jone.backfront.entity.UserEntity;
import com.jone.backfront.model.JwtToken;
import com.jone.backfront.model.UserDTO;
import com.jone.backfront.repository.UserRepository;
import com.jone.backfront.service.UserService;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/web")
@RequiredArgsConstructor
public class AuthController {
	private final UserService userService;

	@PostMapping("/login")
	public ResponseEntity<Object> getLogin(@RequestBody UserDTO userDTO, HttpServletResponse response) {
		try {
			JwtToken token = userService.login(userDTO);
			return ResponseEntity.ok(token);
		} catch (Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	@PostMapping("/signup")
	public ResponseEntity<?> getSignup(@RequestBody UserDTO userDTO) {
		userService.addOrUpdate(userDTO);
		return ResponseEntity.ok("successfully!!!");
	}
	
	@GetMapping("/logout")
	public ResponseEntity<String> getLogout() {
		SecurityContextHolder.getContext().setAuthentication(null);
		return ResponseEntity.ok("logout successfully");
	}
}
