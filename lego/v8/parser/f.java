package com.xunmeng.pinduoduo.lego.v8.parser;

import com.xunmeng.el.v8.core.Parser;
import java.util.List;
import xmg.mobilebase.lego.c_m2.VMState;
import xmg.mobilebase.lego.c_m2.VMTValue;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    public static com.xunmeng.pinduoduo.lego.v8.view.j[] a(Parser.Node node, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.view.j[] jVarArr = new com.xunmeng.pinduoduo.lego.v8.view.j[com.xunmeng.pinduoduo.aop_defensor.l.u(node.q)];
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(node.q); i++) {
            List<Parser.Node> list = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(node.q, i)).q;
            com.xunmeng.pinduoduo.lego.v8.view.j jVar = new com.xunmeng.pinduoduo.lego.v8.view.j();
            jVar.f16970a = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).toBool();
            jVar.b = d.b(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1)).c(), cVar);
            jVar.c = d.b(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2)).c(), cVar);
            jVar.d = d.b(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 3)).c(), cVar);
            jVar.f = d.b(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 4)).c(), cVar);
            jVar.e = (int) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 5)).o;
            jVarArr[i] = jVar;
        }
        return jVarArr;
    }

    public static com.xunmeng.pinduoduo.lego.v8.view.j[] b(com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.view.j[] jVarArr = new com.xunmeng.pinduoduo.lego.v8.view.j[ahVar.aJ];
        for (int i = 0; i < ahVar.aJ; i++) {
            com.xunmeng.pinduoduo.m2.core.ah ahVar2 = (com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i];
            com.xunmeng.pinduoduo.lego.v8.view.j jVar = new com.xunmeng.pinduoduo.lego.v8.view.j();
            jVar.f16970a = ((com.xunmeng.pinduoduo.m2.core.ah) ahVar2.aE[0]).bq();
            jVar.b = d.b(((com.xunmeng.pinduoduo.m2.core.ah) ahVar2.aE[1]).br(), cVar);
            jVar.c = d.b(((com.xunmeng.pinduoduo.m2.core.ah) ahVar2.aE[2]).br(), cVar);
            jVar.d = d.b(((com.xunmeng.pinduoduo.m2.core.ah) ahVar2.aE[3]).br(), cVar);
            jVar.f = d.b(((com.xunmeng.pinduoduo.m2.core.ah) ahVar2.aE[4]).br(), cVar);
            jVar.e = (int) ((com.xunmeng.pinduoduo.m2.core.ah) ahVar2.aE[5]).aC;
            jVarArr[i] = jVar;
        }
        return jVarArr;
    }

    public static com.xunmeng.pinduoduo.lego.v8.view.j[] c(VMState vMState, VMTValue vMTValue, boolean z) {
        VMTValue[] Y = vMTValue.Y(vMState);
        if (Y != null) {
            com.xunmeng.pinduoduo.lego.v8.view.j[] jVarArr = new com.xunmeng.pinduoduo.lego.v8.view.j[Y.length];
            for (int i = 0; i < Y.length; i++) {
                VMTValue vMTValue2 = Y[i];
                com.xunmeng.pinduoduo.lego.v8.view.j jVar = new com.xunmeng.pinduoduo.lego.v8.view.j();
                VMTValue[] Y2 = vMTValue2.Y(vMState);
                if (Y2 != null) {
                    jVar.f16970a = Y2[0].P();
                    jVar.b = d.b(Y2[1].Q(), vMState.getContext());
                    jVar.c = d.b(Y2[2].Q(), vMState.getContext());
                    jVar.d = d.b(Y2[3].Q(), vMState.getContext());
                    jVar.f = d.b(Y2[4].Q(), vMState.getContext());
                    jVar.e = (int) Y2[5].N();
                }
                jVarArr[i] = jVar;
            }
            return jVarArr;
        }
        return new com.xunmeng.pinduoduo.lego.v8.view.j[0];
    }

    public static com.xunmeng.pinduoduo.lego.v8.view.j[] d(VMState vMState, long j) {
        VMTValue s = VMTValue.s(vMState, j);
        com.xunmeng.pinduoduo.lego.v8.view.j[] c = c(vMState, s, vMState.getContext().dc());
        s.L(vMState);
        return c;
    }
}
