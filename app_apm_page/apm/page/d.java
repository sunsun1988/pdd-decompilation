package com.xunmeng.pinduoduo.app_apm_page.apm.page;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.PageReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static void e(Context context, String str, Map<String, Long> map) {
        f(context, str, map, true);
    }

    private static Long l(long j) {
        return m(j, false);
    }

    public static void a(String str, Map<String, Float> map) {
        c(10178L, str, null, map);
    }

    public static void b(String str, Map<String, String> map, Map<String, Float> map2) {
        c(10178L, str, map, map2);
    }

    public static void f(Context context, String str, Map<String, Long> map, boolean z) {
        g(context, str, map, z, com.pushsdk.a.d);
    }

    private static void i(String str, Map<String, Float> map) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"module_name\":\"");
        sb.append(str);
        sb.append("\"");
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            sb.append(",");
            sb.append("\"");
            sb.append(entry.getKey());
            sb.append("\":");
            sb.append(entry.getValue());
        }
        sb.append("}");
        PLog.logI("apm_page_cost_time", sb.toString(), "0");
    }

    private static List<Long> j(Map<String, Long> map) {
        long j;
        long h = h(map, "unified_router", 0L);
        int m = l.m(String.valueOf(System.currentTimeMillis()));
        if (h >= 0 && m == l.m(String.valueOf(h))) {
            j = h;
        } else {
            j = 0;
        }
        long h2 = h(map, "page_display", 0L) - j;
        long h3 = h(map, "start_request", 0L) - j;
        long h4 = h(map, "end_request", 0L) - j;
        long h5 = h(map, "start_render", 0L) - j;
        long h6 = h(map, "end_render", 0L) - j;
        long h7 = h(map, "end_render_without_image", 0L) - j;
        long h8 = h(map, "end_render_with_image", 0L) - j;
        long h9 = h(map, "server_time", 0L);
        if (!k(h7) && !k(h8)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(l(h));
            arrayList.add(l(h2));
            arrayList.add(l(h3));
            arrayList.add(l(h4));
            arrayList.add(l(h5));
            arrayList.add(l(h6));
            arrayList.add(m(h7, true));
            arrayList.add(m(h8, true));
            arrayList.add(l(h9));
            return arrayList;
        }
        return null;
    }

    private static boolean k(long j) {
        if (j < 0) {
            return true;
        }
        return false;
    }

    private static Long m(long j, boolean z) {
        if (z && j <= 0) {
            throw new IllegalArgumentException("value is " + j);
        }
        return Long.valueOf(j);
    }

    public static void c(long j, String str, Map<String, String> map, Map<String, Float> map2) {
        if (!TextUtils.isEmpty(str) && map2 != null && l.M(map2) > 0) {
            String str2 = "page_render_time_" + str;
            if (NewAppConfig.debuggable() || com.xunmeng.pinduoduo.bridge.a.e()) {
                i(str2, map2);
            }
            if (map == null) {
                map = new HashMap<>(3);
            }
            l.I(map, "module_name", str2);
            if (com.aimi.android.common.build.a.p) {
                l.I(map, "is_patch_apk", "1");
            } else {
                l.I(map, "is_patch_apk", "0");
            }
            if (j <= 0) {
                j = 10178;
            }
            com.aimi.android.common.cmt.a.a().C(j, map, map2);
        }
    }

    public static void d(String str, Map<String, Float> map, String str2) {
        if (!TextUtils.isEmpty(str) && map != null && l.M(map) != 0) {
            try {
                if (NewAppConfig.debuggable()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071ZG\u0005\u0007%s\u0005\u0007%s", "0", str, map.toString());
                }
                HashMap hashMap = new HashMap();
                for (Map.Entry<String, Float> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Float value = entry.getValue();
                    if (value != null && !TextUtils.isEmpty(key)) {
                        if ("no_pic".equals(key)) {
                            key = "end_render_without_image";
                        } else if ("has_pic".equals(key)) {
                            key = "end_render_with_image";
                        }
                        hashMap.put(key, Long.valueOf(value.longValue()));
                    }
                }
                g(null, str, hashMap, false, str2);
            } catch (Exception e) {
                Logger.e("apm_page_cost_time", e);
            }
        }
    }

    public static void g(Context context, String str, Map<String, Long> map, boolean z, String str2) {
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071ZJ", "0");
            return;
        }
        try {
            List<Long> j = j(map);
            if (j == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u000720d\u0005\u0007%s", "0", str);
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u000720e\u0005\u0007%s\u0005\u0007%s", "0", str, j.toString());
            PageReportParams.a i = new PageReportParams.a().h(PageReportParams.PageType.APP_PAGE).f(str).i(j);
            if (!TextUtils.isEmpty(str2)) {
                i.g(str2);
            }
            ITracker.PMMReport().pageReport(i.j());
        } catch (Exception e) {
            Logger.e("apm_page_cost_time", e);
        }
    }

    public static long h(Map<String, Long> map, String str, long j) {
        Long l = (Long) l.h(map, str);
        if (l == null) {
            return j;
        }
        return p.c(l);
    }
}
