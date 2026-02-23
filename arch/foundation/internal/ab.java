package com.xunmeng.pinduoduo.arch.foundation.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ab {
    private static byte[] d(byte[] bArr) {
        int length = bArr.length;
        int i = length - 1;
        int i2 = 0;
        while (i2 < length && bArr[i2] == 0) {
            i2++;
        }
        int i3 = i;
        while (i3 >= i2 && bArr[i3] == 0) {
            i3--;
        }
        if (i2 == 0 && i3 == i) {
            return bArr;
        }
        return Arrays.copyOfRange(bArr, i2, i3 + 1);
    }

    static String b() {
        try {
            return new String(d(okio.m.b(okio.m.g(new File("/proc/" + Process.myPid() + "/cmdline"))).L()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(Context context) {
        String c = c(context);
        if (TextUtils.isEmpty(c)) {
            return b();
        }
        return c;
    }

    static String c(Context context) {
        int myPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> i = com.xunmeng.pinduoduo.aop_defensor.d.i((ActivityManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "activity"));
        if (i != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(i);
            while (V.hasNext()) {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) V.next();
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return null;
    }
}
