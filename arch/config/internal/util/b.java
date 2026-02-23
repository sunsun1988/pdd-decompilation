package com.xunmeng.pinduoduo.arch.config.internal.util;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b<V> {
    private Map<String, V> d = new ConcurrentHashMap();

    public static <V> b<V> a(String str, V v) {
        return new b<>(str, v);
    }

    public b<V> b(String str, V v) {
        if (str != null && v != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.d, str, v);
        }
        return this;
    }

    private b(String str, V v) {
        if (!TextUtils.isEmpty(str) && v != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.d, str, v);
        }
    }

    public Map<String, V> c() {
        return this.d;
    }
}
