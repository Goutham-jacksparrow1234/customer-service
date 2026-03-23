package com.java.customer_service.service;

import com.java.customer_service.client.MovieClient;
import com.java.customer_service.dto.CustomerDto;
import com.java.customer_service.dto.GenreUpdateRequest;
import com.java.customer_service.dto.MovieDto;
import com.java.customer_service.entity.Customer;
import com.java.customer_service.exceptions.CustomerNotFoundException;
import com.java.customer_service.mapper.EntityDtoMapper;
import com.java.customer_service.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final MovieClient movieClient;
    private final CustomerRepository customerRepository;

    public CustomerService(MovieClient movieClient, CustomerRepository customerRepository) {
        this.movieClient = movieClient;
        this.customerRepository = customerRepository;
    }

    public CustomerDto getCustomer(Integer id){
        Customer customer= customerRepository.findById(id).orElseThrow(()->new CustomerNotFoundException(id));
        List<MovieDto> movie=this.movieClient.getMovies(customer.getGenre());
        return EntityDtoMapper.customerDto(customer,movie);
    }

    public void updateCustomerGenre(Integer id, GenreUpdateRequest request){
        Customer customer= customerRepository.findById(id)
                .orElseThrow(()->new CustomerNotFoundException(id));
        customer.setGenre(request.genre());
        customerRepository.save(customer);
    }
}
