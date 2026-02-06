package com.jone.backfront.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovieRequest {
	private Integer pageNumber = 1;
	private Integer pageSize = 4;
	private String name;
	private String genre;
}
