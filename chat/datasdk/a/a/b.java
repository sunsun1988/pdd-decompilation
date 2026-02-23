package com.xunmeng.pinduoduo.chat.datasdk.a.a;

import android.util.Pair;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e;
import com.xunmeng.pinduoduo.common.track.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static volatile b e;
    private Map<Long, a> f = new HashMap();
    private Boolean g = null;

    public static b a() {
        if (e == null) {
            synchronized (b.class) {
                if (e == null) {
                    e = new b();
                }
            }
        }
        return e;
    }

    private boolean h() {
        if (this.g == null) {
            this.g = true;
            e.b("ChatReportHelper", "supportReport: %b", true);
        }
        return p.g(this.g);
    }

    public void d(long j, boolean z) {
        int i;
        Map map;
        if (j <= 0 || !h()) {
            return;
        }
        a c = c(j);
        if (c != null) {
            if (z) {
                c.m();
            } else {
                Map<String, String> n = c.n();
                if (l.M(n) > 0) {
                    StringBuilder sb = new StringBuilder("{");
                    for (Map.Entry<String, String> entry : n.entrySet()) {
                        sb.append("\"");
                        sb.append(entry.getKey());
                        sb.append("\":\"");
                        sb.append(entry.getValue() + "\",");
                    }
                    sb.append("}");
                    e.b("ChatReportHelper", "error: %s", sb.toString());
                    a.C0599a g = com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).g(n);
                    if (c.f10808a == 0) {
                        i = 3;
                    } else {
                        i = 4;
                    }
                    g.d(i).l();
                }
            }
            e.b("ChatReportHelper", "report for id: %d", Long.valueOf(j));
            Pair<Map<String, String>, Map<String, Float>> o = c.o();
            if (o != null && (map = (Map) o.second) != null && l.M(map) > 0) {
                com.aimi.android.common.cmt.a.a().C(10047L, (Map) o.first, (Map) o.second);
            }
            this.f.remove(Long.valueOf(j));
            return;
        }
        e.b("ChatReportHelper", "no reportEntity for id: %d", Long.valueOf(j));
    }

    private b() {
    }

    public void b(long j, a aVar) {
        if (h() && j > 0 && aVar != null) {
            l.I(this.f, Long.valueOf(j), aVar);
        }
    }

    public a c(long j) {
        if (!h() || j <= 0) {
            return null;
        }
        return (a) l.h(this.f, Long.valueOf(j));
    }
}
