package com.xunmeng.pinduoduo.threadpool;

import java.util.Comparator;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f22827a = new h();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return g.m((Runnable) obj, (Runnable) obj2);
    }

    private h() {
    }
}
