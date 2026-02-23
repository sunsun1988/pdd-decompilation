package com.xunmeng.pinduoduo.m2.core.a;

import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ak;
import com.xunmeng.pinduoduo.m2.core.ar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    public static void d(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF == 5 && n.ar == 21) {
            ar.f(true, fVar);
        } else {
            ar.f(false, fVar);
        }
    }

    public static void a(com.xunmeng.el.v8.core.f fVar) {
        ak akVar = fVar.d.f17259a;
        ah[] ahVarArr = fVar.d.c;
        int[] iArr = fVar.m;
        int i = akVar.f;
        int i2 = akVar.m;
        int i3 = fVar.m[i2 - 2];
        ah[] ahVarArr2 = new ah[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            ahVarArr2[i4] = ah.aM(ahVarArr[iArr[i2 + i4] + i]);
        }
        ah ahVar = new ah();
        ahVarArr[akVar.n + i] = ahVar;
        ahVar.aF = 5;
        ahVar.ar = 21;
        ahVar.aE = ahVarArr2;
        ahVar.aJ = i3;
        ahVar.b = null;
        ahVar.f17245a = fVar.i.o();
    }

    public static void b(com.xunmeng.el.v8.core.f fVar) {
        ak akVar = fVar.d.f17259a;
        ah[] ahVarArr = fVar.d.c;
        int[] iArr = fVar.m;
        int i = akVar.m;
        int i2 = iArr[i];
        int i3 = akVar.f;
        ah ahVar = ahVarArr[i2 + i3];
        int i4 = (int) ahVarArr[iArr[i + 1] + i3].aC;
        if (ahVar.ar == 21) {
            ah.aL((ah) ahVar.aE[i4], ahVarArr, akVar.n + i3);
        } else {
            ah.aL((ah) ahVar.aE[i4], ahVarArr, akVar.n + i3);
        }
    }

    public static void c(com.xunmeng.el.v8.core.f fVar) {
        ak akVar = fVar.d.f17259a;
        ah[] ahVarArr = fVar.d.c;
        int[] iArr = fVar.m;
        int i = akVar.m;
        int i2 = iArr[i];
        int i3 = akVar.f;
        ah ahVar = ahVarArr[i2 + i3];
        ah ahVar2 = ahVarArr[i3 + iArr[i + 2]];
        ahVar.aE[(int) ahVarArr[iArr[i + 1] + i3].aC] = ah.aM(ahVar2);
    }
}
