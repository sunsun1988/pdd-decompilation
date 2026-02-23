package com.xunmeng.pinduoduo.minos.v2.task;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    private static Map<String, Class<? extends a>> c = new HashMap();

    static {
        a("Add", com.xunmeng.pinduoduo.minos.v2.task.a.a.class);
        a("Subtract", com.xunmeng.pinduoduo.minos.v2.task.a.d.class);
        a("Multiply", com.xunmeng.pinduoduo.minos.v2.task.a.c.class);
        a("Divide", com.xunmeng.pinduoduo.minos.v2.task.a.b.class);
    }

    public static void a(String str, Class<? extends a> cls) {
        l.I(c, str, cls);
    }

    public static Class<? extends a> b(String str) {
        Class<? extends a> cls = (Class) l.h(com.xunmeng.pinduoduo.minos.v2.b.a().c(), str);
        if (cls == null) {
            return (Class) l.h(c, str);
        }
        return cls;
    }
}
