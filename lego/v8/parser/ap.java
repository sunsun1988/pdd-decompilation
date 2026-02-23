package com.xunmeng.pinduoduo.lego.v8.parser;

import com.xunmeng.el.v8.core.Parser;
import xmg.mobilebase.lego.c_m2.VMArray;
import xmg.mobilebase.lego.c_m2.VMState;
import xmg.mobilebase.lego.c_m2.VMTValue;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ap {
    public static a a(Parser.Node node, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        a aVar = new a(cVar);
        aVar.fR(node, cVar);
        return aVar;
    }

    public static a b(com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        a aVar = new a(cVar);
        aVar.fS(ahVar, cVar);
        return aVar;
    }

    public static a c(VMState vMState, VMTValue vMTValue, boolean z) {
        a aVar = new a(vMState.getContext());
        aVar.fT(vMState, vMTValue, vMState.getContext());
        return aVar;
    }

    public static a d(VMState vMState, long j) {
        a aVar = new a(vMState.getContext());
        ag.a(vMState, aVar, new VMArray(vMState.getNativePtr(), j), vMState.getContext());
        return aVar;
    }

    public static a e(VMState vMState, int i, int i2, long[] jArr) {
        a aVar = new a(vMState.getContext());
        xmg.mobilebase.lego.c_m2.utils.b.a(vMState, aVar, i, i2, jArr, vMState.getContext());
        return aVar;
    }
}
