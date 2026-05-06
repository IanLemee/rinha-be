package com.ian.rinha_backend_java_ann.dto;

public record Merchant(
        String id,
        String mcc,
        double avg_amount
) {}
