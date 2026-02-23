package com.xunmeng.pinduoduo.search.entity.header;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("query")
    private String c;
    @SerializedName("suggestion")
    private String d;

    public String a() {
        String str = this.d;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String b() {
        return this.c;
    }
}
