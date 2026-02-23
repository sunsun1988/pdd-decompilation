package com.xunmeng.pinduoduo.fastjs.b;

import com.aimi.android.common.util.n;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.fastjs.utils.q;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static final boolean f = h.g(m.j().y("mc_enable_delete_x5_core_safe_5810", "false"));
    private static final boolean g = h.g(m.j().y("mc_enable_delete_x5_core_risk_5820", "false"));
    private static final boolean h = h.g(m.j().y("mc_enable_delete_all_web_data_5830", "false"));

    public static void b() {
        if (f) {
            j();
            l();
        }
    }

    public static void c() {
        if (!h) {
            return;
        }
        File filesDir = NewBaseApplication.c().getFilesDir();
        if (filesDir != null && l.G(filesDir)) {
            String absolutePath = filesDir.getParentFile().getAbsolutePath();
            Iterator V = l.V(Arrays.asList("app_x5webview", "cache" + File.separator + "meco_webview_meco", "cache" + File.separator + "WebView", "files" + File.separator + "webviewCache"));
            while (V.hasNext()) {
                String str = (String) V.next();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073nL\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(q.b(new File(absolutePath + File.separator + str))));
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073nM", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073nJ", "0");
    }

    public static void d() {
        if (!h) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073oo", "0");
        } else if (!k()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073op", "0");
        } else {
            m(new String[]{"app_tbs", "app_tbs_64"});
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073oq", "0");
        }
    }

    private static void i() {
        if (g && k()) {
            m(new String[]{"app_tbs_64"});
        }
    }

    private static void m(String[] strArr) {
        File filesDir;
        if (strArr != null && strArr.length > 0 && (filesDir = NewBaseApplication.c().getFilesDir()) != null && l.G(filesDir)) {
            for (String str : strArr) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073pn\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(q.b(new File(filesDir.getParentFile().getAbsolutePath() + File.separator + str))));
            }
        }
    }

    public static void a() {
        b();
        i();
    }

    public static String e() {
        File filesDir = NewBaseApplication.c().getFilesDir();
        if (filesDir != null && l.G(filesDir)) {
            return filesDir.getParentFile().getAbsolutePath();
        }
        return null;
    }

    private static void j() {
        if (k()) {
            m(new String[]{"app_x5webview"});
        }
    }

    private static boolean k() {
        boolean z;
        if (FastJS.getWebViewKernelType() == FastJS.WebViewKernelType.MECO) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073os\u0005\u0007%b", "0", Boolean.valueOf(z));
        return z;
    }

    private static void l() {
        if (n.j()) {
            m(new String[]{"app_tbs"});
        }
    }
}
