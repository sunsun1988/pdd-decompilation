package com.xunmeng.pinduoduo.web.prerender.config;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private static c d;
    @SerializedName("monica")
    private String c;

    public static c a() {
        if (d == null) {
            synchronized (c.class) {
                if (d == null) {
                    String y = com.xunmeng.pinduoduo.apollo.a.l().y("pre_render.unity_monica_control", com.pushsdk.a.d);
                    if (TextUtils.isEmpty(y)) {
                        d = new c();
                    } else {
                        d = (c) new Gson().fromJson(y, (Class<Object>) c.class);
                    }
                }
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000761A\u0005\u0007%s", "0", d);
        return d;
    }

    public String toString() {
        return "PreRenderUnityMonicaConfig{monica='" + this.c + "'}";
    }

    private c() {
    }

    public String b() {
        return this.c;
    }
}
