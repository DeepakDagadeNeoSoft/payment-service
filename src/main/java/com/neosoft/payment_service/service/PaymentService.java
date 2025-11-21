package com.neosoft.payment_service.service;

import com.neosoft.payment_service.model.PaymentRequest;
import com.neosoft.payment_service.model.PaymentResponse;

public interface PaymentService {
    PaymentResponse doPayment(PaymentRequest request);
}