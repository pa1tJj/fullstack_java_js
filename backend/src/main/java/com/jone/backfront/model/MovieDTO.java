package com.jone.backfront.model;

import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovieDTO {

	private Long id;
	private String name;
	private String duration;
	private String genre;
	private Map<Object, Object> genres ;
	private Long episodes;
}
