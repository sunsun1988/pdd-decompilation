package com.xunmeng.pinduoduo.oaid.proxy;

import com.xunmeng.pinduoduo.oaid.b;
import com.xunmeng.pinduoduo.oaid.interfaces.mmkv.IMMKV;
import com.xunmeng.pinduoduo.oaid.interfaces.mmkv.IMMKVCompat;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MMKVCompat {
    private static volatile IMMKVCompat impl;

    private static IMMKVCompat impl() {
        if (impl == null) {
            impl = (IMMKVCompat) b.a(IMMKVCompat.class);
        }
        return impl;
    }

    public static IMMKV module(String str, boolean z) {
        return impl().module(str, z);
    }

    private MMKVCompat() {
    }
}
