package com.java.customer_service.mapper;

import com.java.customer_service.dto.CustomerDto;
import com.java.customer_service.dto.MovieDto;
import com.java.customer_service.entity.Customer;

import java.util.List;

public class EntityDtoMapper {

    public static CustomerDto customerDto(Customer customer, List<MovieDto> movieDtos){
        return new CustomerDto(
                customer.getId(),
                customer.getName(),
                customer.getGenre(),
                movieDtos
        );
    }
}
