package com.xunmeng.pinduoduo.lego.v8.parser;

import com.xunmeng.el.v8.core.Parser;
import java.util.ArrayList;
import java.util.Iterator;
import xmg.mobilebase.lego.c_m2.VMState;
import xmg.mobilebase.lego.c_m2.VMTValue;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ao {
    public static a[] a(Parser.Node node, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(node.q));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(node.q);
        while (V.hasNext()) {
            arrayList.add(ap.a((Parser.Node) V.next(), cVar));
        }
        return (a[]) arrayList.toArray(new a[0]);
    }

    public static a[] b(com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ArrayList arrayList = new ArrayList(ahVar.aJ);
        for (int i = 0; i < ahVar.aJ; i++) {
            arrayList.add(ap.b((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i], cVar));
        }
        return (a[]) arrayList.toArray(new a[0]);
    }

    public static a[] c(VMState vMState, VMTValue vMTValue, boolean z) {
        VMTValue[] Y = vMTValue.Y(vMState);
        if (Y == null) {
            return new a[0];
        }
        a[] aVarArr = new a[Y.length];
        for (int i = 0; i < Y.length; i++) {
            aVarArr[i] = ap.c(vMState, Y[i], z);
        }
        return aVarArr;
    }

    public static a[] d(VMState vMState, long j) {
        VMTValue s = VMTValue.s(vMState, j);
        a[] c = c(vMState, s, vMState.getContext().dc());
        s.L(vMState);
        return c;
    }
}
