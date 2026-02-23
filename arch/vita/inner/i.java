package com.xunmeng.pinduoduo.arch.vita.inner;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    private static final Map<String, j> b = new ConcurrentHashMap();

    public static synchronized boolean a(String str) {
        synchronized (i.class) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Map<String, j> map = b;
            if (map.containsKey(str)) {
                return false;
            }
            j jVar = (j) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
            if (jVar == null) {
                return false;
            }
            return jVar.a();
        }
    }
}
