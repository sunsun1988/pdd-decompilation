package com.xunmeng.pinduoduo.ag;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static com.xunmeng.pinduoduo.mmkv.a a(String str, String str2) {
        return new MMKVCompat.a(MMKVModuleSource.valueOf(str2), str).a(MMKVCompat.ProcessMode.appendProcessName).f();
    }

    public static com.xunmeng.pinduoduo.mmkv.a b(String str, String str2) {
        return new MMKVCompat.a(MMKVModuleSource.valueOf(str2), str).a(MMKVCompat.ProcessMode.onlyMainProcess).f();
    }

    public static com.xunmeng.pinduoduo.mmkv.a c(String str, boolean z, String str2, String str3) {
        MMKVCompat.ProcessMode processMode;
        MMKVCompat.a aVar = new MMKVCompat.a(MMKVModuleSource.valueOf(str3), str);
        if (z) {
            processMode = MMKVCompat.ProcessMode.multiProcess;
        } else {
            processMode = MMKVCompat.ProcessMode.singleProcess;
        }
        return aVar.a(processMode).c(str2).f();
    }

    public static com.xunmeng.pinduoduo.mmkv.a d(String str, boolean z, String str2) {
        MMKVCompat.ProcessMode processMode;
        MMKVCompat.a aVar = new MMKVCompat.a(MMKVModuleSource.valueOf(str2), str);
        if (z) {
            processMode = MMKVCompat.ProcessMode.multiProcess;
        } else {
            processMode = MMKVCompat.ProcessMode.singleProcess;
        }
        return aVar.a(processMode).f();
    }

    public static com.xunmeng.pinduoduo.mmkv.a e(String str, boolean z, boolean z2, String str2) {
        MMKVCompat.ProcessMode processMode;
        MMKVCompat.a b = new MMKVCompat.a(MMKVModuleSource.valueOf(str2), str).b();
        if (z) {
            processMode = MMKVCompat.ProcessMode.multiProcess;
        } else {
            processMode = MMKVCompat.ProcessMode.singleProcess;
        }
        return b.a(processMode).f();
    }

    public static com.xunmeng.pinduoduo.mmkv.a f(String str, String str2) {
        return new MMKVCompat.a(MMKVModuleSource.valueOf(str2), str).f();
    }
}
