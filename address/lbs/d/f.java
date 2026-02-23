package com.xunmeng.pinduoduo.address.lbs.d;

import android.app.Activity;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.address.lbs.a.b;
import com.xunmeng.pinduoduo.location_api.k;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    public static void b(String str, int i, long j, int i2, Activity activity, com.xunmeng.pinduoduo.location_api.a.a aVar) {
        c(str, false, i, j, i2, activity, aVar);
    }

    public static String c(final String str, final boolean z, final int i, final long j, final int i2, Activity activity, final com.xunmeng.pinduoduo.location_api.a.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071QL\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z), Integer.valueOf(i), Long.valueOf(j), Integer.valueOf(i2));
        final String uuid = UUID.randomUUID().toString();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071QM\u0005\u0007%s", "0", uuid);
        if (TextUtils.isEmpty(str) && z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Rb", "0");
            return null;
        }
        aVar.e(uuid);
        com.xunmeng.pinduoduo.address.lbs.e.a("H5#startNavigation", str);
        new com.xunmeng.pinduoduo.address.lbs.a.b().A(new b.a() { // from class: com.xunmeng.pinduoduo.address.lbs.d.f.2
            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void e(boolean z2, boolean z3, boolean z4, int i3) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071QE\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4));
                if (z3) {
                    com.xunmeng.pinduoduo.location_api.a.a.this.d(true);
                    f.d(str, z, i, j, i2, uuid, com.xunmeng.pinduoduo.location_api.a.a.this);
                    return;
                }
                com.xunmeng.pinduoduo.location_api.a.a.this.d(false);
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void f() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071QG", "0");
                com.xunmeng.pinduoduo.location_api.a.a.this.d(false);
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void g() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071QH", "0");
                com.xunmeng.pinduoduo.location_api.a.a.this.d(false);
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void h() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071QP", "0");
                com.xunmeng.pinduoduo.location_api.a.a.this.d(false);
            }
        }).o(str).D(activity);
        return uuid;
    }

    public static void d(String str, boolean z, int i, long j, int i2, String str2, com.xunmeng.pinduoduo.location_api.a.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Rf\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(j));
        c.a().b(str, z, j, i2, str2, aVar);
        if ((2 & i) != 0) {
            a.f().g(j, aVar);
        }
    }

    public static void e(long j) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071RD\u0005\u0007%s", "0", Long.valueOf(j));
        c.a().c(j);
        a.f().h(j);
    }

    public static String a(k kVar, Activity activity) {
        final String a2 = kVar.a();
        final boolean D = kVar.D();
        final int F = kVar.F();
        final long b = kVar.b();
        final int C = kVar.C();
        final com.xunmeng.pinduoduo.location_api.a.a E = kVar.E();
        if (E == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071QJ", "0");
            return com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071QL\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", a2, Boolean.valueOf(D), Integer.valueOf(F), Long.valueOf(b), Integer.valueOf(C));
        final String uuid = UUID.randomUUID().toString();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071QM\u0005\u0007%s", "0", uuid);
        if (TextUtils.isEmpty(a2) && D) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Rb", "0");
            return null;
        }
        E.e(uuid);
        com.xunmeng.pinduoduo.address.lbs.e.a("H5#startNavigation", a2);
        new com.xunmeng.pinduoduo.address.lbs.a.b().B(kVar.A()).A(new b.a() { // from class: com.xunmeng.pinduoduo.address.lbs.d.f.1
            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void e(boolean z, boolean z2, boolean z3, int i) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071QE\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
                if (z2) {
                    com.xunmeng.pinduoduo.location_api.a.a.this.d(true);
                    f.d(a2, D, F, b, C, uuid, com.xunmeng.pinduoduo.location_api.a.a.this);
                    return;
                }
                com.xunmeng.pinduoduo.location_api.a.a.this.d(false);
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void f() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071QG", "0");
                com.xunmeng.pinduoduo.location_api.a.a.this.d(false);
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void g() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071QH", "0");
                com.xunmeng.pinduoduo.location_api.a.a.this.d(false);
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void h() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071QP", "0");
                com.xunmeng.pinduoduo.location_api.a.a.this.d(false);
            }
        }).o(a2).D(activity);
        return uuid;
    }
}
