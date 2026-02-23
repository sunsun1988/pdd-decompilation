package com.xunmeng.pinduoduo.dynamic_so;

import com.aimi.android.common.build.SoBuildInfo;
import com.aimi.android.common.util.k;
import com.xunmeng.core.log.Logger;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class y {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14370a;

    public static void b() {
        if (com.android.efix.d.c(new Object[0], null, f14370a, true, 5956).f1422a) {
            return;
        }
        Logger.logI("Pdd.DynamicSoInit", "init", "0");
        com.aimi.android.common.util.so.f.f();
        com.aimi.android.common.util.k.h(new k.a() { // from class: com.xunmeng.pinduoduo.dynamic_so.y.1
            public static com.android.efix.a g;

            @Override // com.aimi.android.common.util.k.a
            public void a(String str, boolean z) {
                if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, g, false, 5959).f1422a) {
                    return;
                }
                af.a().c(str, z);
            }

            @Override // com.aimi.android.common.util.k.a
            public void b(String str, boolean z) {
                if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, g, false, 5960).f1422a) {
                    return;
                }
                af.a().d(str, z);
            }

            @Override // com.aimi.android.common.util.k.a
            public void c(String str, boolean z, Map<String, String> map) {
                if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), map}, this, g, false, 5961).f1422a) {
                    return;
                }
                af.a().e(str, z, map);
            }

            @Override // com.aimi.android.common.util.k.a
            public void d(String str, String str2) {
                if (com.android.efix.d.c(new Object[]{str, str2}, this, g, false, 5962).f1422a) {
                    return;
                }
                ah.a(str, str2);
            }

            @Override // com.aimi.android.common.util.k.a
            public void e(com.aimi.android.common.util.so.b bVar) {
                if (com.android.efix.d.c(new Object[]{bVar}, this, g, false, 5963).f1422a) {
                    return;
                }
                ak.h(bVar);
            }

            @Override // com.aimi.android.common.util.k.a
            public void f(com.aimi.android.common.util.so.e eVar) {
                if (com.android.efix.d.c(new Object[]{eVar}, this, g, false, 5965).f1422a) {
                    return;
                }
                ak.j(eVar);
            }
        });
    }

    public static String c(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f14370a, true, 5957);
        if (c.f1422a) {
            return (String) c.b;
        }
        SoBuildInfo soBuildInfo = (SoBuildInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(com.aimi.android.common.util.so.f.a(), str);
        if (soBuildInfo == null) {
            return null;
        }
        return soBuildInfo.uniqueName;
    }

    public static int d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f14370a, true, 5958);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        SoBuildInfo soBuildInfo = (SoBuildInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(com.aimi.android.common.util.so.f.a(), str);
        if (soBuildInfo == null) {
            return 0;
        }
        return soBuildInfo.soBuildType;
    }
}
