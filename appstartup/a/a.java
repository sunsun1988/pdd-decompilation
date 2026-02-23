package com.xunmeng.pinduoduo.appstartup.a;

import android.app.Application;
import android.app.PddActivityThread;
import android.os.Build;
import com.aimi.android.common.util.n;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a(Map<String, String> map) {
        Application currentApplication = PddActivityThread.currentApplication();
        l.I(map, "channel", com.xunmeng.pinduoduo.basekit.a.b.b().c());
        l.I(map, "is_lite", String.valueOf(com.aimi.android.common.build.a.q));
        l.I(map, "interval_version", com.aimi.android.common.build.a.n);
        l.I(map, "android_os", Build.VERSION.RELEASE);
        if (RomOsUtil.a()) {
            l.I(map, "is_harmonyos", String.valueOf(RomOsUtil.u()));
        }
        l.I(map, "apk_arch", String.valueOf(n.k(currentApplication)));
        l.I(map, "patch_version", String.valueOf(com.aimi.android.common.build.a.P));
        l.I(map, "manufacturer", Build.MANUFACTURER.toLowerCase());
        l.I(map, "sdk_int", String.valueOf(Build.VERSION.SDK_INT));
        l.I(map, "market_model", com.xunmeng.pinduoduo.basekit.commonutil.c.b());
        l.I(map, "pre_pkg_type", com.xunmeng.pinduoduo.f.a.c.a());
        if (com.aimi.android.common.build.a.q) {
            if (com.aimi.android.common.build.a.s) {
                l.I(map, "current_pkg_type", "tiny_plugin_lite");
                return;
            } else {
                l.I(map, "current_pkg_type", "is_lite");
                return;
            }
        }
        l.I(map, "current_pkg_type", "is_main");
    }
}
