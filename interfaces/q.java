package com.xunmeng.pinduoduo.interfaces;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class q {
    public static boolean a(int i) {
        return (i & 1) == 1;
    }

    public static boolean b(int i) {
        if ((i & 4) == 4) {
            return true;
        }
        return false;
    }

    public static boolean c(int i) {
        if (i == 0) {
            return true;
        }
        return false;
    }
}
