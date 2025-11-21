package com.neosoft.payment_service.model;
import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    private Long customerId;
    private String email;
    private String mobile;
}