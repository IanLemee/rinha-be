package com.ian.rinha_backend_java_ann.config;

import com.google.gson.stream.JsonReader;
import com.ian.rinha_backend_java_ann.model.ReferenceData;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;

import static com.ian.rinha_backend_java_ann.config.APIConstants.SIZE;
import static org.apache.logging.log4j.util.LoaderUtil.getClassLoader;

@Configuration
public class DataInitializer {
    private static final String MCC_RISK_FILE = "mcc_risk.json";
    private static final String REFERENCES_FILE = "references.json";
    public static ReferenceData data;

    @Bean(name = "mccRisk")
    public Map<String, Double> processMccRisk() {
        InputStream ins = getClass().getClassLoader().getResourceAsStream(MCC_RISK_FILE);
        return new ObjectMapper().readValue(ins, new tools.jackson.core.type.TypeReference<Map<String, Double>>() {
        });
    }

    @PostConstruct
    public static void processReferences() {
        try {
             data = initReferenceData();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    private static ReferenceData initReferenceData() throws IOException {
        int dim = 14;
        short[] vectors = new short[SIZE * dim];
        boolean[] labels = new boolean[SIZE];
        int idx = 0;

        try (InputStream ins = getClassLoader().getResourceAsStream(REFERENCES_FILE)) {
            try (JsonReader reader = new JsonReader(new InputStreamReader(ins))) {
                reader.beginArray();
                while (reader.hasNext()) {

                    reader.beginObject();
                    while (reader.hasNext()) {
                        String name = reader.nextName();

                        if (name.equals("vector")) {
                            reader.beginArray();
                            int v = idx * dim;
                            while (reader.hasNext()) {
                                vectors[v++] = (short) (reader.nextDouble() * 10_000);
                            }
                            reader.endArray();
                        } else {
                            labels[idx] = reader.nextString().equals("fraud");
                        }
                    }
                    idx++;
                    reader.endObject();
                }
                reader.endArray();
            }
        }
        return new ReferenceData(vectors, labels);
    }
}
