package com.xunmeng.pinduoduo.market_base_page.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    @SerializedName("wx_avatar")
    private String d;
    @SerializedName("wx_nickname")
    private String e;

    public String a() {
        String str = this.d;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String b() {
        String str = this.e;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public boolean c() {
        if (!TextUtils.isEmpty(this.d) && !TextUtils.isEmpty(this.e)) {
            return false;
        }
        return true;
    }
}
