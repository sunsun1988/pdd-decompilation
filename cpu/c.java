package com.xunmeng.pinduoduo.cpu;

import android.os.Build;
import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private static volatile c d;

    /* renamed from: a  reason: collision with root package name */
    public final long f13869a;
    private final int[] e = {32, 544, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 8224, 8224};
    private final Method f;

    private Method g() {
        Method method = null;
        try {
            method = Process.class.getDeclaredMethod("readProcFile", String.class, int[].class, String[].class, long[].class, float[].class);
            method.setAccessible(true);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073fo", "0");
            return method;
        } catch (Exception e) {
            Logger.e("GetCpuUtils", "initReadProcFileMethod failed:", e);
            return method;
        }
    }

    public static c b() {
        if (d == null) {
            synchronized (c.class) {
                if (d == null) {
                    d = new c();
                }
            }
        }
        return d;
    }

    public long c(int i, int i2) {
        Method method = this.f;
        if (method == null) {
            return 0L;
        }
        try {
            long[] jArr = new long[2];
            method.invoke(null, "/proc/" + i + "/task/" + i2 + "/stat", this.e, null, jArr, null);
            return (jArr[0] + jArr[1]) * this.f13869a;
        } catch (Exception e) {
            Logger.e("GetCpuUtils", "readCpuData failed:", e);
            return 0L;
        }
    }

    private c() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 21) {
            this.f13869a = 1000 / Os.sysconf(OsConstants._SC_CLK_TCK);
        } else {
            this.f13869a = 10L;
        }
        Method g = g();
        this.f = g;
        StringBuilder sb = new StringBuilder();
        sb.append("read cpu utils get jiffy millis: ");
        sb.append(this.f13869a);
        sb.append(", and init read method: ");
        if (g != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        Logger.logI("GetCpuUtils", sb.toString(), "0");
    }
}
