package com.xunmeng.pinduoduo.base.activity;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static com.xunmeng.pinduoduo.mmkv.a a() {
        return new MMKVCompat.a(MMKVModuleSource.PddUI, "base_activity_preference").e().a(MMKVCompat.ProcessMode.multiProcess).f();
    }
}
