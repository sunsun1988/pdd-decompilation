package com.xunmeng.pinduoduo.arch.quickcall.b;

import okhttp3.OkHttpClient;
import okhttp3.af;
import okhttp3.f;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static volatile d d;

    /* renamed from: a  reason: collision with root package name */
    OkHttpClient f8353a = new OkHttpClient.a().aj(new com.xunmeng.pinduoduo.arch.quickcall.a.a.b()).aj(new com.xunmeng.pinduoduo.arch.quickcall.a.a.c()).aj(new com.xunmeng.pinduoduo.arch.quickcall.a.a.a()).ao();

    public static d b() {
        if (d == null) {
            synchronized (d.class) {
                if (d == null) {
                    d = new d();
                }
            }
        }
        return d;
    }

    public f c(af afVar, com.xunmeng.pinduoduo.net_base.hera.model.c cVar) {
        return this.f8353a.aQ(afVar);
    }

    private d() {
    }
}
