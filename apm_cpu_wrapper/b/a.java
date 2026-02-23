package com.xunmeng.pinduoduo.apm_cpu_wrapper.b;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a c;
    private com.xunmeng.pinduoduo.mmkv.a d;

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    public com.xunmeng.pinduoduo.mmkv.a b() {
        if (this.d == null) {
            this.d = new MMKVCompat.a(MMKVModuleSource.HX, "apm_cpu").e().a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        }
        return this.d;
    }

    private a() {
    }
}
