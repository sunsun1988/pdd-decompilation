package com.xunmeng.pinduoduo.pddmap.e;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a {
    private static boolean h;
    private static c i = new b();
    private static HashMap<String, String> j = new HashMap<>();

    public static void c(String str, String str2) {
        l.K(j, str, str2);
    }

    public static void d(String str, String str2) {
        c cVar;
        if (h && (cVar = i) != null) {
            cVar.c(str, str2);
        }
    }

    public static void e(String str, float f) {
        c cVar;
        if (h && (cVar = i) != null) {
            cVar.d(str, f);
        }
    }

    public static void f() {
        if (h && i != null) {
            for (Map.Entry<String, String> entry : j.entrySet()) {
                i.c(entry.getKey(), entry.getValue());
            }
            i.e();
        }
    }

    public static void g() {
        j.clear();
        c cVar = i;
        if (cVar != null) {
            cVar.f();
        }
    }

    public static void a(boolean z) {
        h = z;
    }

    public static void b(c cVar) {
        i = cVar;
    }
}
