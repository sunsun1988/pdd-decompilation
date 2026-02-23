package com.xunmeng.pinduoduo.oaid.proxy;

import android.content.Context;
import com.xunmeng.pinduoduo.oaid.b;
import com.xunmeng.pinduoduo.oaid.interfaces.IBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class BaseApplication {
    private static volatile IBaseApplication impl;

    public static IBaseApplication impl() {
        if (impl == null) {
            impl = (IBaseApplication) b.a(IBaseApplication.class);
        }
        return impl;
    }

    public static Context getContext() {
        return impl().getContext();
    }

    private BaseApplication() {
    }
}
