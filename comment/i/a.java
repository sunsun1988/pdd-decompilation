package com.xunmeng.pinduoduo.comment.i;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private String c(double d) {
        if (d > 1048576.0d) {
            return h.i(Locale.US, "%.2f MB", Float.valueOf(((int) (d / 1024.0d)) / 1024.0f));
        }
        if (d > 1024.0d) {
            return h.i(Locale.US, "%.2f KB", Double.valueOf(d / 1024.0d));
        }
        return h.i(Locale.US, "%d bytes", Integer.valueOf((int) d));
    }

    private String b() {
        StringBuilder sb = new StringBuilder(64);
        Runtime runtime = Runtime.getRuntime();
        sb.append("maxMemory ");
        sb.append(c(runtime.maxMemory()));
        sb.append("  totalMemory ");
        sb.append(c(runtime.totalMemory()));
        sb.append("  freeMemory ");
        sb.append(c(runtime.freeMemory()));
        return sb.toString();
    }

    public void a(Context context, String str) {
        Logger.logI("MemoryStatistics", str + b(), "0");
    }
}
