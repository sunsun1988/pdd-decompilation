package com.xunmeng.pinduoduo.oaid.proxy;

import com.xunmeng.pinduoduo.oaid.b;
import com.xunmeng.pinduoduo.oaid.interfaces.IDeprecatedAb;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DeprecatedAb {
    private static volatile IDeprecatedAb impl;

    public static IDeprecatedAb instance() {
        if (impl == null) {
            impl = (IDeprecatedAb) b.a(IDeprecatedAb.class);
        }
        return impl;
    }

    private DeprecatedAb() {
    }
}
