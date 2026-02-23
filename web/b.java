package com.xunmeng.pinduoduo.web;

import com.xunmeng.pinduoduo.fastjs.main.FastJS;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f25931a = new b();

    private b() {
    }

    @Override // java.lang.Runnable
    public void run() {
        FastJS.saveCoreInfoToMMKV(AppWebApiImpl.sCurrCoreInfo.toJson());
    }
}
