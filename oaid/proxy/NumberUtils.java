package com.xunmeng.pinduoduo.oaid.proxy;

import com.xunmeng.pinduoduo.oaid.b;
import com.xunmeng.pinduoduo.oaid.interfaces.INumberUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NumberUtils {
    private static volatile INumberUtils impl;

    public static INumberUtils instance() {
        if (impl == null) {
            impl = (INumberUtils) b.a(INumberUtils.class);
        }
        return impl;
    }

    private NumberUtils() {
    }
}
