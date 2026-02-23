package com.xunmeng.pinduoduo.app_status;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.g;
import com.xunmeng.pinduoduo.util.h;
import com.xunmeng.pinduoduo.util.k;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static final CopyOnWriteArrayList<com.aimi.android.common.g.a> h = new CopyOnWriteArrayList<>();
    private static boolean i = false;
    private static final com.aimi.android.common.g.a j = new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.app_status.c.1
        @Override // com.aimi.android.common.g.a
        public void onAppBackground() {
            c.e(2);
        }

        @Override // com.aimi.android.common.g.a
        public void onAppExit() {
            c.e(4);
        }

        @Override // com.aimi.android.common.g.a
        public void onAppFront() {
            c.e(3);
        }

        @Override // com.aimi.android.common.g.a
        public void onAppStart() {
            c.e(1);
        }
    };
    private static Boolean k;

    public static void b(f fVar) {
        if (fVar == null) {
            return;
        }
        if (com.aimi.android.common.build.b.i()) {
            if (!com.aimi.android.common.g.c.d()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072hb", "0");
                fVar.b(h.c(NewBaseApplication.getContext()));
                return;
            }
            fVar.b(!com.aimi.android.common.g.c.f().g());
        } else if (!g.g()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072hc", "0");
            g.e(fVar);
        } else {
            fVar.b(g.f().b);
        }
    }

    public static void c(com.aimi.android.common.g.a aVar) {
        if (aVar == null) {
            return;
        }
        if (!i) {
            i = true;
            if (com.aimi.android.common.build.b.i()) {
                com.aimi.android.common.g.c.c(j);
            } else {
                g.d(j);
            }
        }
        CopyOnWriteArrayList<com.aimi.android.common.g.a> copyOnWriteArrayList = h;
        if (copyOnWriteArrayList.contains(aVar)) {
            return;
        }
        copyOnWriteArrayList.add(aVar);
    }

    public static void d(com.aimi.android.common.g.a aVar) {
        h.remove(aVar);
    }

    public static void e(int i2) {
        com.aimi.android.common.g.a next;
        CopyOnWriteArrayList<com.aimi.android.common.g.a> copyOnWriteArrayList = h;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator<com.aimi.android.common.g.a> it = copyOnWriteArrayList.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            next.onAppExit();
                        }
                    } else {
                        next.onAppFront();
                    }
                } else {
                    next.onAppBackground();
                }
            } else {
                next.onAppStart();
            }
        }
    }

    public static boolean g() {
        if (k == null) {
            boolean z = false;
            k = Boolean.valueOf((com.xunmeng.pinduoduo.e.e.c("ab_app_status_init_error_report_6160", false) || NewAppConfig.debuggable()) ? true : true);
        }
        return p.g(k);
    }

    private static boolean m() {
        ActivityManager activityManager;
        Context context = NewBaseApplication.b;
        if (context != null && (activityManager = (ActivityManager) l.P(context, "activity")) != null) {
            String F = l.F(context);
            List<ActivityManager.RunningAppProcessInfo> list = null;
            try {
                list = activityManager.getRunningAppProcesses();
            } catch (Exception e) {
                Logger.e("AppStatusManager", "get getRunningAppProcesses is error", e);
            }
            if (list != null && !list.isEmpty()) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) V.next();
                    if (TextUtils.equals(runningAppProcessInfo.processName, F) && runningAppProcessInfo.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean a() {
        l();
        if (!com.aimi.android.common.build.b.i() && !g.g()) {
            boolean m = m();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072gU\u0005\u0007%b", "0", Boolean.valueOf(m));
            return m;
        } else if (com.aimi.android.common.build.b.i()) {
            if (com.aimi.android.common.g.c.f().g()) {
                return false;
            }
            return true;
        } else {
            return g.f().b;
        }
    }

    public static void f(com.aimi.android.common.g.e eVar) {
        com.aimi.android.common.g.c.f().j(eVar);
    }

    private static void l() {
        if (!g()) {
            return;
        }
        if (com.aimi.android.common.build.b.i() && !com.aimi.android.common.g.c.d()) {
            Throwable th = new Throwable("isAppBackground in main process  before AppStatusManager");
            Logger.i("AppStatusManager", "track is ", th);
            k.c(th);
        } else if (!com.aimi.android.common.build.b.i() && !g.g()) {
            Throwable th2 = new Throwable("isAppBackground int other process before AppStatusManager");
            Logger.i("AppStatusManager", "other process track is", th2);
            k.c(th2);
        }
    }
}
