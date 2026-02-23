package com.xunmeng.pinduoduo.event.j;

import android.util.Pair;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static d j;

    private static d k() {
        d dVar = j;
        if (dVar != null) {
            return dVar;
        }
        synchronized (a.class) {
            if (j == null) {
                Class<? extends d> cls = com.xunmeng.pinduoduo.event.a.a().f;
                if (cls != null) {
                    try {
                        j = cls.newInstance();
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
                if (j == null) {
                    j = (d) com.xunmeng.pinduoduo.event.b.a.a(d.class);
                }
            }
        }
        return j;
    }

    public static void a(com.xunmeng.pinduoduo.event.entity.c cVar) {
        k().a(cVar);
    }

    public static void b(com.xunmeng.pinduoduo.event.entity.c cVar) {
        k().h(cVar);
    }

    public static void c(com.xunmeng.pinduoduo.event.entity.c cVar) {
        k().i(cVar.f());
    }

    public static List<? extends com.xunmeng.pinduoduo.event.entity.c> d(String str, int i, int i2, int i3) {
        return k().b(str, i, i2, i3);
    }

    public static Set<Pair<String, Integer>> e() {
        return k().c();
    }

    public static void f(List<String> list) {
        k().e(list);
    }

    public static void g(String str) {
        k().f(str);
    }

    public static void h(int i) {
        k().d(i);
    }

    public static int i() {
        return k().g();
    }
}
