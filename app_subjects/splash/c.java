package com.xunmeng.pinduoduo.app_subjects.splash;

import android.os.Build;
import com.xunmeng.pinduoduo.basekit.util.i;
import com.xunmeng.pinduoduo.basekit.util.n;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static boolean a() {
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        if (Build.MODEL.startsWith("ZUK")) {
            if (Build.VERSION.SDK_INT < 26) {
                return false;
            }
            return true;
        } else if (Build.VERSION.SDK_INT < 23 && !i.f8802a && !n.f8803a) {
            return false;
        } else {
            return true;
        }
    }
}
