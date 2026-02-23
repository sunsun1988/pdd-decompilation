package com.xunmeng.pinduoduo.oaid.proxy;

import com.xunmeng.pinduoduo.oaid.b;
import com.xunmeng.pinduoduo.oaid.interfaces.IRuntimeInfo;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class RuntimeInfo {
    private static volatile IRuntimeInfo impl;

    public static IRuntimeInfo instance() {
        if (impl == null) {
            impl = (IRuntimeInfo) b.a(IRuntimeInfo.class);
        }
        return impl;
    }

    private RuntimeInfo() {
    }
}
