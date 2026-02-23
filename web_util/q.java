package com.xunmeng.pinduoduo.web_util;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.util.ae;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class q {
    public static boolean A(Activity activity) {
        return activity != null && Build.VERSION.SDK_INT >= 24 && activity.isInMultiWindowMode();
    }

    public static int B(Page page) {
        if (page != null && page.i() != null) {
            View i = page.i();
            if (i instanceof FastJsWebView) {
                FastJsWebView fastJsWebView = (FastJsWebView) i;
                com.xunmeng.pinduoduo.fastjs.api.a.a H = H(fastJsWebView);
                if (fastJsWebView.getIWebView() != null && H != null) {
                    return H.f();
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076en", "0");
                return 0;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076eo", "0");
            return 0;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076em", "0");
        return 0;
    }

    public static int C(Page page) {
        if (page != null && page.i() != null) {
            View i = page.i();
            if (i instanceof FastJsWebView) {
                FastJsWebView fastJsWebView = (FastJsWebView) i;
                com.xunmeng.pinduoduo.fastjs.api.a.a H = H(fastJsWebView);
                if (fastJsWebView.getIWebView() != null && H != null) {
                    return H.g();
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076eq", "0");
                return 0;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076er", "0");
            return 0;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076ep", "0");
        return 0;
    }

    private static boolean G(Activity activity) {
        return activity != null && com.xunmeng.pinduoduo.basekit.c.f.d(activity) && RomOsUtil.u();
    }

    public static boolean b(Page page) {
        if (page == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076c6", "0");
            return false;
        }
        return page.w().k("IMMERSIVE_MODE", false);
    }

    public static boolean o(Page page) {
        if (page == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076dl", "0");
            return false;
        }
        Fragment l = page.l();
        if (l == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076dm", "0");
            return false;
        }
        return l.isResumed();
    }

    public static boolean p(Page page) {
        if (page != null && page.w() != null) {
            return page.w().k("PAGE_VISIBILE", false);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076dn", "0");
        return false;
    }

    public static boolean v(Page page) {
        View view;
        if (page == null) {
            return false;
        }
        if (page.O().a(1)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076dZ", "0");
            return false;
        } else if (page.w().k("IS_INSET_WEBVIEW", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076e0", "0");
            return true;
        } else {
            Fragment l = page.l();
            if (ae.a(l)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076ei", "0");
                return true;
            }
            if (l != null && (view = l.getView()) != null) {
                for (ViewParent parent = view.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                    if (parent instanceof ViewPager) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00076e0", "0");
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static boolean w(Page page) {
        if (page == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076ej", "0");
            return false;
        }
        return page.O().a(0);
    }

    public static int D(Page page) {
        if (page != null && page.v() != null) {
            return page.v().u();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076es", "0");
        return 0;
    }

    public static boolean E(Page page) {
        if (page != null && page.v() != null) {
            return page.v().v();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076eH", "0");
        return false;
    }

    public static String F(Page page) {
        if (page != null && page.n() != null) {
            if (TextUtils.equals(com.xunmeng.pinduoduo.fastjs.utils.m.f14942a, "MECO")) {
                return mecox.c.a.h();
            }
            return "system";
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076eI", "0");
        return "null";
    }

    private static com.xunmeng.pinduoduo.fastjs.api.a.a H(FastJsWebView fastJsWebView) {
        if (fastJsWebView == null) {
            return null;
        }
        return fastJsWebView.getIWebViewState();
    }

    public static double c(Context context) {
        if (context == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076c7", "0");
            return 0.0d;
        }
        return ScreenUtil.getStatusBarHeight(context) / ScreenUtil.getDisplayDensity();
    }

    public static double e(Context context, Activity activity) {
        if (activity != null) {
            return g(activity);
        }
        return c(context);
    }

    public static double f(Context context, Activity activity) {
        if (activity != null) {
            return h(activity);
        }
        return d(context);
    }

    public static double g(Activity activity) {
        int statusBarHeight;
        if (activity == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076cp", "0");
            return 0.0d;
        }
        if (G(activity)) {
            statusBarHeight = 0;
        } else {
            statusBarHeight = ScreenUtil.getStatusBarHeight(activity);
        }
        return statusBarHeight / ScreenUtil.getDisplayDensity();
    }

    public static double k(Page page) {
        if (page != null && page.i() != null) {
            return page.i().getMeasuredWidth() / ScreenUtil.getDisplayDensity();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076cJ", "0");
        return 0.0d;
    }

    public static double l(Page page) {
        if (page != null && page.i() != null) {
            return page.i().getMeasuredHeight() / ScreenUtil.getDisplayDensity();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076cK", "0");
        return 0.0d;
    }

    public static double m(Page page) {
        if (page != null && page.i() != null) {
            int[] iArr = new int[2];
            page.i().getLocationOnScreen(iArr);
            return iArr[0] / ScreenUtil.getDisplayDensity();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076d0", "0");
        return 0.0d;
    }

    public static double n(Page page) {
        if (page != null && page.i() != null) {
            int[] iArr = new int[2];
            page.i().getLocationOnScreen(iArr);
            return iArr[1] / ScreenUtil.getDisplayDensity();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076d0", "0");
        return 0.0d;
    }

    public static int q(Page page) {
        if (page != null && page.E() != null) {
            return page.E().i();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076do", "0");
        return 0;
    }

    public static boolean r(Page page) {
        if (page == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076dp", "0");
            return false;
        }
        return page.E().g();
    }

    public static String s(Page page) {
        if (page != null && page.v() != null) {
            return page.v().G() ? "1" : "0";
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076dq", "0");
        return "0";
    }

    public static boolean t(Page page) {
        if (page != null && (!v(page) || u(page))) {
            return true;
        }
        return false;
    }

    public static String x(Page page) {
        if (page != null && page.v() != null) {
            return page.v().Y();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076ek", "0");
        return "null";
    }

    public static String z(Page page) {
        if (page == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076el", "0");
            return "DEFAULT";
        }
        return page.w().n("PAGE_SCENE", "DEFAULT");
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076bO", "0");
            return false;
        }
        return str.contains("_pdd_fs=1");
    }

    public static double d(Context context) {
        return c(context) + 46.0d;
    }

    public static double h(Activity activity) {
        return g(activity) + 46.0d;
    }

    public static double i() {
        return ScreenUtil.getDisplayWidth() / ScreenUtil.getDisplayDensity();
    }

    public static double j() {
        return ScreenUtil.getDisplayHeight() / ScreenUtil.getDisplayDensity();
    }

    public static boolean u(Page page) {
        if (!page.w().k("IS_FAKE_ISOLATE", false)) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076dF", "0");
        return true;
    }

    public static boolean y() {
        return com.xunmeng.pinduoduo.fastjs.utils.e.d();
    }
}
