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
        ReferenceData data = DataInitializer.data;
        int totalVectors = data.getLabels().length;

        float[] q = new float[14];
        for (int i = 0; i < 14; i++) {
            q[i] = (float) vector[i];
        }

        float[] bestDistances = {Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE};
        boolean[] bestLabels = new boolean[5];

        for (int i = 0; i < totalVectors; i++) {
            float res = 0;
            int offset = i * 14;

            float d0 = q[0] - data.getShorts()[offset]; res += d0 * d0;
            float d1 = q[1] - data.getShorts()[offset + 1]; res += d1 * d1;
            float d2 = q[2] - data.getShorts()[offset + 2]; res += d2 * d2;
            float d3 = q[3] - data.getShorts()[offset + 3]; res += d3 * d3;
            float d4 = q[4] - data.getShorts()[offset + 4]; res += d4 * d4;
            float d5 = q[5] - data.getShorts()[offset + 5]; res += d5 * d5;
            float d6 = q[6] - data.getShorts()[offset + 6]; res += d6 * d6;
            float d7 = q[7] - data.getShorts()[offset + 7]; res += d7 * d7;
            float d8 = q[8] - data.getShorts()[offset + 8]; res += d8 * d8;
            float d9 = q[9] - data.getShorts()[offset + 9]; res += d9 * d9;
            float d10 = q[10] - data.getShorts()[offset + 10]; res += d10 * d10;
            float d11 = q[11] - data.getShorts()[offset + 11]; res += d11 * d11;
            float d12 = q[12] - data.getShorts()[offset + 12]; res += d12 * d12;
            float d13 = q[13] - data.getShorts()[offset + 13]; res += d13 * d13;

            if (res < bestDistances[4]) {
                int insertPos = 4;

                while (insertPos > 0 && res < bestDistances[insertPos - 1]) {
                    insertPos--;
                }

                for (int j = 4; j > insertPos; j--) {
                    bestDistances[j] = bestDistances[j - 1];
                    bestLabels[j] = bestLabels[j - 1];
                }

                bestDistances[insertPos] = res;
                bestLabels[insertPos] = data.getLabels()[i];
            }
        }

        int count = 0;
        for (int i = 0; i < 5; i++) {
            if (bestLabels[i]) {
                count++;
            }
        }

        double score = count / 5.0;
        boolean approved = score < THRESHOLD;

        return new FraudScoreResponse(approved, score);
    }

}