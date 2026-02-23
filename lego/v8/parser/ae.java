package com.xunmeng.pinduoduo.lego.v8.parser;

import com.xunmeng.el.v8.core.Parser;
import java.util.List;
import xmg.mobilebase.lego.c_m2.VMState;
import xmg.mobilebase.lego.c_m2.VMTValue;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ae {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static float[] a(List list) {
        if (list == null) {
            return new float[0];
        }
        float[] fArr = new float[com.xunmeng.pinduoduo.aop_defensor.l.u(list)];
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            fArr[i] = (float) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).n;
        }
        return fArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int[] b(List list) {
        if (list == null) {
            return new int[0];
        }
        int[] iArr = new int[com.xunmeng.pinduoduo.aop_defensor.l.u(list)];
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            iArr[i] = (int) ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).o;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float[] f(com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        if (ahVar == null) {
            return new float[0];
        }
        float[] fArr = new float[ahVar.aJ];
        for (int i = 0; i < ahVar.aJ; i++) {
            fArr[i] = (float) ((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i]).br();
        }
        return fArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float[] g(VMState vMState, VMTValue vMTValue) {
        if (vMTValue == null) {
            return new float[0];
        }
        VMTValue[] Y = vMTValue.Y(vMState);
        if (Y == null) {
            return new float[0];
        }
        float[] fArr = new float[Y.length];
        for (int i = 0; i < Y.length; i++) {
            fArr[i] = (float) Y[i].Q();
        }
        return fArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int[] h(com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        if (ahVar == null) {
            return new int[0];
        }
        int[] iArr = new int[ahVar.aJ];
        for (int i = 0; i < ahVar.aJ; i++) {
            iArr[i] = (int) ((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i]).aC;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int[] i(VMState vMState, VMTValue vMTValue) {
        if (vMTValue == null) {
            return new int[0];
        }
        VMTValue[] Y = vMTValue.Y(vMState);
        if (Y == null) {
            return new int[0];
        }
        int[] iArr = new int[Y.length];
        for (int i = 0; i < Y.length; i++) {
            iArr[i] = (int) Y[i].N();
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] q(VMState vMState, VMTValue vMTValue) {
        VMTValue[] Y;
        if (vMTValue == null || (Y = vMTValue.Y(vMState)) == null) {
            return null;
        }
        String[] strArr = new String[Y.length];
        for (int i = 0; i < Y.length; i++) {
            strArr[i] = Y[i].S();
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] e(Parser.Node node) {
        if (node != null && node.q != null) {
            String[] strArr = new String[com.xunmeng.pinduoduo.aop_defensor.l.u(node.q)];
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(node.q); i++) {
                strArr[i] = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(node.q, i)).getString();
            }
            return strArr;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] j(com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        String[] strArr = new String[ahVar.aJ];
        for (int i = 0; i < ahVar.aJ; i++) {
            strArr[i] = ((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i]).aO();
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float[] m(com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        float[] fArr = new float[ahVar.aJ];
        for (int i = 0; i < ahVar.aJ; i++) {
            fArr[i] = ((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i]).bt();
        }
        return fArr;
    }

    public static String o(long j) {
        String ah;
        return (j == 0 || (ah = VMTValue.ah(j)) == null) ? com.pushsdk.a.d : ah;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] p(com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        if (ahVar != null && ahVar.aE != null) {
            String[] strArr = new String[ahVar.aJ];
            for (int i = 0; i < ahVar.aJ; i++) {
                strArr[i] = ((com.xunmeng.pinduoduo.m2.core.ah) ahVar.aE[i]).aO();
            }
            return strArr;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] c(List list) {
        String[] strArr = new String[com.xunmeng.pinduoduo.aop_defensor.l.u(list)];
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            strArr[i] = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).getString();
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float[] d(List list) {
        float[] fArr = new float[com.xunmeng.pinduoduo.aop_defensor.l.u(list)];
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            fArr[i] = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).toInt();
        }
        return fArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] k(VMState vMState, VMTValue vMTValue) {
        VMTValue[] Y = vMTValue.Y(vMState);
        if (Y != null) {
            String[] strArr = new String[Y.length];
            for (int i = 0; i < Y.length; i++) {
                strArr[i] = Y[i].S();
            }
            return strArr;
        }
        return new String[0];
    }

    public static String[] l(VMState vMState, long j) {
        VMTValue s = VMTValue.s(vMState, j);
        String[] k = k(vMState, s);
        s.L(vMState);
        return k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float[] n(VMState vMState, VMTValue vMTValue) {
        VMTValue[] Y = vMTValue.Y(vMState);
        if (Y != null) {
            float[] fArr = new float[Y.length];
            for (int i = 0; i < Y.length; i++) {
                fArr[i] = Y[i].O();
            }
            return fArr;
        }
        return new float[0];
    }
}
