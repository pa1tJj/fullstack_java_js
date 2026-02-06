package com.jone.backfront.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO {
	private Long id;
	private String fullname;
	private String email;
	private String image;
	private String username;
	private String password;
}
