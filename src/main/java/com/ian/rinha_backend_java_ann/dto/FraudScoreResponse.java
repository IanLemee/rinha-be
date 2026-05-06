package com.ian.rinha_backend_java_ann.dto;

public record FraudScoreResponse(boolean approved,
                                 double fraud_score) {
}
