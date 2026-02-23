package com.xunmeng.pinduoduo.mall.c;

import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f17444a;
    private static long f;
    private static Map<String, Long> g = new HashMap();

    public static void d() {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_take_time_has_home_page", String.valueOf(f17444a));
        ITracker.PMMReport().customReport(new c.a().q(90356L).l(hashMap).o(g).v());
    }

    public static void c(String str, long j) {
        if (!TextUtils.isEmpty(str) && j < 2000 && s.s()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(g, str, Long.valueOf(j));
        }
    }

    public static long e() {
        return System.currentTimeMillis() - f;
    }

    public static void b(long j) {
        f = j;
    }
}
