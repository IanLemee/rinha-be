package com.ian.rinha_backend_java_ann.service;

import com.ian.rinha_backend_java_ann.config.DataInitializer;
import com.ian.rinha_backend_java_ann.dto.FraudScoreResponse;
import com.ian.rinha_backend_java_ann.dto.ReferenceScore;
import com.ian.rinha_backend_java_ann.dto.TransactionPayload;
import com.ian.rinha_backend_java_ann.model.ReferenceData;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.PriorityQueue;

import static com.ian.rinha_backend_java_ann.config.APIConstants.SIZE;
import static com.ian.rinha_backend_java_ann.config.APIConstants.THRESHOLD;

@Service
public class SearchService {

    private final DataInitializer dataInitializer;
    private final VectorService vectorService;


    public SearchService(DataInitializer dataInitializer, VectorService vectorService) {
        this.dataInitializer = dataInitializer;
        this.vectorService = vectorService;
    }

    public FraudScoreResponse teste(TransactionPayload payload) {
        double[] vector = vectorService.createVector(payload);
        PriorityQueue<ReferenceScore> mxHeap = new PriorityQueue<>(Collections.reverseOrder());
        ReferenceData data = DataInitializer.data;
        for (int i = 0; i < SIZE; i++) {
            float res = 0;
            int offset = i * 14;
            
            float d0 = (float) (vector[0] - (data.getShorts()[offset] * 1_000));
            res += d0 * d0;
            float d1 = (float) (vector[1] - (data.getShorts()[offset + 1] * 1_000));
            res += d1 * d1;
            float d2 = (float) (vector[2] - (data.getShorts()[offset + 2] * 1_000));
            res += d2 * d2;
            float d3 = (float) (vector[3] - (data.getShorts()[offset + 3] * 1_000));
            res += d3 * d3;
            float d4 = (float) (vector[4] - (data.getShorts()[offset + 4] * 1_000));
            res += d4 * d4;
            float d5 = (float) (vector[5] - (data.getShorts()[offset + 5] * 1_000));
            res += d5 * d5;
            float d6 = (float) (vector[6] - (data.getShorts()[offset + 6] * 1_000));
            res += d6 * d6;
            float d7 = (float) (vector[7] - (data.getShorts()[offset + 7] * 1_000));
            res += d7 * d7;
            float d8 = (float) (vector[8] - (data.getShorts()[offset + 8] * 1_000));
            res += d8 * d8;
            float d9 = (float) (vector[9] - (data.getShorts()[offset + 9] * 1_000));
            res += d9 * d9;
            float d10 = (float) (vector[10] - (data.getShorts()[offset + 10] * 1_000));
            res += d10 * d10;
            float d11 = (float) (vector[11] - (data.getShorts()[offset + 11] * 1_000));
            res += d11 * d11;
            float d12 = (float) (vector[12] - (data.getShorts()[offset + 12] * 1_000));
            res += d12 * d12;
            float d13 = (float) (vector[13] - (data.getShorts()[offset + 13] * 1_000));
            res += d13 * d13;

            mxHeap.add(new ReferenceScore(data.getLabels()[i], res));
            if (mxHeap.size() > 5) {
                mxHeap.poll();
            }
        }

        int count = 0;
        while(!mxHeap.isEmpty()) {
            if (mxHeap.poll().isFraud()) count++;
        }

        double score = count / 5.0;
        boolean approved = score < THRESHOLD;

        return new FraudScoreResponse(approved, score);
    }

}