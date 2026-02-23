package com.xunmeng.pinduoduo.lego.v8.parser;

import com.xunmeng.el.v8.core.Parser;
import java.util.List;
import xmg.mobilebase.lego.c_m2.VMState;
import xmg.mobilebase.lego.c_m2.VMTValue;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class x {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object[] a(Parser.Node node, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        List<Parser.Node> list = node.q;
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        Object[] objArr = new Object[u];
        for (int i = 0; i < u; i++) {
            List<Parser.Node> list2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).q;
            int i2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 0)).toInt();
            double c = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 1)).c();
            if (i2 == 0) {
                c = d.b(c, cVar);
            }
            Object[] objArr2 = new Object[2];
            objArr2[0] = Integer.valueOf(i2);
            objArr2[1] = Double.valueOf(c);
            objArr[i] = objArr2;
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object[] b(com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int i = ahVar.aJ;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            com.xunmeng.pinduoduo.m2.core.ah ahVar2 = (com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i2];
            int bt = ((com.xunmeng.pinduoduo.m2.core.ah) ahVar2.aE[0]).bt();
            double br = ((com.xunmeng.pinduoduo.m2.core.ah) ahVar2.aE[1]).br();
            if (bt == 0) {
                br = d.b(br, cVar);
            }
            Object[] objArr2 = new Object[2];
            objArr2[0] = Integer.valueOf(bt);
            objArr2[1] = Double.valueOf(br);
            objArr[i2] = objArr2;
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object[] c(VMState vMState, VMTValue vMTValue, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        VMTValue[] Y = vMTValue.Y(vMState);
        if (Y == null) {
            return new Object[0];
        }
        int length = Y.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            VMTValue[] Y2 = Y[i].Y(vMState);
            if (Y2 != null) {
                int O = Y2[0].O();
                double Q = Y2[1].Q();
                if (O == 0) {
                    Q = d.b(Q, cVar);
                }
                Object[] objArr2 = new Object[2];
                objArr2[0] = Integer.valueOf(O);
                objArr2[1] = Double.valueOf(Q);
                objArr[i] = objArr2;
            }
        }
        return objArr;
    }
}
