package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class cm {
    public static void a(String str, long j) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "template", str);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "rtime", Long.valueOf(j));
        ITracker.PMMReport().customReport(new c.a().q(90444L).l(hashMap).o(hashMap2).v());
    }
}
