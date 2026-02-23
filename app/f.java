package com.xunmeng.pinduoduo.app;

import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mars.xlog.PLog;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static long f6783a;
    public static final Map<String, Long> b = new LinkedHashMap();
    public static com.xunmeng.pinduoduo.mmkv.e c = new com.xunmeng.pinduoduo.mmkv.e() { // from class: com.xunmeng.pinduoduo.app.f.1
        @Override // com.xunmeng.pinduoduo.mmkv.e
        public void a(com.xunmeng.pinduoduo.mmkv.h hVar) {
            if (!f.f(hVar.c())) {
                return;
            }
            f.f6783a = SystemClock.elapsedRealtime();
        }

        @Override // com.xunmeng.pinduoduo.mmkv.e
        public void b(com.xunmeng.pinduoduo.mmkv.h hVar) {
            if (!f.f(hVar.c())) {
                return;
            }
            if (f.f6783a > 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(f.b, hVar.c(), Long.valueOf(SystemClock.elapsedRealtime() - f.f6783a));
            }
            f.f6783a = 0L;
        }
    };
    public static com.xunmeng.pinduoduo.au.a d = new com.xunmeng.pinduoduo.au.a() { // from class: com.xunmeng.pinduoduo.app.f.2
        @Override // com.xunmeng.pinduoduo.au.a
        public void a(boolean z) {
            PLog.logI("MMKVColdStartMonitor_L", "onStartupFinish, isColdStart = " + z, "0");
            com.xunmeng.pinduoduo.mmkv_apm.d.c.f(f.c);
            com.xunmeng.pinduoduo.au.b.b(f.d);
            if (z) {
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<String, Long> entry : f.b.entrySet()) {
                    sb.append(entry.getKey());
                    sb.append(",");
                    sb.append(entry.getValue());
                    sb.append(";");
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
                PLog.logI("MMKVColdStartMonitor", sb.toString(), "0");
            }
            f.b.clear();
        }
    };

    public static void e(boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.au.b.a(d);
            com.xunmeng.pinduoduo.mmkv_apm.d.c.e(c);
        }
    }

    public static boolean f(String str) {
        boolean z;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z = true;
        } else {
            z = false;
        }
        if (z && !b.containsKey(str)) {
            return true;
        }
        return false;
    }
}
