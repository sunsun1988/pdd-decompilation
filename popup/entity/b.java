package com.xunmeng.pinduoduo.popup.entity;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private String e;
    private Map<String, Long> f = new ConcurrentHashMap();

    public void a(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074sf\u0005\u0007%s\u0005\u0007%s", "0", this.e, str);
        if (!TextUtils.isEmpty(str)) {
            l.I(this.f, str, 0L);
        }
    }

    public void b(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074sx\u0005\u0007%s\u0005\u0007%s", "0", this.e, str);
        if (!TextUtils.isEmpty(str) && this.f.containsKey(str)) {
            l.I(this.f, str, Long.valueOf(System.currentTimeMillis() / 1000));
        }
    }

    public void d() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074t0\u0005\u0007%s", "0", this.e);
        this.f.clear();
    }

    public b(String str) {
        this.e = str;
    }

    public Map<String, Long> c() {
        return this.f;
    }
}
