package com.salessavy.service;

import com.salessavy.enums.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    @Async
    public void sendOrderConfirmation(String to, String name, Long orderId, double totalAmount) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("Sales Savvy - Order Confirmation #" + orderId);
            message.setText(String.format(
                    "Dear %s,\n\nThank you for your order!\n\nOrder ID: #%d\nTotal Amount: $%.2f\nStatus: Pending\n\nWe'll notify you when your order status changes.\n\nBest regards,\nSales Savvy Team",
                    name, orderId, totalAmount
            ));
            mailSender.send(message);
            log.info("Order confirmation email sent to: {}", to);
        } catch (Exception e) {
            log.error("Failed to send order confirmation email to {}: {}", to, e.getMessage());
        }
    }

    @Async
    public void sendOrderStatusUpdate(String to, String name, Long orderId, OrderStatus status) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("Sales Savvy - Order #" + orderId + " Status Update");
            message.setText(String.format(
                    "Dear %s,\n\nYour order #%d status has been updated to: %s\n\nThank you for shopping with us!\n\nBest regards,\nSales Savvy Team",
                    name, orderId, status.name()
            ));
            mailSender.send(message);
            log.info("Order status update email sent to: {}", to);
        } catch (Exception e) {
            log.error("Failed to send order status email to {}: {}", to, e.getMessage());
        }
    }

    @Async
    public void sendPasswordResetEmail(String to, String name, String resetLink, String token) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("Sales Savvy - Password Reset");
            message.setText(String.format(
                    "Dear %s,\n\nWe received a request to reset your password.\n\n" +
                    "Reset link: %s\n\nOr use this token: %s\n\n" +
                    "This link expires in 1 hour.\n\nIf you didn't request this, ignore this email.\n\n" +
                    "Best regards,\nSales Savvy Team",
                    name, resetLink, token
            ));
            mailSender.send(message);
            log.info("Password reset email sent to: {}", to);
        } catch (Exception e) {
            log.warn("Password reset email failed for {} (dev mode - token: {}): {}", to, token, e.getMessage());
        }
    }
}
