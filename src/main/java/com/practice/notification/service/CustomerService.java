package com.practice.notification.service;

import com.practice.notification.dto.CustomerReqDto;
import com.practice.notification.dto.CustomerResDto;
import com.practice.notification.entity.Customer;
import com.practice.notification.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository ;
    private final ModelMapper modelMapper ;

    public CustomerResDto createCustomer(CustomerReqDto customerReqDto)
    {
        Customer customer = modelMapper.map(customerReqDto, Customer.class);
        Customer save = customerRepository.save(customer);
        return modelMapper.map(save,CustomerResDto.class) ;
    }
}
