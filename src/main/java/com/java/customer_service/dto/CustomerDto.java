package com.java.customer_service.dto;

import com.java.customer_service.domain.Genre;

import java.util.List;

public record CustomerDto(Integer id,
                          String name,
                          Genre genre,
                          List<MovieDto> recommendedMovies) {
}
