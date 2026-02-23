package com.xunmeng.pinduoduo.m2.core;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aj {
    public static boolean a(ah ahVar) {
        int i;
        return ahVar == null || (i = ahVar.aF) == 7 || i == 10;
    }

    public static boolean b(ah ahVar) {
        if (ahVar.aF == 3 || ahVar.aF == 4) {
            return true;
        }
        if (ahVar.aF == 9 && (ahVar.az instanceof Number)) {
            return true;
        }
        return false;
    }
}
