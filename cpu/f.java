package com.xunmeng.pinduoduo.cpu;

import android.os.SystemClock;

/* loaded from: classes4.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f13871a = new f();

    private f() {
    }

    @Override // java.lang.Runnable
    public void run() {
        e.f = SystemClock.currentThreadTimeMillis();
    }
}
