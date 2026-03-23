package com.java.customer_service.configuration;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class ServiceClientConfiguration {

    private static final Logger log= LoggerFactory.getLogger(ServiceClientConfiguration.class);

    @Bean
    public RestClient restClient(@Value("${movie.service.url}") String baseUrl){

        return RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }
}
