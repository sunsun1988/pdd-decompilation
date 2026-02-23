package com.xunmeng.pinduoduo.web_util;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l {
    public static void a(Page page, String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.t()) && page != null && !TextUtils.isEmpty(str)) {
            Map<String, Object> z = page.v().z();
            if (!z.containsKey("interceptor_files")) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(z, "interceptor_files", new CopyOnWriteArrayList());
            }
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(z, "interceptor_files");
            if (h instanceof List) {
                ((List) h).add(str);
            }
        }
    }

    public static void b(Page page, String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.t()) && page != null && !TextUtils.isEmpty(str)) {
            Map<String, Object> z = page.v().z();
            if (!z.containsKey("share_image_urls")) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(z, "share_image_urls", new CopyOnWriteArrayList());
            }
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(z, "share_image_urls");
            if (h instanceof List) {
                ((List) h).add(str);
            }
        }
    }

    public static void c(Page page) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.t()) && page != null) {
            Map<String, Object> z = page.v().z();
            if (z.containsKey("interceptor_files")) {
                Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(z, "interceptor_files");
                if (h instanceof List) {
                    ((List) h).clear();
                }
            }
            if (z.containsKey("share_image_urls")) {
                Object h2 = com.xunmeng.pinduoduo.aop_defensor.l.h(z, "share_image_urls");
                if (h2 instanceof List) {
                    ((List) h2).clear();
                }
            }
        }
    }

    public static List<String> d(Page page) {
        if (!com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.t())) {
            return null;
        }
        Map<String, Object> z = page.v().z();
        if (z.containsKey("interceptor_files")) {
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(z, "interceptor_files");
            if (h instanceof List) {
                return (List) h;
            }
        }
        return null;
    }

    public static List<String> e(Page page) {
        if (!com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.t())) {
            return null;
        }
        Map<String, Object> z = page.v().z();
        if (z.containsKey("share_image_urls")) {
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(z, "share_image_urls");
            if (h instanceof List) {
                return (List) h;
            }
        }
        return null;
    }

    public static int f(Page page) {
        Map<String, Object> z = page.v().z();
        if (z.containsKey("share_image_urls")) {
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(z, "share_image_urls");
            if (h instanceof List) {
                return com.xunmeng.pinduoduo.aop_defensor.l.u((List) h);
            }
        }
        return 0;
    }
}
