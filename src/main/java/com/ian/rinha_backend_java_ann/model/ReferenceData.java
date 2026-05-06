package com.ian.rinha_backend_java_ann.model;

public class ReferenceData {
    private short[] shorts;
    private boolean[] labels;

    public ReferenceData(short[] shorts, boolean[] labels) {
        this.shorts = shorts;
        this.labels = labels;
    }

    public short[] getShorts() {
        return shorts;
    }

    public boolean[] getLabels() {
        return labels;
    }
}
