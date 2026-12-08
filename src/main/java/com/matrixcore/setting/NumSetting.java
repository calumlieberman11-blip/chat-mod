package com.matrixcore.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class NumSetting extends Setting<Double> {
    public final double min, max, step;
    public NumSetting(String n, double d, double min, double max, double step) {
        super(n, d);
        this.min = min;
        this.max = max;
        this.step = step;
    }
    @Override public void set(Double v) {
        double c = Math.max(min, Math.min(max, v));
        if (step > 0) c = Math.round(c / step) * step;
        value = c;
    }
    public int asInt() { return (int) Math.round(value); }
    @Override public JsonElement save() { return new JsonPrimitive(value); }
    @Override public void load(JsonElement e) { set(e.getAsDouble()); }
}