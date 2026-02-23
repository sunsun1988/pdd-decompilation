package com.xunmeng.pinduoduo.aj;

import android.os.Build;
import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6178a;
    private static String f;
    private static String g;

    public static HashMap<String, String> b() {
        e c = d.c(new Object[0], null, f6178a, true, 22516);
        if (c.f1422a) {
            return (HashMap) c.b;
        }
        return e(true);
    }

    public static HashMap<String, String> c() {
        e c = d.c(new Object[0], null, f6178a, true, 22519);
        if (c.f1422a) {
            return (HashMap) c.b;
        }
        return e(false);
    }

    public static String d() {
        e c = d.c(new Object[0], null, f6178a, true, 22523);
        if (c.f1422a) {
            return (String) c.b;
        }
        int t = com.xunmeng.basiccomponent.connectivity.a.e.t();
        return h() + t + i();
    }

    public static HashMap<String, String> e(boolean z) {
        e c = d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, f6178a, true, 22524);
        if (c.f1422a) {
            return (HashMap) c.b;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, TitanApiRequest.CONTENT_TYPE, "application/json;charset=UTF-8");
        l.K(hashMap, "Referer", "Android");
        if (z) {
            String f2 = com.aimi.android.common.auth.b.f();
            if (!TextUtils.isEmpty(f2)) {
                l.K(hashMap, "AccessToken", f2);
            }
            String n = com.aimi.android.common.auth.b.n();
            if (!TextUtils.isEmpty(n)) {
                l.K(hashMap, "lat", n);
            }
        }
        if (com.aimi.android.common.auth.b.S()) {
            l.K(hashMap, "elder-flag", "1");
        }
        l.K(hashMap, "ETag", com.xunmeng.pinduoduo.basekit.a.b.b().e());
        return hashMap;
    }

    private static String h() {
        e c = d.c(new Object[0], null, f6178a, true, 22521);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (f == null) {
            synchronized (c.class) {
                if (f == null) {
                    f = "width=" + ScreenUtil.getDisplayWidth() + "&height=" + ScreenUtil.getDisplayHeight() + "&net=";
                    StringBuilder sb = new StringBuilder();
                    sb.append("frontString:");
                    sb.append(f);
                    Logger.logI("RequestHeader", sb.toString(), "0");
                }
            }
        }
        return f;
    }

    private static String i() {
        e c = d.c(new Object[0], null, f6178a, true, 22522);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (g == null) {
            synchronized (c.class) {
                if (g == null) {
                    g = "&brand=" + r.e(Build.BRAND) + "&model=" + r.e(Build.MODEL) + "&osv=" + Build.VERSION.RELEASE + "&appv=" + VersionUtils.getVersionName(NewBaseApplication.b) + "&pl=2";
                    StringBuilder sb = new StringBuilder();
                    sb.append("afterString:");
                    sb.append(g);
                    Logger.logI("RequestHeader", sb.toString(), "0");
                }
            }
        }
        return g;
    }
}
