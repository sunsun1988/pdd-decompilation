package com.xunmeng.pinduoduo.volantis;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.support.v4.app.Fragment;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.app_upgrade.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.c;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.quickcall.f;
import com.xunmeng.pinduoduo.common_upgrade.report.PatchRequestStatus;
import com.xunmeng.pinduoduo.common_upgrade.upgrade.bean.PatchUpgradeInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile a v;

    /* renamed from: a  reason: collision with root package name */
    public d f25243a;
    public Map<String, Object> b;
    public Context c;
    com.xunmeng.pinduoduo.volantis.a.a d = com.xunmeng.pinduoduo.volantis.a.a.a();
    public com.xunmeng.pinduoduo.common_upgrade.e.a e;
    public com.xunmeng.pinduoduo.common_upgrade.e.a f;
    private b w;
    private boolean x;

    public static a g(Context context) {
        if (v == null) {
            synchronized (a.class) {
                if (v == null) {
                    if (!(context instanceof Application)) {
                        context = context.getApplicationContext();
                    }
                    v = new a(context);
                }
            }
        }
        return v;
    }

    private void z(boolean z) {
        com.xunmeng.pinduoduo.common_upgrade.e.a aVar = this.e;
        if (aVar != null) {
            aVar.w(z);
        }
        com.xunmeng.pinduoduo.common_upgrade.e.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.w(z);
        }
    }

    public a h(b bVar) {
        if (this.x) {
            return this;
        }
        this.x = true;
        this.w = bVar;
        if (bVar != null) {
            this.e = (com.xunmeng.pinduoduo.common_upgrade.e.a) l.h(bVar.g(), 0);
            this.f = (com.xunmeng.pinduoduo.common_upgrade.e.a) l.h(bVar.g(), 3);
            this.f25243a = bVar.c();
        }
        y();
        return this;
    }

    public void i(Map<String, Object> map) {
        d dVar = this.f25243a;
        if (dVar != null) {
            dVar.g(map);
        }
    }

    public void k() {
        b bVar = this.w;
        if (bVar != null && bVar.g() != null && !this.w.g().isEmpty()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Upgrade, "Volantis#checkPatchUpgrade", new Runnable() { // from class: com.xunmeng.pinduoduo.volantis.a.1
                @Override // java.lang.Runnable
                public void run() {
                    long j;
                    long j2;
                    a.this.m();
                    String b = com.xunmeng.pinduoduo.common_upgrade.upgrade.a.a(a.this.c).b();
                    if (a.this.e != null) {
                        j = a.this.e.j();
                    } else {
                        j = 0;
                    }
                    if (a.this.f != null) {
                        j2 = a.this.f.j();
                    } else {
                        j2 = 0;
                    }
                    com.xunmeng.pinduoduo.volantis.b.a.a().b(b, j, j2, a.this.b, new QuickCall.b<List<PatchUpgradeInfo>>() { // from class: com.xunmeng.pinduoduo.volantis.a.1.1
                        @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                        public void onFailure(IOException iOException) {
                            Logger.e("Upgrade.Volantis", "[checkPatchUpgrade] failed!", iOException);
                            a.this.l(PatchRequestStatus.FAILED);
                        }

                        @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                        public void onResponse(f<List<PatchUpgradeInfo>> fVar) {
                            if (!fVar.c()) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00075yB", "0");
                                a.this.l(PatchRequestStatus.FAILED);
                                return;
                            }
                            List<PatchUpgradeInfo> h = fVar.h();
                            if (h == null) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00075yC", "0");
                                a.this.l(PatchRequestStatus.DATA_NULL);
                                return;
                            }
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00075yD\u0005\u0007%s", "0", h);
                            Iterator V = l.V(h);
                            while (V.hasNext()) {
                                PatchUpgradeInfo patchUpgradeInfo = (PatchUpgradeInfo) V.next();
                                if (patchUpgradeInfo != null) {
                                    if (patchUpgradeInfo.type == 0 && a.this.e != null) {
                                        a.this.e.x(patchUpgradeInfo);
                                        return;
                                    } else if (patchUpgradeInfo.type == 3 && a.this.f != null) {
                                        a.this.f.x(patchUpgradeInfo);
                                        return;
                                    }
                                }
                            }
                        }
                    });
                }
            });
        }
    }

    public void l(PatchRequestStatus patchRequestStatus) {
        com.xunmeng.pinduoduo.common_upgrade.e.a aVar = this.e;
        if (aVar != null) {
            aVar.y(patchRequestStatus, 0L);
        }
    }

    public void m() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075z0", "0");
        try {
            com.xunmeng.pinduoduo.common_upgrade.e.a aVar = this.e;
            if (aVar != null) {
                aVar.l();
            }
            com.xunmeng.pinduoduo.common_upgrade.e.a aVar2 = this.f;
            if (aVar2 != null) {
                aVar2.l();
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void n() {
        d dVar = this.f25243a;
        if (dVar != null) {
            dVar.f(false);
        }
    }

    public void o(Fragment fragment) {
        d dVar = this.f25243a;
        if (dVar != null) {
            dVar.e(new com.xunmeng.app_upgrade.f(fragment), null);
        }
    }

    public void p(Activity activity) {
        d dVar = this.f25243a;
        if (dVar != null) {
            dVar.e(new com.xunmeng.app_upgrade.f(activity), null);
        }
    }

    public boolean q(Activity activity, Map<String, String> map) {
        d dVar = this.f25243a;
        if (dVar != null && dVar.d(activity, map)) {
            return true;
        }
        return false;
    }

    public void s() {
        d dVar = this.f25243a;
        if (dVar != null) {
            dVar.c();
        }
    }

    public String t() {
        d dVar = this.f25243a;
        if (dVar != null) {
            return dVar.h();
        }
        return com.pushsdk.a.d;
    }

    public void u(boolean z) {
        com.xunmeng.pinduoduo.common_upgrade.e.a aVar = this.e;
        if (aVar != null) {
            aVar.v(z);
        }
        com.xunmeng.pinduoduo.common_upgrade.e.a aVar2 = this.f;
        if (aVar2 != null) {
            aVar2.v(z);
        }
    }

    private a(Context context) {
        this.c = context;
    }

    private void y() {
        boolean z;
        try {
            long d = c.c().e().d();
            long b = this.d.b();
            if (d != b) {
                z = true;
            } else {
                z = false;
            }
            if (this.w.f() != null) {
                this.w.f().e(z);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075yO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Long.valueOf(b), Long.valueOf(d));
            if (z) {
                this.d.c(d);
                z(true);
                d dVar = this.f25243a;
                if (dVar != null) {
                    dVar.b(true);
                    return;
                }
                return;
            }
            z(false);
            d dVar2 = this.f25243a;
            if (dVar2 != null) {
                dVar2.b(false);
            }
        } catch (RuntimeException e) {
            Logger.e("Upgrade.Volantis", "[initVolantis] init error", e);
            ThrowableExtension.printStackTrace(e);
        }
    }

    public boolean r(Fragment fragment, Map<String, String> map) {
        return q(fragment.getActivity(), map);
    }

    public void j(Map<String, Object> map) {
        this.b = map;
    }
}
