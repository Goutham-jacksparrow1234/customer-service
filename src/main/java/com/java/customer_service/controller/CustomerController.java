package com.java.customer_service.controller;

import com.java.customer_service.dto.CustomerDto;
import com.java.customer_service.dto.GenreUpdateRequest;
import com.java.customer_service.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerDto> getCustomer(@PathVariable Integer id){
        CustomerDto customerDto= customerService.getCustomer(id);
        return  ResponseEntity.ok(customerDto);
    }

    @PatchMapping("/{id}/genre")
    public String updateGenre(@PathVariable Integer id, @RequestBody GenreUpdateRequest genreUpdateRequest){
        customerService.updateCustomerGenre(id,genreUpdateRequest);
        return "Genre updated successfully";
    }
}
