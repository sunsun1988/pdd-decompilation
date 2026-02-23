package com.xunmeng.pinduoduo.threadpool;

import java.util.Comparator;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f22829a = new k();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return j.e((Runnable) obj, (Runnable) obj2);
    }

    private k() {
    }
}
