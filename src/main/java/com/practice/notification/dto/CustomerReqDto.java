package com.practice.notification.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CustomerReqDto {

    @NotBlank(message = "name is mandatory")
    private String name ;
    @Email(message = "invalid email id")
    private String email ;
    @Size(min = 10, max = 10, message = "phone number must be 10 digits")
    private String phone ;
}
