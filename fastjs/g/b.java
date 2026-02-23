package com.xunmeng.pinduoduo.fastjs.g;

import com.android.meco.base.utils.h;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static void a(boolean z, String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "64_processor");
        l.I(hashMap, "result", String.valueOf(z));
        l.I(hashMap, "msg", str);
        l.I(hashMap, "foreground", String.valueOf(com.xunmeng.pinduoduo.aa.a.a().d()));
        l.I(hashMap, "start_by_user", String.valueOf(com.aimi.android.common.build.b.v()));
        Logger.logI("FastJs.MecoInitReportWrapper", h.a(hashMap), "0");
        com.aimi.android.common.cmt.a.a().E(11038L, hashMap, null, null);
    }

    public static void b(boolean z, String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "ab_filter");
        l.I(hashMap, "result", String.valueOf(z));
        l.I(hashMap, "msg", str);
        l.I(hashMap, "start_by_user", String.valueOf(com.aimi.android.common.build.b.v()));
        l.I(hashMap, "foreground", String.valueOf(com.xunmeng.pinduoduo.aa.a.a().d()));
        Logger.logI("FastJs.MecoInitReportWrapper", h.a(hashMap), "0");
        com.aimi.android.common.cmt.a.a().E(11038L, hashMap, null, null);
    }

    public static void c(boolean z, String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "safe_manager_downgrade");
        l.I(hashMap, "result", String.valueOf(z));
        l.I(hashMap, "msg", str);
        l.I(hashMap, "start_by_user", String.valueOf(com.aimi.android.common.build.b.v()));
        l.I(hashMap, "foreground", String.valueOf(com.xunmeng.pinduoduo.aa.a.a().d()));
        Logger.logI("FastJs.MecoInitReportWrapper", h.a(hashMap), "0");
        com.aimi.android.common.cmt.a.a().E(11038L, hashMap, null, null);
    }
}
