package com.jone.backfront.model;

import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovieResponse {

	private Long id;
	private String name;
	private String duration;
	private Map<Object, Object> genres;
	private String genre;
	private Long episodes;
	private String imageUrl;
}
