package com.xunmeng.pinduoduo.popup.u;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {
    public static boolean a(int[] iArr, int[] iArr2) {
        if (iArr != null && iArr2 != null) {
            for (int i : iArr) {
                for (int i2 : iArr2) {
                    if (i == i2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
