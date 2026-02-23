package com.xunmeng.pinduoduo.permission.a;

import android.app.Activity;
import android.os.Build;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static void a(Activity activity) {
        if (com.xunmeng.pinduoduo.util.a.d(activity)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            activity.finishAndRemoveTask();
        } else {
            activity.finish();
        }
    }
}
