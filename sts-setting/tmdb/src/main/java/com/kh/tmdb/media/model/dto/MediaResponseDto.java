package com.kh.tmdb.media.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MediaResponseDto {
	private Long tmdbId;
	private String mediaType;
	private String title;
	private String posterPath;
	private String releaseDate;
	private Double voteAverage;

}
