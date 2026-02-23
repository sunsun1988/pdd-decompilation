package com.xunmeng.pinduoduo.minos.v2.recorder;

import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.apm.common.utils.g;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static volatile b g;

    /* renamed from: a  reason: collision with root package name */
    long f18164a;
    private final com.xunmeng.pinduoduo.mmkv.a h;
    private Map<String, Integer> i;

    public void c(Map<String, Integer> map) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000741e\u0005\u0007%s\u0005\u0007%s", "0", this.i, map);
        this.i = map;
        this.h.putString("atomic_task_score", g.f(map));
    }

    public static b b() {
        if (g == null) {
            synchronized (b.class) {
                if (g == null) {
                    g = new b();
                }
            }
        }
        return g;
    }

    public int f(String str) {
        Integer num = (Integer) l.h(this.i, str);
        if (num == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000741f", "0");
            return -1;
        } else if (com.xunmeng.pinduoduo.minos.v2.f.b.a(p.b(num))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000741r\u0005\u0007%s\u0005\u0007%s", "0", str, num);
            return p.b(num);
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u000741M\u0005\u0007%s", "0", num);
            return -1;
        }
    }

    private b() {
        this.i = new HashMap();
        this.f18164a = 0L;
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.BS, "Minos").a(MMKVCompat.ProcessMode.multiProcess).e().f();
        this.h = f;
        Map<String, Integer> map = (Map) g.i(f.b("atomic_task_score"), new TypeToken<Map<String, Integer>>() { // from class: com.xunmeng.pinduoduo.minos.v2.recorder.b_2$1
        });
        if (map != null) {
            this.i = map;
        } else {
            this.i = new HashMap();
        }
        this.f18164a = f.e("last_score_update_time");
    }

    public void d() {
        long currentTimeMillis = System.currentTimeMillis();
        this.f18164a = currentTimeMillis;
        this.h.putLong("last_score_update_time", currentTimeMillis);
    }

    public long e() {
        return this.f18164a;
    }
}
