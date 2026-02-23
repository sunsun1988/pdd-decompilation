package com.xunmeng.pinduoduo.oaid.proxy;

import com.xunmeng.pinduoduo.oaid.b;
import com.xunmeng.pinduoduo.oaid.interfaces.IAppBuildInfo;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class AppBuildInfo {
    private static volatile IAppBuildInfo impl;

    public static IAppBuildInfo instance() {
        if (impl == null) {
            impl = (IAppBuildInfo) b.a(IAppBuildInfo.class);
        }
        return impl;
    }

    private AppBuildInfo() {
    }
}
