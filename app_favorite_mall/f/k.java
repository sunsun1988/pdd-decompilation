package com.xunmeng.pinduoduo.app_favorite_mall.f;

import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;

/* loaded from: classes3.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f7407a = new k();

    private k() {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.aimi.android.common.util.c.f1119a.put(MD5Utils.digest(g.q()), com.pushsdk.a.d);
    }
}
