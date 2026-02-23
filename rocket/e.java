package com.xunmeng.pinduoduo.rocket;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.appinit.annotations.PROCESS;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    private static PROCESS b;
    private static volatile boolean c;

    public static PROCESS a(Application application, String str) {
        if (c) {
            return b;
        }
        if (TextUtils.isEmpty(str)) {
            b = null;
        } else {
            b = d(application, str);
        }
        c = true;
        return b;
    }

    private static PROCESS d(Context context, String str) {
        PROCESS[] values;
        String replaceFirst = str.replaceFirst(context.getPackageName(), com.pushsdk.a.d);
        if (replaceFirst.startsWith(":")) {
            replaceFirst = replaceFirst.substring(1);
        }
        if (TextUtils.isEmpty(replaceFirst)) {
            return PROCESS.MAIN;
        }
        for (PROCESS process : PROCESS.values()) {
            if (replaceFirst.equals(process.getName())) {
                return process;
            }
        }
        return null;
    }
}
