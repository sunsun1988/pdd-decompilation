package com.xunmeng.pinduoduo.pay_core.common;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final int f18894a;
    public final Map<String, String> b = new HashMap();

    public static b f(int i) {
        return new b(i);
    }

    public b d(String str) {
        return c("order_sn", str);
    }

    public String e(String str) {
        return (String) l.h(this.b, str);
    }

    private b(int i) {
        this.f18894a = i;
    }

    public b c(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            l.I(this.b, str, str2);
        }
        return this;
    }
}
