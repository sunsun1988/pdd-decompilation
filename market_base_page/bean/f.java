package com.xunmeng.pinduoduo.market_base_page.bean;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    @SerializedName("out_show_text")
    private String e;
    @SerializedName("top_text")
    private String f;
    @SerializedName("unsubscribe_text")
    private String g;
    @SerializedName("trans")
    private String h;
    @SerializedName("cancel_text")
    private String i;

    public String a() {
        String str = this.e;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String b() {
        String str = this.f;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String c() {
        String str = this.g;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String d() {
        String str = this.i;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }
}
