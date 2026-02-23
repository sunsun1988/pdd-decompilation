package com.xunmeng.pinduoduo.event_impl.k;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.event.entity.Event;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static String b() {
        return com.xunmeng.pinduoduo.aj.b.f() + "/p.gif";
    }

    public static String a(Event event) {
        if (event.c()) {
            return com.xunmeng.pinduoduo.aj.b.e() + "/te.gif";
        }
        String str = (String) l.h(event.a(), "op");
        if (TextUtils.isEmpty(str)) {
            return com.xunmeng.pinduoduo.aj.b.e() + "/t.gif";
        }
        char c = 65535;
        int i = l.i(str);
        if (i != 3236390) {
            if (i != 3437289) {
                if (i == 94750088 && l.R(str, "click")) {
                    c = 1;
                }
            } else if (l.R(str, "perf")) {
                c = 0;
            }
        } else if (l.R(str, "impr")) {
            c = 2;
        }
        if (c != 0) {
            if (c != 1 && c != 2) {
                return com.xunmeng.pinduoduo.aj.b.e() + "/t.gif";
            } else if (event.a() != null && l.h(event.a(), "ad") != null) {
                return com.xunmeng.pinduoduo.aj.b.h() + "/t.gif";
            } else {
                return com.xunmeng.pinduoduo.aj.b.e() + "/t.gif";
            }
        }
        return b();
    }
}
