package com.xunmeng.pinduoduo.hybrid.d;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    public static void a() {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        l.I(hashMap, "track_key", "setup_timeout");
        l.I(hashMap, "is_low_end", String.valueOf(com.xunmeng.pinduoduo.fastjs.utils.e.d()));
        l.I(hashMap, "meco_core_version", mecox.c.a.h());
        ITracker.PMMReport().customReport(new c.a().q(90230L).l(hashMap).n(hashMap2).o(hashMap3).v());
        Logger.logW(com.pushsdk.a.d, "\u0005\u00073I2\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2, hashMap3);
    }

    public static void b(String str, String str2) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        l.I(hashMap, "track_key", "callback_timeout");
        l.I(hashMap, "is_low_end", String.valueOf(com.xunmeng.pinduoduo.fastjs.utils.e.d()));
        l.I(hashMap, "module", str);
        l.I(hashMap, "method", str2);
        l.I(hashMap, "meco_core_version", mecox.c.a.h());
        ITracker.PMMReport().customReport(new c.a().q(90230L).l(hashMap).n(hashMap2).o(hashMap3).v());
        Logger.logW(com.pushsdk.a.d, "\u0005\u00073I2\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2, hashMap3);
    }

    public static void c(Exception exc) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        l.I(hashMap, "track_key", "setup_error");
        l.I(hashMap, "is_low_end", String.valueOf(com.xunmeng.pinduoduo.fastjs.utils.e.d()));
        l.I(hashMap, "meco_core_version", mecox.c.a.h());
        l.I(hashMap2, "exception", l.s(exc));
        ITracker.PMMReport().customReport(new c.a().q(90230L).l(hashMap).n(hashMap2).o(hashMap3).v());
        Logger.logW(com.pushsdk.a.d, "\u0005\u00073I3\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2, hashMap3);
    }
}
