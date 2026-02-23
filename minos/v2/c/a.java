package com.xunmeng.pinduoduo.minos.v2.c;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.minos.v2.LowEnd;
import com.xunmeng.pinduoduo.minos.v2.config.CombineTaskConfig;
import com.xunmeng.pinduoduo.minos.v2.config.MinosConfig;
import com.xunmeng.pinduoduo.minos.v2.g;
import com.xunmeng.pinduoduo.minos.v2.recorder.b;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements g {
    private static volatile a h;
    private final MinosConfig e = MinosConfig.get();
    private final b f = b.b();
    private final com.xunmeng.pinduoduo.minos.v2.recorder.a g = com.xunmeng.pinduoduo.minos.v2.recorder.a.a();

    public static a d() {
        if (h == null) {
            synchronized (a.class) {
                if (h == null) {
                    h = new a();
                }
            }
        }
        return h;
    }

    @Override // com.xunmeng.pinduoduo.minos.v2.g
    public int b(String str) {
        int f = this.f.f(str);
        if (com.xunmeng.pinduoduo.minos.v2.f.b.a(f)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000740V\u0005\u0007%s\u0005\u0007%s", "0", str, Integer.valueOf(f));
            return f;
        }
        List<CombineTaskConfig> combineTasks = this.e.getCombineTasks();
        if (combineTasks.isEmpty()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u0007419\u0005\u0007%s", "0", str);
            return -1;
        }
        Iterator V = l.V(combineTasks);
        while (V.hasNext()) {
            CombineTaskConfig combineTaskConfig = (CombineTaskConfig) V.next();
            if (combineTaskConfig != null && TextUtils.equals(combineTaskConfig.getTaskId(), str)) {
                Iterator V2 = l.V(combineTaskConfig.getDependencyTaskConfigList());
                float f2 = 0.0f;
                while (true) {
                    if (!V2.hasNext()) {
                        break;
                    }
                    CombineTaskConfig.a aVar = (CombineTaskConfig.a) V2.next();
                    String a2 = aVar.a();
                    float b = aVar.b();
                    int f3 = this.f.f(a2);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000741w\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, a2, Float.valueOf(b), Integer.valueOf(f3));
                    if (!com.xunmeng.pinduoduo.minos.v2.f.b.a(f3)) {
                        f2 = -1.0f;
                        break;
                    }
                    f2 += b * f3;
                }
                if (f2 > 0.0f) {
                    int round = Math.round(f2);
                    if (com.xunmeng.pinduoduo.minos.v2.f.b.a(round)) {
                        return round;
                    }
                } else {
                    continue;
                }
            }
        }
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.minos.v2.g
    public Float c(String str) {
        return this.g.f(str);
    }

    private a() {
    }

    @Override // com.xunmeng.pinduoduo.minos.v2.g
    public LowEnd a(String str) {
        int b = b(str);
        if (!com.xunmeng.pinduoduo.minos.v2.f.b.a(b)) {
            return LowEnd.Unknown;
        }
        if (b <= 2) {
            return LowEnd.True;
        }
        return LowEnd.False;
    }
}
