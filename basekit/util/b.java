package com.xunmeng.pinduoduo.basekit.util;

import android.app.PddActivityThread;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static boolean a() {
        if (RomOsUtil.b()) {
            return true;
        }
        return false;
    }

    public static boolean b(String str) {
        if (!a()) {
            return false;
        }
        return n.e(PddActivityThread.getApplication(), str);
    }
}
