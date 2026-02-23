package com.xunmeng.pinduoduo.lego.debug;

import com.xunmeng.el.v8.core.f;
import com.xunmeng.pinduoduo.lego.v8.core.c;
import com.xunmeng.pinduoduo.m2.core.bg;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface ILegoDebugServiceCore extends ILegoDexDebugServiceCore {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum BreakPointType {
        Now,
        NotNow,
        ExceptionsUncaught,
        ExceptionsAll
    }

    boolean a(f fVar, c cVar);

    void b(f fVar, BreakPointType breakPointType);

    void c(bg.a aVar);

    void d(String str, int i, int i2, bg.a aVar);

    boolean e(boolean z, bg.a aVar);

    void f(boolean z, bg.a aVar);

    void g(c cVar, f fVar);

    void h(c cVar);
}
