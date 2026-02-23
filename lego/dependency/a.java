package com.xunmeng.pinduoduo.lego.dependency;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.lego.v8.core.ag;
import com.xunmeng.pinduoduo.lego.v8.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;
import xmg.mobilebase.lego.c_m2.bridge.OpCaller;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static j i;
    private static volatile boolean j;
    private static Class<? extends c> k;

    public static j g() {
        if (!j) {
            Class<? extends c> cls = k;
            if (cls != null) {
                try {
                    cls.newInstance().a();
                } catch (Exception unused) {
                }
            }
            j = true;
        }
        j jVar = i;
        if (jVar != null) {
            return jVar;
        }
        PLog.e("Lego-Dependency", "依赖未注入！！！", new IllegalStateException("依赖未注入！！！"));
        throw new IllegalStateException("依赖未注入！！！");
    }

    public static void h(j jVar) {
        i = jVar;
        j = true;
    }

    private static void l() {
        k = com.xunmeng.pinduoduo.lego.util.a.class;
    }

    public static void d(i iVar) {
        ar.p(iVar.a());
        OpCaller.setM2FuncManager(iVar.a());
    }

    public static void a(h hVar) {
        com.xunmeng.pinduoduo.lego.v8.core.c.ax(hVar);
    }

    public static void b(d dVar) {
        com.xunmeng.pinduoduo.lego.v8.core.c.ay(dVar);
    }

    public static void c(b bVar) {
        ag.c(bVar);
    }

    public static void e(g gVar) {
        ah.b(gVar);
    }

    public static void f(f fVar) {
        com.xunmeng.pinduoduo.lego.v8.core.c.aA(fVar);
    }

    static {
        l();
    }
}
