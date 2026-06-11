package com.salessavy.service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.Utils;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaymentService {

    @Value("${razorpay.key-id}")
    private String keyId;

    @Value("${razorpay.key-secret}")
    private String keySecret;

    private RazorpayClient razorpayClient;

    @PostConstruct
    public void init() {
        try {
            razorpayClient = new RazorpayClient(keyId, keySecret);
        } catch (Exception e) {
            // Razorpay client init may fail if keys are not configured
        }
    }

    public JSONObject createOrder(double amount, String currency, String receipt) throws Exception {
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", (int)(amount * 100)); // amount in paise
        orderRequest.put("currency", currency);
        orderRequest.put("receipt", receipt);

        Order order = razorpayClient.orders.create(orderRequest);
        return new JSONObject(order.toString());
    }

    public boolean verifyPayment(Map<String, String> paymentData) {
        try {
            String secret = keySecret;
            JSONObject options = new JSONObject();
            options.put("razorpay_order_id", paymentData.get("razorpay_order_id"));
            options.put("razorpay_payment_id", paymentData.get("razorpay_payment_id"));
            options.put("razorpay_signature", paymentData.get("razorpay_signature"));

            return Utils.verifyPaymentSignature(options, secret);
        } catch (Exception e) {
            return false;
        }
    }
}
