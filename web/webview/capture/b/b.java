package com.xunmeng.pinduoduo.web.webview.capture.b;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private void c(String str, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", str);
        ITracker.PMMReport().customReport(new c.a().q(91538L).l(hashMap).n(map).v());
    }

    public void a() {
        c("1", null);
    }

    public void b(boolean z) {
        String str;
        HashMap hashMap = new HashMap();
        if (z) {
            str = "1";
        } else {
            str = "0";
        }
        l.I(hashMap, "succ", str);
        c("2", hashMap);
    }
}
