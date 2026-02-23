package com.xunmeng.pinduoduo.at;

import android.content.Context;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static boolean b;

    public static void a(Context context) {
        boolean z;
        synchronized (b.class) {
            if (!b) {
                b = true;
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            FastJS.onAppStart(context, true);
            PLog.logI("X5Helper", "init", "0");
        }
    }
}
