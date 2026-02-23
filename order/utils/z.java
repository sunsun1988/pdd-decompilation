package com.xunmeng.pinduoduo.order.utils;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    public static int f18874a = 30024;
    public static int b = 40003;
    public static int c = 40004;
    public static int d = 40005;
    public static int e = 8;
    public static int f = 40006;
    public static int g = 40007;
    public static int h = 40008;
    public static int i = 40009;
    public static int j = 40010;
    public static int k = 40011;
    public static int l = 40012;

    public static void n(Map<String, String> map, int i2, String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "version_change", com.xunmeng.pinduoduo.f.a.c.b(com.aimi.android.common.build.a.n));
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "market_model", com.xunmeng.pinduoduo.basekit.commonutil.c.b());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "channel", com.xunmeng.pinduoduo.basekit.a.b.b().c());
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(f18874a).o(i2).p(str).B(map).F());
    }

    public static void m(int i2, String str, Map<String, String> map) {
        ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30024")).d(i2).f(str).g(map).l();
    }
}
