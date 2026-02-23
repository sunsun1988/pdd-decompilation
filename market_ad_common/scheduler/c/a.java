package com.xunmeng.pinduoduo.market_ad_common.scheduler.c;

import android.content.ComponentName;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.g;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.h;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.o;
import com.xunmeng.pinduoduo.market_ad_common.tracker.f;
import com.xunmeng.pinduoduo.market_ad_common.tracker.i;
import com.xunmeng.pinduoduo.market_ad_common.tracker.k;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static a f = null;
    private static String g = "MRS.ImprManager";
    private volatile AtomicLong h = new AtomicLong(-1);
    private volatile AtomicLong i = new AtomicLong(-1);

    public static a a() {
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    f = new a();
                }
            }
        }
        return f;
    }

    private void k(com.xunmeng.pinduoduo.market_ad_common.scheduler.c cVar, g.d dVar, i iVar) {
        Logger.logI(g, "\u0005\u00073WW\u0005\u0007%s\u0005\u0007%s", "0", cVar.resourceType(), dVar);
        if (o.a().e(cVar) && dVar == null) {
            return;
        }
        this.i.set(System.currentTimeMillis());
        n(cVar, iVar, dVar);
    }

    private boolean l(int i) {
        if (com.aimi.android.common.build.a.f883a || com.xunmeng.pinduoduo.market_ad_common.scheduler.i.h()) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (this.h.get() > 0 && currentTimeMillis - this.h.get() < com.xunmeng.pinduoduo.market_ad_common.scheduler.i.r()) {
            com.xunmeng.pinduoduo.market_ad_common.tracker.b.a("ipr_control", 100002, null, i);
            return true;
        } else if (this.i.get() <= 0 || currentTimeMillis - this.h.get() >= com.xunmeng.pinduoduo.market_ad_common.scheduler.i.s()) {
            return false;
        } else {
            com.xunmeng.pinduoduo.market_ad_common.tracker.b.a("ipr_control", 100003, null, i);
            return true;
        }
    }

    private JSONObject m(i iVar) {
        JSONObject jSONObject = new JSONObject();
        ComponentName componentName = iVar.c;
        if (componentName == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("leave_app_pkg", componentName.getPackageName());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void b(i iVar) {
        if (l(iVar.f18073a)) {
            return;
        }
        if (iVar.b) {
            iVar.f18073a = 5;
        }
        f.a().b(new f.a(iVar.f18073a));
        iVar.x();
        c c = o.a().c(iVar);
        if (c == null) {
            return;
        }
        String str = g;
        Logger.logI(str, "  start impr  " + c, "0");
        iVar.y();
        com.xunmeng.pinduoduo.market_ad_common.scheduler.c cVar = (com.xunmeng.pinduoduo.market_ad_common.scheduler.c) l.y(c.a(), 0);
        if (cVar == null) {
            return;
        }
        h.c(cVar.resourceType());
        k(cVar, j(cVar, null, c), iVar);
    }

    public void d(int i) {
        long j;
        AtomicLong atomicLong = this.h;
        if (i == 100) {
            j = System.currentTimeMillis();
        } else {
            j = 0;
        }
        atomicLong.set(j);
    }

    private a() {
    }

    private g.d j(com.xunmeng.pinduoduo.market_ad_common.scheduler.c cVar, String str, c cVar2) {
        List<g.d> c;
        if (o.a().e(cVar) && (c = cVar2.c()) != null && !c.isEmpty()) {
            if (TextUtils.isEmpty(str)) {
                return (g.d) l.y(c, 0);
            }
            Iterator V = l.V(c);
            while (V.hasNext()) {
                g.d dVar = (g.d) V.next();
                if (TextUtils.equals(str, dVar.e())) {
                    return dVar;
                }
            }
        }
        return null;
    }

    private void n(com.xunmeng.pinduoduo.market_ad_common.scheduler.c cVar, i iVar, g.d dVar) {
        boolean z;
        String e;
        iVar.D();
        g.b bVar = new g.b(dVar, iVar.F());
        if (com.xunmeng.pinduoduo.market_ad_common.scheduler.i.f()) {
            String resourceType = cVar.resourceType();
            if (dVar == null) {
                e = com.pushsdk.a.d;
            } else {
                e = dVar.e();
            }
            bVar.c(c(resourceType, e));
        }
        if (com.xunmeng.pinduoduo.market_ad_common.scheduler.i.g()) {
            bVar.d(m(iVar));
        }
        int i = iVar.f18073a;
        k kVar = new k();
        if (dVar != null && !dVar.g()) {
            z = false;
        } else {
            z = true;
        }
        cVar.startImpr(bVar, i, kVar, new b(cVar, iVar, z));
    }

    public JSONObject c(String str, String str2) {
        JSONObject d;
        if (!com.xunmeng.pinduoduo.market_ad_common.scheduler.i.f() || !TextUtils.isEmpty(str2) || (d = com.xunmeng.pinduoduo.market_ad_common.scheduler.a.a.d(str)) == null || !d.has(com.xunmeng.pinduoduo.market_ad_common.scheduler.b.b.f18055a)) {
            return null;
        }
        return d.optJSONObject(com.xunmeng.pinduoduo.market_ad_common.scheduler.b.b.f18055a);
    }

    public void e() {
    }
}
