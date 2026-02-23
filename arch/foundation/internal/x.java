package com.xunmeng.pinduoduo.arch.foundation.internal;

import java.util.concurrent.Callable;
import okhttp3.OkHttpClient;

/* loaded from: classes.dex */
public final /* synthetic */ class x implements Callable {

    /* renamed from: a  reason: collision with root package name */
    static final Callable f8328a = new x();

    @Override // java.util.concurrent.Callable
    public Object call() {
        OkHttpClient l;
        l = w.l();
        return l;
    }

    private x() {
    }
}
