package com.xunmeng.pinduoduo.oaid.proxy;

import com.xunmeng.pinduoduo.oaid.b;
import com.xunmeng.pinduoduo.oaid.interfaces.IRomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class RomOsUtil {
    private static volatile IRomOsUtil impl;

    public static IRomOsUtil instance() {
        if (impl == null) {
            impl = (IRomOsUtil) b.a(IRomOsUtil.class);
        }
        return impl;
    }

    private RomOsUtil() {
    }
}
