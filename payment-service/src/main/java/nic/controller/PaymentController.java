package nic.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import nic.dto.PaymentRequest;
import nic.dto.PaymentResponse;
import nic.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> processPayment(@RequestBody PaymentRequest paymentRequestDTO) {
        return ResponseEntity.ok(paymentService.processPayment(paymentRequestDTO));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<PaymentResponse> getPaymentDetails(@PathVariable String orderId) {
        return ResponseEntity.ok(paymentService.getPaymentByOrderId(orderId));
    }
}
