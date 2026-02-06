package com.jone.backfront.model;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Component
public class MovieRender {
	private List<MovieResponse> movieResponses;
	private int totalPage;
	private Map<Object, Object> genres;
}
