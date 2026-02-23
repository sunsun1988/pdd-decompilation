package com.xunmeng.pinduoduo.ah;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static void a() {
        List<b> d;
        MMKVCompat.ProcessMode processMode;
        if (!AbTest.isTrue("open_preload_mmkv_6910", false)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000741D", "0");
        String configuration = Configuration.getInstance().getConfiguration("mmkv.preload_mmkv", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(configuration) && (d = b.d(configuration)) != null && !d.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007427\u0005\u0007%s", "0", Integer.valueOf(l.u(d)));
            Iterator V = l.V(d);
            while (V.hasNext()) {
                b bVar = (b) V.next();
                if (bVar != null) {
                    String str = bVar.f6171a;
                    boolean z = bVar.b;
                    boolean e = bVar.e();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007428\u0005\u0007%s", "0", Boolean.valueOf(e));
                    if (e) {
                        long currentTimeMillis = System.currentTimeMillis();
                        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                        MMKVCompat.a aVar = new MMKVCompat.a(MMKVModuleSource.BS, str);
                        if (z) {
                            processMode = MMKVCompat.ProcessMode.multiProcess;
                        } else {
                            processMode = MMKVCompat.ProcessMode.singleProcess;
                        }
                        aVar.a(processMode).f();
                        b(str, z, System.currentTimeMillis() - currentTimeMillis, SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
                    }
                }
            }
        }
    }

    private static void b(String str, boolean z, long j, long j2) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "moduleId", str);
        l.I(hashMap, "multiProcess", String.valueOf(z));
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "cost", Long.valueOf(j));
        l.I(hashMap2, "cpuCost", Long.valueOf(j2));
        Logger.logI(com.pushsdk.a.d, "\u0005\u000742a\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z), Long.valueOf(j), Long.valueOf(j2));
        ITracker.PMMReport().customReport(new c.a().q(91327L).l(hashMap).o(hashMap2).v());
    }
}
