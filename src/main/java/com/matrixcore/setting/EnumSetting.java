package com.matrixcore.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class EnumSetting<E extends Enum<E>> extends Setting<E> {
    private final E[] all;
    public EnumSetting(String n, E d) { super(n, d); all = d.getDeclaringClass().getEnumConstants(); }
    public void cycle() { value = all[(value.ordinal() + 1) % all.length]; }
    @Override public JsonElement save() { return new JsonPrimitive(value.name()); }
    @Override public void load(JsonElement e) {
        for (E c : all) if (c.name().equals(e.getAsString())) { value = c; return; }
    }
}