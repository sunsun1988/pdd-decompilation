package com.xunmeng.pinduoduo.chat.api.foundation;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class t {
    private static Boolean e;
    private static final Map<Integer, Integer> f = new HashMap<Integer, Integer>() { // from class: com.xunmeng.pinduoduo.chat.api.foundation.ShadowMonitor$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            put(90465, 90467);
        }
    };

    public static void b(int i, int i2) {
        a(i, i2, 1);
    }

    public static void a(int i, int i2, int i3) {
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(f, Integer.valueOf(i));
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "metricId", com.pushsdk.a.d + i2);
        if (num != null && g()) {
            ITracker.PMMReport().customReport(new c.a().q(com.xunmeng.pinduoduo.aop_defensor.p.b(num)).l(hashMap).v());
        }
        ITracker.PMMReport().customReport(new c.a().q(i).l(hashMap).v());
    }

    public static void c(int i) {
        if (AbTest.isTrue("ab_chat_enable_conv_list_lego_head_banner_report_6920", false)) {
            a(91525, i, 1);
        }
    }

    public static void d(int i) {
        if (AbTest.isTrue("ab_chat_enable_mall_send_msg_failed_pmm_report_6740", false)) {
            a(91340, i, 1);
        }
    }

    private static boolean g() {
        if (e == null) {
            e = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_shadow_monitor", false));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(e);
    }
}
