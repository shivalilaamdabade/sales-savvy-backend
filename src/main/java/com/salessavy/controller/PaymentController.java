package com.salessavy.controller;

import com.salessavy.dto.ApiResponse;
import com.salessavy.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/create-order")
    public ResponseEntity<ApiResponse<Map<String, Object>>> createOrder(@RequestBody Map<String, Object> request) {
        try {
            double amount = Double.parseDouble(request.get("amount").toString());
            String currency = request.getOrDefault("currency", "INR").toString();
            String receipt = request.getOrDefault("receipt", "order_" + System.currentTimeMillis()).toString();

            JSONObject razorpayOrder = paymentService.createOrder(amount, currency, receipt);

            Map<String, Object> response = new HashMap<>();
            response.put("orderId", razorpayOrder.get("id"));
            response.put("amount", razorpayOrder.get("amount"));
            response.put("currency", razorpayOrder.get("currency"));
            response.put("keyId", request.getOrDefault("keyId", ""));

            return ResponseEntity.ok(ApiResponse.success("Payment order created", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to create payment order: " + e.getMessage()));
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<ApiResponse<Map<String, Object>>> verifyPayment(@RequestBody Map<String, String> paymentData) {
        boolean verified = paymentService.verifyPayment(paymentData);
        Map<String, Object> response = new HashMap<>();
        response.put("verified", verified);

        if (verified) {
            return ResponseEntity.ok(ApiResponse.success("Payment verified", response));
        } else {
            return ResponseEntity.badRequest().body(ApiResponse.error("Payment verification failed"));
        }
    }
}
