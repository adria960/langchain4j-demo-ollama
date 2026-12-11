package com.jaca.model;

public record OrderSupportResponse(
        String orderId,
        String currentStatus,
        boolean actionRequired,
        String customerMessage
) {}