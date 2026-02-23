package com.xunmeng.pinduoduo.chat.mallsdk.impl;

import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements NoLogRunnable {

    /* renamed from: a  reason: collision with root package name */
    static final NoLogRunnable f11880a = new c();

    @Override // com.xunmeng.pinduoduo.threadpool.an
    public String getSubName() {
        return ao.a(this);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
    public boolean isNoLog() {
        return z.a(this);
    }

    private c() {
    }

    @Override // java.lang.Runnable
    public void run() {
        b.f();
    }
}
