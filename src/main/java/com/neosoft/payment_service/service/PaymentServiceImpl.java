package com.neosoft.payment_service.service;

import com.neosoft.payment_service.entity.Payment;
import com.neosoft.payment_service.model.PaymentRequest;
import com.neosoft.payment_service.model.PaymentResponse;
import com.neosoft.payment_service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    @Override
    public PaymentResponse doPayment(PaymentRequest request) {
        // Simulate a payment processing (you could call Razorpay/Stripe here)

        String referenceId = "TXN-" + System.currentTimeMillis();

        Payment payment = Payment.builder()

                .orderId(request.getOrderId())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .paymentMethod(request.getPaymentMethod())
                .status("SUCCESS")
                .referenceId(referenceId)
                               .customerId(request.getCustomer().getCustomerId())
                .customerEmail(request.getCustomer().getEmail())
                .customerMobile(request.getCustomer().getMobile())
                .build();

        paymentRepository.save(payment);

        return new PaymentResponse(
                request.getOrderId(),
                "SUCCESS",
                request.getAmount(),
                request.getCurrency(),
                request.getPaymentMethod(),
                referenceId,
                "Payment processed successfully"
        );
    }
}

