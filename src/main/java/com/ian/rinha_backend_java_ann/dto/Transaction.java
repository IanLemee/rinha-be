package com.ian.rinha_backend_java_ann.dto;

import java.time.Instant;

public record Transaction(
        double amount,
        int installments,
        Instant requested_at
) { }
