package com.xunmeng.pinduoduo.m2.m2function;

import com.xunmeng.pinduoduo.m2.core.ar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Object obj = ar.n(0, fVar).az;
        if (obj instanceof StringBuilder) {
            StringBuilder sb = (StringBuilder) obj;
            sb.insert(ar.n(2, fVar).bt(), ar.n(1, fVar).toString());
            ar.j(obj, fVar);
            return;
        }
        ar.h(com.xunmeng.pinduoduo.m2.core.ah.bk(), fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Object obj = ar.n(0, fVar).az;
        if (obj instanceof StringBuilder) {
            ((StringBuilder) obj).delete(ar.n(1, fVar).bt(), ar.n(2, fVar).bt());
            ar.j(obj, fVar);
            return;
        }
        ar.h(com.xunmeng.pinduoduo.m2.core.ah.bk(), fVar);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Object obj = ar.n(0, fVar).az;
        if (obj instanceof StringBuilder) {
            ((StringBuilder) obj).append(ar.n(1, fVar).toString());
            ar.j(obj, fVar);
            return;
        }
        ar.h(com.xunmeng.pinduoduo.m2.core.ah.bk(), fVar);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Object obj = ar.n(0, fVar).az;
        if (obj instanceof StringBuilder) {
            ar.e(((StringBuilder) obj).toString(), fVar);
        } else {
            ar.h(com.xunmeng.pinduoduo.m2.core.ah.bk(), fVar);
        }
    }

    public static void a(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) > 0) {
            ar.j(new StringBuilder(ar.n(0, fVar).bt()), fVar);
        } else {
            ar.j(new StringBuilder(), fVar);
        }
    }
}
