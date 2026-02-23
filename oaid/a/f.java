package com.xunmeng.pinduoduo.oaid.a;

import com.xunmeng.pinduoduo.oaid.interfaces.mmkv.IMMKV;
import com.xunmeng.pinduoduo.oaid.interfaces.mmkv.IMMKVCompat;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f implements IMMKVCompat {
    @Override // com.xunmeng.pinduoduo.oaid.interfaces.mmkv.IMMKVCompat
    public IMMKV module(String str, boolean z) {
        return new g(com.xunmeng.pinduoduo.ag.a.d(str, z, "CS"));
    }
}
