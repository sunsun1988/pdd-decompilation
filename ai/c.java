package com.xunmeng.pinduoduo.ai;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.xunmeng.core.log.Logger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private final List<b> v;
    private final Map<Integer, d> w;
    private final AtomicInteger x;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final c f6173a = new c();
    }

    public int t(String str) {
        return u(str, -1);
    }

    private b y(String str) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.v);
        while (V.hasNext()) {
            b bVar = (b) V.next();
            if (bVar.f6172a.a(str)) {
                return bVar;
            }
        }
        return null;
    }

    private d z(String str) {
        for (Map.Entry<Integer, d> entry : this.w.entrySet()) {
            if (entry.getValue().d.f6172a.a(str)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public String c(int i) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return null;
        }
        return dVar.d.b.a();
    }

    public String d(int i) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return null;
        }
        return dVar.d.b.b();
    }

    public void e(int i, Activity activity) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return;
        }
        dVar.e = com.xunmeng.pinduoduo.aop_defensor.l.q(activity);
    }

    public void f(int i, Bitmap bitmap) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return;
        }
        dVar.c = bitmap;
    }

    public Bitmap g(int i) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return null;
        }
        return dVar.c;
    }

    public String h(int i) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return null;
        }
        return dVar.d.d.f6176a;
    }

    public String i(int i) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return null;
        }
        return dVar.d.d.b;
    }

    public boolean j(int i) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar != null && dVar.e > 0) {
            return true;
        }
        return false;
    }

    public void k(int i) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return;
        }
        dVar.e = -1;
        if (dVar.f < 0) {
            Logger.logI("multitask", "mainStackActivityDestroy, remove runningMultiTaskRecord = " + dVar, "0");
            this.w.remove(Integer.valueOf(i));
        }
    }

    public boolean l(int i) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar != null && dVar.f > 0) {
            return true;
        }
        return false;
    }

    public void m(int i, Activity activity) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return;
        }
        dVar.f = com.xunmeng.pinduoduo.aop_defensor.l.q(activity);
    }

    public void n(int i) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return;
        }
        dVar.f = -1;
        if (dVar.e < 0) {
            this.w.remove(Integer.valueOf(i));
            Logger.logI("multitask", "subStackActivityDestroy, remove runningMultiTaskRecord = " + dVar, "0");
        }
    }

    public i q(int i) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return null;
        }
        return dVar.d.c;
    }

    public void r(int i, Bundle bundle) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar != null) {
            dVar.b = bundle;
            Logger.logI("multitask", "putPageJumpData, runningMultiTaskRecord = " + dVar, "0");
        }
    }

    public Bundle s(int i) {
        d dVar = (d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.w, Integer.valueOf(i));
        if (dVar == null) {
            return null;
        }
        return dVar.b;
    }

    private c() {
        this.w = new HashMap();
        this.x = new AtomicInteger(0);
        this.v = com.xunmeng.pinduoduo.ai.a.a();
    }

    public String b(String str) {
        b y = y(str);
        if (y != null) {
            return y.b.a();
        }
        return null;
    }

    public int o(String str) {
        int p = p(str);
        if (p <= 0) {
            return t(str);
        }
        return p;
    }

    public int p(String str) {
        d z = z(str);
        if (z != null) {
            return z.f6174a;
        }
        return -1;
    }

    public int u(String str, int i) {
        b y = y(str);
        if (y == null) {
            return -1;
        }
        if (i < 0) {
            i = this.x.incrementAndGet();
            while (this.w.containsKey(Integer.valueOf(i))) {
                i = this.x.incrementAndGet();
            }
        } else if (i > 0) {
            if (this.w.containsKey(Integer.valueOf(i))) {
                return -1;
            }
            this.x.set(i);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.w, Integer.valueOf(i), new d(y, i));
        Logger.logI("multitask", "createRunningRecord, current runningTask = " + this.w, "0");
        return i;
    }

    public static c a() {
        return a.f6173a;
    }
}
