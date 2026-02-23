package com.xunmeng.pinduoduo.apm.thread.looper;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private long d;
    private long e;
    private boolean f;
    private long g;
    private long h;
    private int i;
    private long j;
    private long k;
    private boolean l;
    private long m;
    private boolean n = true;

    public void a() {
        if (!this.l) {
            if (this.g != 0) {
                this.l = true;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071VO", "0");
                return;
            }
            this.i++;
            long uptimeMillis = SystemClock.uptimeMillis();
            this.g = uptimeMillis;
            if (this.n) {
                this.j = uptimeMillis - this.d;
            }
            this.n = false;
        }
    }

    public void b() {
        if (!this.l) {
            if (this.g == 0) {
                this.l = true;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Wc", "0");
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis() - this.g;
            this.m = Math.max(this.m, uptimeMillis);
            this.h += uptimeMillis;
            this.g = 0L;
            this.k = SystemClock.uptimeMillis();
        }
    }

    public Map<String, Long> c() {
        long j;
        long uptimeMillis;
        long j2;
        HashMap hashMap = new HashMap();
        if (!this.l) {
            long j3 = this.e;
            long j4 = 0;
            if (j3 == 0) {
                j3 = SystemClock.uptimeMillis();
            }
            long j5 = j3 - this.d;
            l.I(hashMap, "threadAlive", Long.valueOf(j5));
            l.I(hashMap, "taskCount", Long.valueOf(Integer.valueOf(this.i).longValue()));
            l.I(hashMap, "taskCost", Long.valueOf(this.h));
            l.I(hashMap, "maxTaskCost", Long.valueOf(this.m));
            int i = this.i;
            if (i == 0) {
                j = 0;
            } else {
                j = this.h / i;
            }
            l.I(hashMap, "aveCostTime", Long.valueOf(j));
            l.I(hashMap, "firstTaskBegin", Long.valueOf(this.j));
            if (this.k == 0) {
                uptimeMillis = 0;
            } else {
                uptimeMillis = SystemClock.uptimeMillis() - this.k;
            }
            l.I(hashMap, "lastTaskToNow", Long.valueOf(uptimeMillis));
            if (this.f) {
                j4 = 1;
            }
            l.I(hashMap, "quited", Long.valueOf(j4));
            int i2 = this.i;
            if (i2 == 0) {
                j2 = 2147483647L;
            } else {
                j2 = (j5 / i2) / 1000;
            }
            l.I(hashMap, "aveGap", Long.valueOf(j2));
        }
        return hashMap;
    }
}
