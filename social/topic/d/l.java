package com.xunmeng.pinduoduo.social.topic.d;

import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public String f22570a;
    private final Map<String, String> f = new HashMap();

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final l f22571a = new l();
    }

    public void c(String str, String str2) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, str, str2);
    }

    public String d(String str) {
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, str);
    }

    public void e(String str) {
        this.f.remove(str);
    }

    public static l b() {
        return a.f22571a;
    }
}
