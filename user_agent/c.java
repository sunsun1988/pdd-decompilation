package com.xunmeng.pinduoduo.user_agent;

import android.os.Build;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.user_agent.d;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static String c;
    private static String d;
    private static String e;

    public static synchronized String a() {
        String str;
        String str2;
        synchronized (c.class) {
            if (TextUtils.isEmpty(c)) {
                long currentTimeMillis = System.currentTimeMillis();
                if (com.aimi.android.common.build.a.p) {
                    str2 = com.aimi.android.common.build.a.o + "_pdd_patch";
                } else {
                    str2 = com.aimi.android.common.build.a.o;
                }
                String versionName = VersionUtils.getVersionName(NewBaseApplication.getContext());
                boolean e2 = d.c.f25165a.e();
                c = "android " + b(e2) + " " + f(str2, versionName) + g();
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075uL\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", c, Boolean.valueOf(e2), Long.valueOf(currentTimeMillis2));
                HashMap hashMap = new HashMap();
                l.I(hashMap, "getPDDUserAgentByCustomCost", Long.valueOf(currentTimeMillis2));
                ITracker.cmtKV().G(10357L, null, hashMap);
            }
            str = c;
        }
        return str;
    }

    public static synchronized String b(boolean z) {
        synchronized (c.class) {
            if (z) {
                if (!TextUtils.isEmpty(d)) {
                    return d;
                }
            }
            if (!z && !TextUtils.isEmpty(e)) {
                return e;
            }
            String g = d.c.f25165a.g();
            if (!TextUtils.isEmpty(g)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075uQ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Build.VERSION.RELEASE, Build.MODEL, Build.ID, g);
                if (z) {
                    d = g;
                } else {
                    e = g;
                }
                return g;
            }
            String str = "Mozilla/5.0 (Linux; Android " + Build.VERSION.RELEASE + "; " + Build.MODEL + " Build/" + Build.ID + "; wv)";
            if (!z) {
                str = "Mozilla/5.0 (Linux; Android " + Build.VERSION.RELEASE + "; " + Build.MODEL + " Build/" + Build.ID + ")";
            }
            if (TextUtils.equals(Build.MODEL, "unknown") && d.c.f25165a.h()) {
                str = "Mozilla/5.0 (Linux; Android " + Build.VERSION.RELEASE + "; Build/" + Build.ID + "; wv)";
                if (!z) {
                    str = "Mozilla/5.0 (Linux; Android " + Build.VERSION.RELEASE + "; Build/" + Build.ID + ")";
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075vl\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), str);
            }
            StringBuilder sb = new StringBuilder();
            int m = l.m(str);
            for (int i = 0; i < m; i++) {
                char charAt = str.charAt(i);
                if (charAt > 31 && charAt < 127) {
                    sb.append(charAt);
                } else {
                    sb.append(h.h("\\u%04x", Integer.valueOf(charAt)));
                }
            }
            String sb2 = sb.toString();
            if (z) {
                d = sb2;
            } else {
                e = sb2;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075vm\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), sb2);
            return sb2;
        }
    }

    private static String f(String str, String str2) {
        String str3;
        if (com.aimi.android.common.build.a.q) {
            str3 = " app_type/lite";
        } else {
            str3 = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str)) {
            return " phh_android_version/" + str2 + " phh_android_channel/" + com.xunmeng.pinduoduo.basekit.a.b.b().c() + str3;
        }
        return " phh_android_version/" + str2 + " phh_android_build/" + str + " phh_android_channel/" + com.xunmeng.pinduoduo.basekit.a.b.b().c() + str3;
    }

    private static String g() {
        if (AbTest.instance().isFlowControl("ua_patch_version_4780", true)) {
            return " pversion/" + com.aimi.android.common.build.a.P;
        }
        return com.pushsdk.a.d;
    }
}
