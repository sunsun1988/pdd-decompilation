package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RpAssistantModuleData {
    @SerializedName("red_env_assist_module")
    private JsonElement data;
    @SerializedName("qualified")
    private boolean qualified;

    public void setData(JsonElement jsonElement) {
        this.data = jsonElement;
    }

    public void setQualified(boolean z) {
        this.qualified = z;
    }

    public JsonElement getData() {
        return this.data;
    }

    public boolean isQualified() {
        return this.qualified;
    }
}
