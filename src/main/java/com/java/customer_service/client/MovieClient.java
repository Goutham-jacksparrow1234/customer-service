package com.java.customer_service.client;

import com.java.customer_service.domain.Genre;
import com.java.customer_service.dto.MovieDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class MovieClient {

    private static final Logger log=  LoggerFactory.getLogger(MovieClient.class);

    private final RestClient client;

    public MovieClient(RestClient client){
        this.client=client;
    }

    public List<MovieDto> getMovies(Genre genre){
        //log.info("genre: {}",String.valueOf(genre));
        return this.client.get()
                .uri("/api/movies/{genre}",genre)
                .retrieve()
                .body(new ParameterizedTypeReference<List<MovieDto>>() {
                });
    }

}
