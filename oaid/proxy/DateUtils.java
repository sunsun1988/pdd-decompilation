package com.xunmeng.pinduoduo.oaid.proxy;

import com.xunmeng.pinduoduo.oaid.b;
import com.xunmeng.pinduoduo.oaid.interfaces.IDateUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DateUtils {
    private static volatile IDateUtils impl;

    public static IDateUtils instance() {
        if (impl == null) {
            impl = (IDateUtils) b.a(IDateUtils.class);
        }
        return impl;
    }

    private DateUtils() {
    }
}
