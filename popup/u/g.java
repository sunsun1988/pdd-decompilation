package com.xunmeng.pinduoduo.popup.u;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.util.ac;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    public static com.xunmeng.pinduoduo.clipboard.a a(List<Pattern> list) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vN", "0");
        com.xunmeng.pinduoduo.clipboard.d dVar = new com.xunmeng.pinduoduo.clipboard.d();
        if (!ac.a(list)) {
            dVar.f13338a = list;
        }
        com.xunmeng.pinduoduo.clipboard.c c = com.xunmeng.pinduoduo.clipboard.f.c(e(), dVar, "uni_popup_caller");
        if (c == null) {
            return null;
        }
        return c.a();
    }

    public static void b(List<Pattern> list, com.xunmeng.pinduoduo.clipboard.manager.d dVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vZ", "0");
        com.xunmeng.pinduoduo.clipboard.d dVar2 = new com.xunmeng.pinduoduo.clipboard.d();
        if (!ac.a(list)) {
            dVar2.f13338a = list;
        }
        com.xunmeng.pinduoduo.clipboard.f.e(e(), dVar, dVar2, "uni_popup_caller");
    }

    public static com.xunmeng.pinduoduo.popup.d.b.a d(com.xunmeng.pinduoduo.clipboard.a aVar) {
        com.xunmeng.pinduoduo.popup.d.b.a aVar2 = new com.xunmeng.pinduoduo.popup.d.b.a();
        if (aVar != null) {
            aVar2.f(aVar.i());
            aVar2.b(String.valueOf(aVar.k()));
            aVar2.d(aVar.h());
            aVar2.h(aVar.f13330a);
        }
        return aVar2;
    }

    public static com.xunmeng.pinduoduo.clipboard.b e() {
        return new com.xunmeng.pinduoduo.clipboard.b(true, false, -1L);
    }

    public static String c() {
        String str;
        com.xunmeng.pinduoduo.clipboard.c b = com.xunmeng.pinduoduo.clipboard.f.b(e(), new com.xunmeng.pinduoduo.clipboard.d(), "uni_popup_caller");
        if (b == null) {
            return com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.clipboard.a a2 = b.a();
        if (a2 != null) {
            str = a2.f13330a;
        } else {
            str = null;
        }
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }
}
