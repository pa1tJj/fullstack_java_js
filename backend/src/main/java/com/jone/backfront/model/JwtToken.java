package com.jone.backfront.model;

import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Component
public class JwtToken {
	private String token;
	private String lastname;
}
