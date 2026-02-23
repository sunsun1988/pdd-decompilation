package com.xunmeng.pinduoduo.secure;

import android.util.Base64;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class ae {

    /* renamed from: a  reason: collision with root package name */
    final String f20522a;
    final byte[] b;
    final String c;
    final String d;
    final String e;
    final String f;
    final int g = 20;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f20523a;
        byte[] b;
        String c;
        String d;
        String e;
        String f;

        private String l(String str) throws Throwable {
            String path = new URI(str).getPath();
            if (path == null) {
                return com.pushsdk.a.d;
            }
            return com.pushsdk.a.d + path;
        }

        public a g(String str) throws Throwable {
            if (str != null) {
                this.f20523a = l(str);
                return this;
            }
            throw new Throwable("arg ==null");
        }

        public a h(Object obj) {
            if (obj == null) {
                return this;
            }
            if (obj instanceof byte[]) {
                this.b = (byte[]) obj;
            } else if (obj instanceof String) {
                this.b = ((String) obj).getBytes();
            } else {
                throw new IllegalArgumentException("arg is Illegal");
            }
            return this;
        }

        public a j(Object obj) throws Throwable {
            if (obj instanceof String) {
                this.e = (String) obj;
            } else if (obj instanceof Long) {
                this.e = String.valueOf(obj);
            } else {
                throw new IllegalArgumentException("arg is Illegal");
            }
            Long.parseLong(this.e);
            return this;
        }

        public ae k() {
            if (this.f20523a != null) {
                return new ae(this);
            }
            throw new IllegalArgumentException("arg == null");
        }

        public a i(String str) {
            this.f = str;
            return this;
        }
    }

    public static Object j(Map<String, Object> map, String str) {
        if (map != null && map.containsKey(str)) {
            return com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        }
        return null;
    }

    public static int i(Map<String, Object> map) {
        Object h;
        if (map != null && map.containsKey("code") && (h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "code")) != null) {
            return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) h);
        }
        return -1;
    }

    public static String k(Map<String, Object> map, String str) {
        int i;
        Object j;
        if (map != null) {
            Object j2 = j(map, str + "-error");
            if (j2 != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) j2);
            } else {
                i = -1;
            }
            return (i == 0 && (j = j(map, str)) != null) ? (String) j : com.pushsdk.a.d;
        }
        return com.pushsdk.a.d;
    }

    public static String l(Map<String, Object> map, long j) {
        Object j2;
        StringBuilder sb = new StringBuilder();
        sb.append(com.xunmeng.pinduoduo.aop_defensor.h.h("t=%s", String.valueOf(j)));
        if (map == null) {
            return sb.toString();
        }
        for (String str : map.keySet()) {
            if (str.startsWith("x-p") && str.endsWith("-t") && (j2 = j(map, str)) != null) {
                sb.append("&");
                sb.append(com.xunmeng.pinduoduo.aop_defensor.h.h("%s=%s", str, j2));
            }
        }
        return sb.toString();
    }

    public Map<String, Object> h() {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, com.xunmeng.pinduoduo.app_album.album.adapter.f.j, 20);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ul", this.f20522a);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "bd", this.b);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ac", this.c);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ck", this.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "st", this.e);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "et", this.f);
        return hashMap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("f=");
            sb.append(20);
            sb.append(",ul=");
            sb.append(this.f20522a);
            sb.append(",bd=");
            sb.append(Base64.encodeToString(this.b, 2));
            sb.append(",ac=");
            sb.append(this.c);
            sb.append(",ck=");
            sb.append(this.d);
            sb.append(",st=");
            sb.append(this.e);
            sb.append(",et=");
            sb.append(this.f);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    public ae(a aVar) {
        this.f20522a = aVar.f20523a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
    }
}
