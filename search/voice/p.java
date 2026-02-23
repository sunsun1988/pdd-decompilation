package com.xunmeng.pinduoduo.search.voice;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p {
    @SerializedName("asrText")
    private String d;
    @SerializedName("voice_error_msg")
    private String e;
    @SerializedName("voice_search_extra")
    private JsonElement f;

    public String a() {
        return this.d;
    }

    public String b() {
        return this.e;
    }

    public JsonElement c() {
        return this.f;
    }
}
