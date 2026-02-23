package com.xunmeng.pinduoduo.lego.v8.parser;

import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    public static int a(double d, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Nz", "0");
            return 0;
        } else if (cVar.dc()) {
            return com.xunmeng.pinduoduo.lego.v8.utils.b.s(cVar, d);
        } else {
            return com.xunmeng.pinduoduo.lego.v8.utils.b.n(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), (float) d);
        }
    }

    public static float b(double d, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar.dc()) {
            return com.xunmeng.pinduoduo.lego.v8.utils.b.t(cVar, d);
        }
        return com.xunmeng.pinduoduo.lego.v8.utils.b.o(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), (float) d);
    }
}
