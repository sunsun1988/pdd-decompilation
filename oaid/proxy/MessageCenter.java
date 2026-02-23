package com.xunmeng.pinduoduo.oaid.proxy;

import com.xunmeng.pinduoduo.oaid.b;
import com.xunmeng.pinduoduo.oaid.interfaces.message.IMessageCenter;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MessageCenter {
    private static volatile IMessageCenter impl;

    public static IMessageCenter instance() {
        if (impl == null) {
            impl = (IMessageCenter) b.a(IMessageCenter.class);
        }
        return impl;
    }

    private MessageCenter() {
    }
}
