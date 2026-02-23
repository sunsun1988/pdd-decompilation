package com.xunmeng.pinduoduo.cdn_test;

import android.os.Build;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b() {
        if (Build.VERSION.SDK_INT < 21) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        return com.xunmeng.basiccomponent.connectivity.a.f.k(NewBaseApplication.getContext());
    }
}
