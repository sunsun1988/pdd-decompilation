package com.xunmeng.pinduoduo.force_permission;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class s {
    private static Boolean c;

    public static boolean a() {
        Boolean bool = c;
        if (bool == null) {
            boolean z = false;
            if (new MMKVCompat.a(MMKVModuleSource.HX, "force_permission").a(MMKVCompat.ProcessMode.multiProcess).f().getInt("privacy_passed_5200", 0) == 1) {
                z = true;
            }
            if (z) {
                c = true;
            }
            Logger.logE("Pdd.PhoneInfo", "privacyPassed:" + z, "0");
            return z;
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b() {
        if (!a()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073uZ", "0");
            c = true;
        }
    }
}
