package com.xunmeng.pinduoduo.arch.vita.fs.c;

import android.util.Log;
import com.xunmeng.core.log.Logger;
import java.io.File;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l {
    public static void a(File file, String str, String str2, long j) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lockFile", file.getName());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lockType", str);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "biz", str2);
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "lockCostMs", Float.valueOf((float) j));
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91163L, hashMap, hashMap2, hashMap3, null);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072wb\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", file.getName(), str, str2, Long.valueOf(j));
    }

    public static void b(File file, String str, String str2, Throwable th) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lockFile", file.getName());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lockType", str);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "throwable", Log.getStackTraceString(th));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "biz", str2);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91164L, hashMap, hashMap2, null, null);
        Logger.e("Vita.VLockMonitor", com.xunmeng.pinduoduo.aop_defensor.h.h("trackLockTimeout, lockFile: %s, lockType: %s, biz: %s", file.getName(), str, str2), th);
    }
}
