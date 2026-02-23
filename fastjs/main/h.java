package com.xunmeng.pinduoduo.fastjs.main;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static h f14927a = new h();
    private com.xunmeng.pinduoduo.fastjs.provider.a c = new com.xunmeng.pinduoduo.fastjs.provider.a();

    public com.xunmeng.pinduoduo.arch.vita.d b() {
        if (com.android.meco.base.utils.i.a(NewBaseApplication.getContext())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073pW", "0");
            return this.c;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073pX", "0");
        return null;
    }
}
