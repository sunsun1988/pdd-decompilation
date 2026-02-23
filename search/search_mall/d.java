package com.xunmeng.pinduoduo.search.search_mall;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    @SerializedName("landing_url")
    private String d;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String e;
    @SerializedName("track_data")
    private JsonElement f;

    public JsonElement a() {
        return this.f;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }
}
