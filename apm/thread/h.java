package com.xunmeng.pinduoduo.apm.thread;

import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements NoLogRunnable {

    /* renamed from: a  reason: collision with root package name */
    static final NoLogRunnable f6728a = new h();

    @Override // com.xunmeng.pinduoduo.threadpool.an
    public String getSubName() {
        return ao.a(this);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
    public boolean isNoLog() {
        return z.a(this);
    }

    private h() {
    }

    @Override // java.lang.Runnable
    public void run() {
        g.d();
    }
}
