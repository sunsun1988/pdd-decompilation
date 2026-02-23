package com.xunmeng.pinduoduo.ut.b;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.e.e;
import com.xunmeng.pinduoduo.ut.util.Utils;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public final class b {
    private static boolean b;
    private static boolean c;

    public static void a(Activity activity, a aVar, boolean z, boolean z2) {
        boolean z3 = false;
        if (e.c("ab_manu_user_trace_6030", false) && !e.c("ab_manu_user_trace_disable_new_6110", false)) {
            try {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075uV", "0");
                e(activity, aVar, z, z2);
            } catch (Throwable th) {
                Logger.e("Pdd.UTStartUpHelper", "failed to handle manu app start new", th);
            }
        } else if (e.c("ab_manu_user_trace_5950", false)) {
            try {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075uW", "0");
                d(activity, aVar, z, z2);
            } catch (Throwable th2) {
                Logger.e("Pdd.UTStartUpHelper", "failed to handle manu app start", th2);
            }
        } else {
            if (z2) {
                if (!z) {
                    MessageCenter.getInstance().send(new Message0(BotMessageConstants.APP_START));
                    z3 = true;
                } else {
                    aVar.b(true, 0);
                }
            }
            if (Utils.g(activity, z3)) {
                Map<String, String> b2 = aVar.b(true, aVar.c());
                if (Utils.d() && !b) {
                    b = true;
                    com.xunmeng.pinduoduo.ut.a.b().c(b2);
                }
                if (b2 != null) {
                    String str = (String) l.h(b2, "boot_url");
                    if (!TextUtils.isEmpty(str)) {
                        com.xunmeng.pinduoduo.ut.a.b().d(b2);
                        RouterService.getInstance().setLastBootUrl(str);
                    }
                }
                com.xunmeng.pinduoduo.ut.a.b().e(b2);
            }
        }
    }

    private static boolean i(Activity activity, boolean z) {
        Activity activity2;
        Logger.logI("Pdd.UTStartUpHelper", "check user trace, isFromSplash: " + z + ", activity: " + activity, "0");
        List<SoftReference<Activity>> j = com.xunmeng.pinduoduo.util.a.f().j();
        int i = 0;
        for (int i2 = 0; i2 < l.u(j); i2++) {
            SoftReference softReference = (SoftReference) l.y(j, i2);
            if (softReference == null) {
                activity2 = null;
            } else {
                activity2 = (Activity) softReference.get();
            }
            if (activity2 != null) {
                if (!activity2.isFinishing() && (Build.VERSION.SDK_INT < 17 || !activity2.isDestroyed())) {
                    if (activity == activity2) {
                        break;
                    }
                    i++;
                } else {
                    Logger.logI("Pdd.UTStartUpHelper", "skip finishing activity: " + activity2, "0");
                }
            }
        }
        int i3 = com.xunmeng.pinduoduo.util.a.f().i();
        Logger.logI("Pdd.UTStartUpHelper", "activityNum: " + i3 + ", activityIndex: " + i, "0");
        if (i != 0 || z) {
            return false;
        }
        return true;
    }

    private static void d(Activity activity, a aVar, boolean z, boolean z2) {
        boolean z3;
        int g = g(aVar.d());
        Logger.logI("Pdd.UTStartUpHelper", "page stack index: " + g + ", isTaskRoot: " + z2, "0");
        if (g == 0) {
            if (f(aVar.d())) {
                com.xunmeng.pinduoduo.ut.a.b().f(aVar.b(false, aVar.c()));
                c = true;
            } else if (z2) {
                if (!z) {
                    MessageCenter.getInstance().send(new Message0(BotMessageConstants.APP_START));
                    z3 = true;
                } else {
                    aVar.b(true, 0);
                    c = false;
                }
            } else {
                c = false;
            }
            z3 = false;
        } else {
            if (g == 1) {
                PageStack h = h();
                if (h != null && f(h) && c) {
                    MessageCenter.getInstance().send(new Message0(BotMessageConstants.APP_START));
                    z3 = true;
                } else {
                    c = false;
                }
            }
            z3 = false;
        }
        if (z3) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075vg", "0");
            c = false;
            Map<String, String> b2 = aVar.b(true, aVar.c());
            if (Utils.d() && !b) {
                b = true;
                com.xunmeng.pinduoduo.ut.a.b().c(b2);
            }
            if (b2 != null) {
                String str = (String) l.h(b2, "boot_url");
                if (!TextUtils.isEmpty(str)) {
                    com.xunmeng.pinduoduo.ut.a.b().d(b2);
                    RouterService.getInstance().setLastBootUrl(str);
                }
            }
            com.xunmeng.pinduoduo.ut.a.b().e(b2);
        }
    }

    private static void e(Activity activity, a aVar, boolean z, boolean z2) {
        boolean z3;
        int g = g(aVar.d());
        Logger.logI("Pdd.UTStartUpHelper", "page stack index: " + g + ", isTaskRoot: " + z2, "0");
        if (g < 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075vw", "0");
            g = 0;
        }
        if (g == 0) {
            if (f(aVar.d())) {
                com.xunmeng.pinduoduo.ut.a.b().f(aVar.b(false, aVar.c()));
                c = true;
            } else if (i(activity, z)) {
                MessageCenter.getInstance().send(new Message0(BotMessageConstants.APP_START));
                z3 = true;
            } else {
                aVar.b(true, 0);
                c = false;
            }
            z3 = false;
        } else {
            if (g == 1) {
                PageStack h = h();
                if (h != null && f(h) && c) {
                    MessageCenter.getInstance().send(new Message0(BotMessageConstants.APP_START));
                    z3 = true;
                } else {
                    c = false;
                }
            }
            z3 = false;
        }
        if (z3) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075vg", "0");
            c = false;
            Map<String, String> b2 = aVar.b(true, aVar.c());
            if (Utils.d() && !b) {
                b = true;
                com.xunmeng.pinduoduo.ut.a.b().c(b2);
            }
            if (b2 != null) {
                String str = (String) l.h(b2, "boot_url");
                if (!TextUtils.isEmpty(str)) {
                    com.xunmeng.pinduoduo.ut.a.b().d(b2);
                    RouterService.getInstance().setLastBootUrl(str);
                }
            }
            com.xunmeng.pinduoduo.ut.a.b().e(b2);
        }
    }

    private static boolean f(PageStack pageStack) {
        String pageUrl = pageStack.getPageUrl();
        if (TextUtils.isEmpty(pageUrl)) {
            return false;
        }
        Logger.logI("Pdd.UTStartUpHelper", "check manu ut with url: " + pageUrl, "0");
        Uri a2 = r.a(pageUrl);
        if (!a2.isHierarchical()) {
            return false;
        }
        return l.S("true", q.a(a2, "_manu_special_ut"));
    }

    private static int g(PageStack pageStack) {
        List<PageStack> b2 = com.xunmeng.pinduoduo.api_router.a.a.b();
        int indexOf = b2.indexOf(pageStack);
        if (indexOf <= 0) {
            return indexOf;
        }
        int i = indexOf;
        for (int i2 = 0; i2 < indexOf; i2++) {
            if (((PageStack) l.y(b2, i2)).finished) {
                i--;
            }
        }
        return i;
    }

    private static PageStack h() {
        Iterator V = l.V(com.xunmeng.pinduoduo.api_router.a.a.b());
        while (V.hasNext()) {
            PageStack pageStack = (PageStack) V.next();
            if (!pageStack.finished) {
                return pageStack;
            }
        }
        return null;
    }
}
