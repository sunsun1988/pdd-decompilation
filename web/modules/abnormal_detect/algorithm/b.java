package com.xunmeng.pinduoduo.web.modules.abnormal_detect.algorithm;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends a {
    private List<Long> c = new ArrayList();
    private RecentIntervalModel d;
    private double e;

    public void a(long j) {
        this.c.add(Long.valueOf(j));
        int u = l.u(this.c);
        if (u >= this.d.count) {
            long c = j - p.c((Long) l.y(this.c, u - this.d.count));
            if (c <= this.d.interval) {
                double d = this.d.interval - c;
                Double.isNaN(d);
                this.e = d * 0.03d;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075YW\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.d.count), Integer.valueOf(this.d.interval), Long.valueOf(c), Double.valueOf(this.e));
                return;
            }
            this.e = 0.0d;
        }
    }

    public int b() {
        return (int) this.e;
    }

    public b(RecentIntervalModel recentIntervalModel) {
        this.d = recentIntervalModel;
    }
}
