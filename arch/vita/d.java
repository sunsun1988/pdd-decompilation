package com.xunmeng.pinduoduo.arch.vita;

import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface d {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b {
        void a(boolean z, String str);
    }

    boolean a(String str);

    String b(String str, String str2);

    void c(a aVar);

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f8454a;
        public String b;
        public String c;
        public b d;
        public IFetcherListener.UpdateResult e;
        public String f;

        public a(String str, String str2, String str3, b bVar, IFetcherListener.UpdateResult updateResult, String str4) {
            this.f8454a = str;
            this.b = str2;
            this.c = str3;
            this.d = bVar;
            this.e = updateResult;
            this.f = str4;
        }
    }
}
