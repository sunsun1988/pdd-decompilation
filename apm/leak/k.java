package com.xunmeng.pinduoduo.apm.leak;

import android.view.View;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k implements com.xunmeng.pinduoduo.apm.leak.a.c {
    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public boolean a() {
        return h.t().E().b();
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public boolean b() {
        return h.t().E().e();
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public boolean c() {
        return h.t().E().d();
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public boolean d() {
        int l = com.xunmeng.pinduoduo.apm.common.utils.c.l(com.xunmeng.pinduoduo.apm.common.c.h().n());
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.LeakDetectorStrategy", "deviceBenchmarkLevel is: " + l);
        if (l < 30) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public boolean e() {
        boolean M = com.xunmeng.pinduoduo.apm.common.c.h().o().M();
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.LeakDetectorStrategy", "uploadHprofRunnable is wifi: " + M);
        if (!M) {
            return false;
        }
        long u = h.t().u();
        if (u > 0 && System.currentTimeMillis() - u < 3600000) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public boolean f() {
        if (com.xunmeng.pinduoduo.apm.common.c.h().z() < 2700) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.LeakDetectorStrategy", "live time < 45 min.");
            return false;
        }
        long j = com.xunmeng.pinduoduo.apm.common.c.h().x().getLong("leak_monitor_time", 0L);
        if (j > 0 && System.currentTimeMillis() - j < 864000000) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.LeakDetectorStrategy", "< monitor min interval.");
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public boolean g() {
        if (com.xunmeng.pinduoduo.apm.common.utils.c.d() >= 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public void j(long j, Map<String, String> map, Map<String, Float> map2, boolean z) {
        com.xunmeng.pinduoduo.apm.common.c.h().o().I(j, null, map, map2, z);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public void i(Set set, String str, Set set2) {
        com.xunmeng.pinduoduo.apm.leak.a.d.a(this, set, str, set2);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public void l(View view, String str) {
        com.xunmeng.pinduoduo.apm.leak.a.d.b(this, view, str);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public void m(View view, String str) {
        com.xunmeng.pinduoduo.apm.leak.a.d.c(this, view, str);
    }

    @Override // com.xunmeng.pinduoduo.apm.leak.a.c
    public int h() {
        return 10;
    }
}
