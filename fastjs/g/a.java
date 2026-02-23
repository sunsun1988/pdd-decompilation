package com.xunmeng.pinduoduo.fastjs.g;

import android.text.TextUtils;
import com.android.meco.base.utils.h;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "try_down_load");
        d(hashMap, null, null);
    }

    public static void b(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (TextUtils.isEmpty(str3)) {
            str3 = "0.0.0";
        }
        l.I(hashMap, "component_version", str3);
        l.I(hashMap, "type", "vita_fetch_result");
        l.I(hashMap, "result", str);
        l.I(hashMap2, Consts.ERROR_MSG, str2);
        d(hashMap, hashMap2, null);
    }

    public static void c() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "download_success");
        d(hashMap, null, null);
    }

    private static void d(Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
        if (map == null) {
            map = new HashMap<>();
        }
        Map<String, String> map4 = map;
        l.I(map4, "meco_is_ready", String.valueOf(mecox.c.a.d()));
        l.I(map4, "foreground", String.valueOf(com.xunmeng.pinduoduo.aa.a.a().d()));
        l.I(map4, "start_by_user", String.valueOf(com.aimi.android.common.build.b.v()));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073qA\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", 11036, h.a(map4), h.a(map2), h.a(map3));
        com.aimi.android.common.cmt.a.a().E(11036L, map4, map2, map3);
    }
}
