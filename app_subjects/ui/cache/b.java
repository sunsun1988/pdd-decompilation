package com.xunmeng.pinduoduo.app_subjects.ui.cache;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private Map<Integer, a> e;
    private int f;

    private int g(int i) {
        int abs;
        int i2 = 0;
        int i3 = -1;
        for (Map.Entry<Integer, a> entry : this.e.entrySet()) {
            int b = entry.getValue().b();
            if (b != 0 && (abs = Math.abs(b - i)) > i2) {
                i3 = p.b(entry.getKey());
                i2 = abs;
            }
        }
        return i3;
    }

    public void a(int i, int i2, a aVar) {
        if (l.M(this.e) >= this.f) {
            int g = g(i);
            a aVar2 = (a) l.h(this.e, Integer.valueOf(g));
            if (aVar2 != null) {
                aVar2.c();
            }
            this.e.remove(Integer.valueOf(g));
        }
        PLog.logI("PddHome.GeneralTab_CachedTabMap", "put " + aVar, "0");
        l.I(this.e, Integer.valueOf(i2), aVar);
    }

    public boolean b(int i) {
        return this.e.containsKey(Integer.valueOf(i));
    }

    public a c(int i) {
        return (a) l.h(this.e, Integer.valueOf(i));
    }

    public void d(int i) {
        this.e.remove(Integer.valueOf(i));
    }

    public b(int i) {
        this.f = 5;
        if (i >= 3) {
            this.f = i;
            this.e = new HashMap(i);
            return;
        }
        throw new IllegalArgumentException("cache size too small");
    }
}
