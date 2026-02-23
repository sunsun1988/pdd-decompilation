package com.xunmeng.pinduoduo.q.a;

import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private long e;
    private final Map<String, Long> f = new LinkedHashMap();

    public void b(long j) {
        this.e = j;
        synchronized (this.f) {
            l.I(this.f, "system_process_cost_time", Long.valueOf(j));
        }
    }

    public Map<String, Long> d() {
        LinkedHashMap linkedHashMap;
        synchronized (this.f) {
            linkedHashMap = new LinkedHashMap(this.f);
        }
        long j = this.e;
        if (Build.VERSION.SDK_INT >= 24) {
            j = Process.getStartElapsedRealtime();
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (j > p.c((Long) entry.getValue())) {
                Logger.logI("getStartupTaskCostTimeRecord", ((String) entry.getKey()) + "data error", "0");
                return null;
            }
            entry.setValue(Long.valueOf(p.c((Long) entry.getValue()) - j));
            Logger.logI("getStartupTaskCostTimeRecord", ((String) entry.getKey()) + String.valueOf(entry.getValue()), "0");
        }
        return linkedHashMap;
    }

    public static a a() {
        return C0799a.b;
    }

    public void c(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f) {
            l.I(this.f, str, Long.valueOf(j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.q.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0799a {
        private static final a b = new a();
    }
}
