package com.ecommerce.service;

import com.ecommerce.exception.PaymentFailedException;
import com.ecommerce.model.entity.Order;
import com.ecommerce.model.enums.OrderStatus;
import com.ecommerce.model.entity.Payment;
import com.ecommerce.model.enums.PaymentStatus;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public Payment processPayment(Long orderId, String method) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new PaymentFailedException("Order is not in pending status");
        }

        Payment payment = Payment.builder()
                .order(order)
                .amount(order.getTotalAmount())
                .method(method)
                .status(PaymentStatus.COMPLETED)
                .transactionId("TRX-" + UUID.randomUUID())
                .build();

        order.setStatus(OrderStatus.PROCESSING);
        orderRepository.save(order);
        
        return paymentRepository.save(payment);
    }
}
