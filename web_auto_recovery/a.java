package com.xunmeng.pinduoduo.web_auto_recovery;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.apm.common.b.d;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web_auto_recovery.ANRBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile a e;
    private static volatile Boolean i;
    private static volatile Boolean j;

    /* renamed from: a  reason: collision with root package name */
    public Map<String, String> f26148a;
    private volatile ANRDowngradeConfig f;
    private volatile ANRBean k;
    private volatile boolean g = false;
    private volatile boolean h = false;
    private com.xunmeng.pinduoduo.mmkv.a l = com.xunmeng.pinduoduo.ag.a.f("WEB_ANR_DOWNGRADE_MODULE", "Web");

    private void w(ANRBean aNRBean, com.xunmeng.pinduoduo.apm.anr.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076cb", "0");
        if (aNRBean.infoList != null) {
            if (x(aNRBean.infoList, "com.tencent.tbs", this.f.x5DowngradeCount, this.f.x5DowngradeExpireDay * TimeUnit.DAYS.toMillis(1L)) & this.h) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000768W", "0");
                aNRBean.x5Downgrade = true;
                aNRBean.x5DowngradeTime = System.currentTimeMillis();
                aNRBean.x5DowngradeVersion = com.aimi.android.common.build.a.g;
                b.b(aVar, "x5_downgrade");
            }
            if (x(aNRBean.infoList, "com.xunmeng.pinduoduo.web.prerender.PreRenderFragmentManager", this.f.preRenderDowngradeCount, this.f.preRenderDowngradeExpireDay * TimeUnit.DAYS.toMillis(1L)) & this.g) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000768P", "0");
                aNRBean.preRenderDowngrade = true;
                aNRBean.preRenderDowngradeTime = System.currentTimeMillis();
                aNRBean.preRenderDowngradeVersion = com.aimi.android.common.build.a.g;
                b.b(aVar, "pre_render_downgrade");
            }
        }
        y(aNRBean);
    }

    public static synchronized a b() {
        a aVar;
        synchronized (a.class) {
            if (e == null) {
                synchronized (a.class) {
                    if (e == null) {
                        e = new a();
                    }
                }
            }
            aVar = e;
        }
        return aVar;
    }

    private ANRBean n() {
        if (this.k != null) {
            return this.k;
        }
        String b = this.l.b("MMKV_WEB_ANR_BEAN");
        if (TextUtils.isEmpty(b)) {
            return new ANRBean();
        }
        try {
            this.k = (ANRBean) JSONFormatUtils.fromJson(b, ANRBean.class);
            return this.k;
        } catch (Throwable th) {
            Logger.i("Uno.ANRDowngradeController", "initANRBean exception", th);
            return new ANRBean();
        }
    }

    private boolean o() {
        if (!this.g) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000768o", "0");
            return false;
        } else if (n() == null || !n().preRenderDowngrade) {
            return false;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000768P", "0");
            return true;
        }
    }

    private void q() {
        if (TextUtils.isEmpty(this.f.preRenderDowngradeAb)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000769t", "0");
            s();
            return;
        }
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s(this.f.preRenderDowngradeAb, false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000769u\u0005\u0007%s", "0", Boolean.valueOf(s));
        if (s) {
            this.g = true;
            r();
            return;
        }
        s();
    }

    private void s() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076a6", "0");
        ANRBean n = n();
        n.preRenderDowngrade = false;
        n.preRenderDowngradeTime = 0L;
        n.preRenderDowngradeVersion = 0;
        y(n);
    }

    private void t() {
        if (TextUtils.isEmpty(this.f.x5DowngradeAb)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000769t", "0");
            v();
            return;
        }
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s(this.f.x5DowngradeAb, false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076aQ\u0005\u0007%s", "0", Boolean.valueOf(s));
        if (s) {
            this.h = true;
            u();
            return;
        }
        v();
    }

    private void v() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076bw", "0");
        ANRBean n = n();
        n.x5Downgrade = false;
        n.x5DowngradeTime = 0L;
        n.x5DowngradeVersion = 0;
        y(n);
    }

    private void y(ANRBean aNRBean) {
        this.k = aNRBean;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076cP\u0005\u0007%s", "0", aNRBean);
        this.l.putString("MMKV_WEB_ANR_BEAN", JSONFormatUtils.toJson(aNRBean));
    }

    public boolean c() {
        if (i != null) {
            return p.g(i);
        }
        i = Boolean.valueOf(o());
        Logger.logI("Uno.ANRDowngradeController", "disablePreRender: " + i, "0");
        return p.g(i);
    }

    public void d(com.xunmeng.pinduoduo.apm.anr.a aVar) {
        if (aVar != null && aVar.f != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076by", "0");
            ANRBean.ANRInfo aNRInfo = new ANRBean.ANRInfo();
            aNRInfo.anrStack = aVar.f.toString();
            aNRInfo.anrTime = aVar.b;
            aNRInfo.versionCode = com.aimi.android.common.build.a.g;
            ANRBean n = n();
            if (n.infoList == null) {
                n.infoList = new ArrayList();
            }
            Iterator V = l.V(n.infoList);
            while (V.hasNext()) {
                if (((ANRBean.ANRInfo) V.next()).anrTime == aNRInfo.anrTime) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00076bI", "0");
                    return;
                }
            }
            l.C(n.infoList, 0, aNRInfo);
            while (l.u(n.infoList) > this.f.maxSaveAnrCount) {
                n.infoList.remove(l.u(n.infoList) - 1);
            }
            w(n, aVar);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076bx", "0");
    }

    private a() {
        m();
        if (this.f == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000768h", "0");
            return;
        }
        q();
        t();
        if (this.h || this.g) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000768i", "0");
            p();
        }
    }

    private void m() {
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("uno.anr_downgrade_config", null);
        if (TextUtils.isEmpty(y)) {
            return;
        }
        try {
            this.f = (ANRDowngradeConfig) JSONFormatUtils.fromJson(y, ANRDowngradeConfig.class);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000768n\u0005\u0007%s", "0", this.f);
        } catch (Throwable th) {
            Logger.i("Uno.ANRDowngradeController", "initConfig exception", th);
        }
    }

    private void p() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "ANRDowngradeController#initANRCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.web_auto_recovery.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.d(com.xunmeng.pinduoduo.apm.crash.core.a.l().L());
            }
        });
        com.xunmeng.pinduoduo.apm.crash.core.a.l().H(new com.xunmeng.pinduoduo.apm.b.a() { // from class: com.xunmeng.pinduoduo.web_auto_recovery.a.2
            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map<String, String> b() {
                return a.this.f26148a;
            }

            @Override // com.xunmeng.pinduoduo.apm.b.a
            public void c(com.xunmeng.pinduoduo.apm.anr.a aVar) {
                b.a(aVar);
                a.this.d(aVar);
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map d(Throwable th) {
                return d.b(this, th);
            }

            @Override // com.xunmeng.pinduoduo.apm.b.a
            public void e() {
                com.xunmeng.pinduoduo.apm.b.b.b(this);
            }
        });
    }

    private void r() {
        ANRBean n = n();
        if (n.preRenderDowngrade) {
            if (System.currentTimeMillis() - n.preRenderDowngradeTime > this.f.preRenderDowngradeExpireDay * TimeUnit.DAYS.toMillis(1L)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000769F", "0");
                b.c("pre_render_recovery", "expire");
                s();
            } else if (com.aimi.android.common.build.a.g != n.preRenderDowngradeVersion && this.f.preRenderVersionRefresh) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076a5\u0005\u0007%s", "0", n);
                b.c("pre_render_recovery", "upgrade");
                s();
            }
        }
    }

    private void u() {
        ANRBean n = n();
        if (n.x5Downgrade) {
            if (System.currentTimeMillis() - n.x5DowngradeTime > this.f.x5DowngradeExpireDay * TimeUnit.DAYS.toMillis(1L)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076aR", "0");
                b.c("x5_recovery", "expire");
                v();
            } else if (com.aimi.android.common.build.a.g != n.x5DowngradeTime && this.f.x5VersionRefresh) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076aY\u0005\u0007%s", "0", n);
                b.c("x5_recovery", "upgrade");
                v();
            }
        }
    }

    private boolean x(List<ANRBean.ANRInfo> list, String str, int i2, long j2) {
        Iterator V = l.V(list);
        int i3 = 0;
        while (V.hasNext()) {
            ANRBean.ANRInfo aNRInfo = (ANRBean.ANRInfo) V.next();
            if (!TextUtils.isEmpty(aNRInfo.anrStack) && aNRInfo.anrStack.contains(str) && aNRInfo.versionCode == com.aimi.android.common.build.a.g && System.currentTimeMillis() - aNRInfo.anrTime < j2) {
                i3++;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076cO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, Integer.valueOf(i3), Integer.valueOf(i2));
        if (i3 < i2) {
            return false;
        }
        return true;
    }
}
