package com.xunmeng.pinduoduo.secure;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    final String f20549a;
    final String b;
    final String c;
    final long d;
    final int e;
    final int f = 10;
    final String g;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f20550a;
        String b;
        String c;
        long d;
        int e;
        String f;

        public a j(Object obj) {
            if (obj instanceof String) {
                this.d = com.xunmeng.pinduoduo.aop_defensor.h.d((String) obj);
            } else if (obj instanceof Long) {
                this.d = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) obj);
            } else {
                throw new IllegalArgumentException("arg is Illegal");
            }
            return this;
        }

        public a l(String str) throws UnsupportedEncodingException {
            this.f = com.xunmeng.pinduoduo.aop_defensor.r.d(str, "UTF-8");
            return this;
        }

        public i m() {
            return new i(this);
        }

        public a g(String str) {
            this.f20550a = str;
            return this;
        }

        public a h(String str) {
            this.b = str;
            return this;
        }

        public a i(String str) {
            this.c = str;
            return this;
        }

        public a k(int i) {
            this.e = i;
            return this;
        }
    }

    public static int i(Map<String, Object> map) {
        Object h;
        if (map != null && map.containsKey("code") && (h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "code")) != null) {
            return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) h);
        }
        return -1;
    }

    public static String j(Map<String, Object> map, String str) {
        Object h;
        if (map != null && map.containsKey(str) && (h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, str)) != null) {
            return (String) h;
        }
        return com.pushsdk.a.d;
    }

    public Map<String, Object> h() {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, com.xunmeng.pinduoduo.app_album.album.adapter.f.j, 10);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ud", this.f20549a);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pd", this.b);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sr", this.c);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "st", Long.valueOf(this.d));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sc", Integer.valueOf(this.e));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "info", this.g);
        return hashMap;
    }

    public i(a aVar) {
        this.f20549a = aVar.f20550a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.g = aVar.f;
    }
}
