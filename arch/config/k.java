package com.xunmeng.pinduoduo.arch.config;

import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface k {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface b {
        String b(boolean z);

        String c();

        String d();
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface d {
        boolean a(String str);
    }

    void c(long j, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3);

    c d();

    a e();

    String f(int i);

    byte[] g(int i);

    String h();

    void i(d dVar);

    void j(Map<String, String> map);

    g k();

    boolean l();

    String m();

    String n();

    boolean o();

    String p();

    Map<String, String> q();

    Map<String, String> r();

    com.xunmeng.pinduoduo.arch.foundation.a.e<j> s(String str, boolean z);

    boolean t(String str, com.xunmeng.pinduoduo.arch.config.internal.abexp.b bVar);

    Map<String, String> u();

    b v();

    boolean w();

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f8248a;
        public boolean b;
        public boolean c;

        public a(boolean z, boolean z2, boolean z3) {
            this.f8248a = false;
            this.b = false;
            this.c = false;
            this.f8248a = z;
            this.b = z2;
            this.c = z3;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public String f8249a;
        public String b;
        public String c;

        public c(String str, String str2, String str3) {
            this.f8249a = str;
            this.b = str2;
            this.c = str3;
        }
    }
}
