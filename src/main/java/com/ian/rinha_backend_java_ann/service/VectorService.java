package com.ian.rinha_backend_java_ann.service;

import com.ian.rinha_backend_java_ann.config.APIConstants;
import com.ian.rinha_backend_java_ann.dto.TransactionPayload;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalTime;
import java.time.ZoneId;

import static com.ian.rinha_backend_java_ann.config.APIConstants.*;

@Service
public class VectorService {


    public double[] createVector(TransactionPayload payload) {
        double[] vector = new double[14];
        vector[0] = limit(payload.transaction().amount() / MAX_AMOUNT);
        vector[1] = limit(payload.transaction().installments() / MAX_INSTALLMENTS);
        vector[2] = limit(payload.transaction().amount() / payload.customer().avg_amount() / AMOUNT_VS_AVG_RATIO);
        int hour = payload.transaction().requested_at().atZone(ZoneId.systemDefault()).getHour();
        int day = payload.transaction().requested_at().atZone(ZoneId.systemDefault()).getDayOfWeek().getValue();
        vector[3] = limit((double) hour / 23);
        vector[4] = limit((double) day / 7);
        vector[5] = (payload.last_transaction() != null) ? limit(Duration.between(payload.last_transaction().timestamp().atZone(ZoneId.systemDefault()).toLocalTime(), LocalTime.now()).toMinutes() / MAX_MINUTES) : -1;
        vector[6] = (payload.last_transaction() != null) ? limit(payload.last_transaction().km_from_current() / MAX_KM) : -1;
        vector[7] = limit(payload.terminal().km_from_home() / MAX_KM);
        vector[8] = limit(((double) payload.customer().tx_count_24h() / MAX_TX_COUNT_24H));
        vector[9] = (payload.terminal().is_online()) ? 1 : 0;
        vector[10] = (payload.terminal().card_present()) ? 1 : 0;
        vector[11] = (payload.customer().known_merchants().contains(payload.merchant().id())) ? 0 : 1;

        vector[12] = MCC_RISK_SCORE.getOrDefault(payload.merchant().mcc(), 0.5);
        vector[13] = limit(payload.merchant().avg_amount() / MAX_MERCHANT_AVG_AMOUNT);

        return vector;
    }

    private double limit(double n) {
        if (n > 1) return 1;
        if (n < 0) return 0;

        return n;
    }

}
