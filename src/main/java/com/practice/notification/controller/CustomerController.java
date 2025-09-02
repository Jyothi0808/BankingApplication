package com.practice.notification.controller;

import com.practice.notification.dto.CustomerReqDto;
import com.practice.notification.dto.CustomerResDto;
import com.practice.notification.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CustomerController {

    private final CustomerService customerService ;

    @PostMapping("/customers")
    public ResponseEntity<CustomerResDto> createCustomer(@Valid @RequestBody CustomerReqDto customerReqDto)
    {
        CustomerResDto customer = customerService.createCustomer(customerReqDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(customer) ;

    }
}
