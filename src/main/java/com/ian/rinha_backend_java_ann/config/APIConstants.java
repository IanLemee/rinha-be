package com.ian.rinha_backend_java_ann.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class APIConstants {

    public static final double MAX_AMOUNT = 10000.0;
    public static final double MAX_INSTALLMENTS = 12.0;
    public static final double AMOUNT_VS_AVG_RATIO = 10.0;
    public static final double MAX_MINUTES = 1440.0;
    public static final double MAX_KM = 1000.0;
    public static final int MAX_TX_COUNT_24H = 20;
    public static final double MAX_MERCHANT_AVG_AMOUNT = 10000.0;
    public static final double THRESHOLD = 0.6;
    public static final int SIZE = 3_000_000;



    public static Map<String, Double> MCC_RISK_SCORE;

    public APIConstants(@Qualifier("mccRisk") Map<String, Double> mccRiskScore) {
        MCC_RISK_SCORE = mccRiskScore;
    }
}
