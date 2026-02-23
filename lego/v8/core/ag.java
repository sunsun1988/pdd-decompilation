package com.xunmeng.pinduoduo.lego.v8.core;

import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.ai;
import com.xunmeng.pinduoduo.lego.v8.component.ak;
import com.xunmeng.pinduoduo.lego.v8.component.am;
import com.xunmeng.pinduoduo.lego.v8.component.ao;
import com.xunmeng.pinduoduo.lego.v8.component.ar;
import com.xunmeng.pinduoduo.lego.v8.component.as;
import com.xunmeng.pinduoduo.lego.v8.component.at;
import com.xunmeng.pinduoduo.lego.v8.component.av;
import com.xunmeng.pinduoduo.lego.v8.component.f;
import com.xunmeng.pinduoduo.lego.v8.component.g;
import com.xunmeng.pinduoduo.lego.v8.component.o;
import com.xunmeng.pinduoduo.lego.v8.component.x;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ag {
    private static Map<Integer, a.InterfaceC0700a> d = new HashMap();
    private static Map<Integer, Class> e = new HashMap();

    static {
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 1, new x.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 1, com.xunmeng.pinduoduo.lego.v8.component.x.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 331, new o.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 331, com.xunmeng.pinduoduo.lego.v8.component.o.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 4, new f.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 4, com.xunmeng.pinduoduo.lego.v8.component.f.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 18, new am.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 18, com.xunmeng.pinduoduo.lego.v8.component.am.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 20, new f.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 20, com.xunmeng.pinduoduo.lego.v8.component.f.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 28, new at.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 28, at.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 298, new as.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 298, as.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 336, new ar.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 336, ar.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 86, new ao.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 86, com.xunmeng.pinduoduo.lego.v8.component.ao.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 116, new g.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 116, com.xunmeng.pinduoduo.lego.v8.component.g.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 117, new ak.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 117, com.xunmeng.pinduoduo.lego.v8.component.ak.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 118, new ai.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 118, com.xunmeng.pinduoduo.lego.v8.component.ai.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 123, new g.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 123, com.xunmeng.pinduoduo.lego.v8.component.g.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, 5, new av.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(e, 5, av.class);
    }

    public static a.InterfaceC0700a a(int i) {
        return (a.InterfaceC0700a) com.xunmeng.pinduoduo.aop_defensor.l.h(d, Integer.valueOf(i));
    }

    public static Class b(int i) {
        return (Class) com.xunmeng.pinduoduo.aop_defensor.l.h(e, Integer.valueOf(i));
    }

    public static void c(com.xunmeng.pinduoduo.lego.dependency.b bVar) {
        bVar.a(d, e);
    }
}
