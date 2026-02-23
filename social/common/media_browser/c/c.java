package com.xunmeng.pinduoduo.social.common.media_browser.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private final Map<String, Object> d;

    public static c a(int i) {
        return new c(i);
    }

    public c b(String str, Object obj) {
        l.I(this.d, str, obj);
        return this;
    }

    public c(int i) {
        this.d = new HashMap(i);
    }

    public Map<String, Object> c() {
        return this.d;
    }
}
