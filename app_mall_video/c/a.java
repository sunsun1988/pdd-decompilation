package com.xunmeng.pinduoduo.app_mall_video.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static a c;
    private Map<String, Boolean> d = new HashMap();

    public static a a() {
        if (c == null) {
            c = new a();
        }
        return c;
    }

    public void b(String str) {
        if (this.d.containsKey(str)) {
            return;
        }
        l.I(this.d, str, true);
    }
}
