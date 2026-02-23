package com.xunmeng.pinduoduo.resident_notification.view_parser;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PaintElement {
    @SerializedName("attributes")
    private JsonElement params;
    @SerializedName("name")
    private String type;

    public void setParams(JsonElement jsonElement) {
        this.params = jsonElement;
    }

    public JsonElement getParams() {
        return this.params;
    }

    public String getType() {
        return this.type;
    }
}
