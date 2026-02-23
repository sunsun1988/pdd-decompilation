package com.xunmeng.pinduoduo.shake.activity;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.shake.model.ActivityModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    private ActivityModel i;
    private long j = -1;
    private long k = -1;
    private List<Long> l = new ArrayList();
    private long m = -1;

    public void c() {
        com.xunmeng.pinduoduo.shake.f.a.b(this.i.getActivityName());
    }

    public void d() {
        this.l.clear();
    }

    public long g() {
        if (l.u(this.l) > 0) {
            return p.c((Long) l.y(this.l, 0));
        }
        return -1L;
    }

    public long h() {
        int u = l.u(this.l);
        if (u > 0) {
            return p.c((Long) l.y(this.l, u - 1));
        }
        return -1L;
    }

    public d(ActivityModel activityModel) {
        this.i = activityModel;
    }

    private void n() {
        long uptimeMillis = SystemClock.uptimeMillis();
        Iterator V = l.V(this.l);
        while (V.hasNext()) {
            Long l = (Long) V.next();
            if (uptimeMillis - p.c(l) > 5000) {
                Logger.logV(com.pushsdk.a.d, "\u0005\u00074R8\u0005\u0007%s", "0", l);
                V.remove();
            }
        }
    }

    public void a() {
        this.j = SystemClock.uptimeMillis();
    }

    public void b() {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.k == -1) {
            this.k = uptimeMillis;
        }
        this.l.add(Long.valueOf(uptimeMillis));
        n();
    }

    public boolean e() {
        if (!com.xunmeng.pinduoduo.shake.a.b.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Q5", "0");
            return false;
        } else if (com.xunmeng.pinduoduo.shake.f.a.a(this.i.getActivityName()) >= com.xunmeng.pinduoduo.shake.b.b.b().getAckPopupCount()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qq", "0");
            return false;
        } else if (SystemClock.uptimeMillis() - this.m < 2000) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qr", "0");
            return false;
        } else {
            long j = this.k;
            if (j > 0 && this.j > 0 && j == g() && this.k - this.j < com.xunmeng.pinduoduo.shake.b.b.b().getAckCheckTimeout()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074QA", "0");
                return true;
            } else if (l.u(this.l) <= 1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074QU", "0");
                return false;
            } else {
                float u = (l.u(this.l) * 1000.0f) / ((float) (h() - g()));
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074QV\u0005\u0007%s", "0", Float.valueOf(u));
                if (u <= com.xunmeng.pinduoduo.shake.b.b.b().getAckCheckFrequency()) {
                    return false;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074QW", "0");
                return true;
            }
        }
    }

    public void f(long j) {
        this.m = j;
    }
}
