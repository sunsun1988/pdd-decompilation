package com.xunmeng.pinduoduo.minos;

import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.minos.v2.b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    private static volatile g d;

    /* renamed from: a  reason: collision with root package name */
    public float f18144a = -1.0f;

    public static g b() {
        if (d == null) {
            synchronized (g.class) {
                if (d == null) {
                    d = new g();
                }
            }
        }
        return d;
    }

    public void c() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000740d", "0");
        Float e = com.xunmeng.pinduoduo.minos.v2.b.e("CPUCoreMark#1");
        if (e != null) {
            this.f18144a = p.d(e);
        }
        e();
    }

    private void e() {
        com.xunmeng.pinduoduo.apm.crash.core.a.l().H(new com.xunmeng.pinduoduo.apm.b.a() { // from class: com.xunmeng.pinduoduo.minos.g.1
            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map<String, String> b() {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MinosSoCInfoVersion", k.e().g());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MinosSoCName", k.e().h());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MinosCpuArch", k.e().k());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MinosCoreMarkScores", String.valueOf(k.e().m()));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MinosTaskCoreMarkScores", String.valueOf(g.this.f18144a));
                Logger.logI(com.pushsdk.a.d, "\u0005\u000740J\u0005\u0007%s", "0", hashMap.toString());
                HashMap hashMap2 = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "MinosInfo", hashMap.toString());
                Logger.logD(com.pushsdk.a.d, "\u0005\u000740K\u0005\u0007%s", "0", hashMap2.toString());
                return hashMap2;
            }

            @Override // com.xunmeng.pinduoduo.apm.b.a
            public void e() {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MinosSoCInfoVersion", k.e().g());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MinosSoCName", k.e().h());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MinosCpuArch", k.e().k());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MinosCoreMarkScores", String.valueOf(k.e().m()));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "MinosTaskCoreMarkScores", String.valueOf(g.this.f18144a));
                String str = Build.MODEL;
                if (str != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "BuildModel", str);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "BuildModel", com.pushsdk.a.d);
                }
                String b = com.xunmeng.pinduoduo.basekit.commonutil.c.b();
                if (b != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "marketModel", b);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "marketModel", com.pushsdk.a.d);
                }
                b.c a2 = com.xunmeng.pinduoduo.minos.v2.b.a();
                if (a2 != null) {
                    Logger.logD(com.pushsdk.a.d, "\u0005\u000740M\u0005\u0007%s", "0", hashMap.toString());
                    a2.d().b(91542L, hashMap, new HashMap(), new HashMap(), new HashMap());
                }
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map d(Throwable th) {
                return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
            }

            @Override // com.xunmeng.pinduoduo.apm.b.a
            public void c(com.xunmeng.pinduoduo.apm.anr.a aVar) {
                com.xunmeng.pinduoduo.apm.b.b.a(this, aVar);
            }
        });
        Logger.logI(com.pushsdk.a.d, "\u0005\u000740G", "0");
    }
}
