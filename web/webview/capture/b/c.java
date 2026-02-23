package com.xunmeng.pinduoduo.web.webview.capture.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c implements a {
    @Override // com.xunmeng.pinduoduo.web.webview.capture.b.a
    public void a() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000767V", "0");
        HashMap hashMap = new HashMap();
        l.I(hashMap, "hit", "1");
        ITracker.PMMReport().customReport(new c.a().q(91521L).l(hashMap).v());
    }

    @Override // com.xunmeng.pinduoduo.web.webview.capture.b.a
    public void b() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007685", "0");
        HashMap hashMap = new HashMap();
        l.I(hashMap, "hit", "0");
        ITracker.PMMReport().customReport(new c.a().q(91521L).l(hashMap).v());
    }
}
