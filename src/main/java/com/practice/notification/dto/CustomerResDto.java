package com.practice.notification.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CustomerResDto {

    private String name ;
    private String email ;
    private String phone ;
    private LocalDateTime createdAt ;
}
