package com.xunmeng.pinduoduo.basekit.util;

/* loaded from: classes.dex */
public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f8804a = new u();

    private u() {
    }

    @Override // java.lang.Runnable
    public void run() {
        ScreenUtil.tryRegistSreenStatusImpl();
    }
}
