package com.xunmeng.pinduoduo.address.lbs.a;

import android.os.Build;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class p {
    public static boolean a() {
        if (!com.xunmeng.pinduoduo.address.lbs.h.q()) {
            return false;
        }
        if ((!com.xunmeng.pinduoduo.apollo.a.l().s("ab_special_permission_b23_5420", true) || Build.VERSION.SDK_INT >= 23) && ((!RomOsUtil.c() || Build.VERSION.SDK_INT > 25) && ((!RomOsUtil.d() || Build.VERSION.SDK_INT > 23) && (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_special_permission_meizu_be23_5420", true) || !RomOsUtil.e() || Build.VERSION.SDK_INT > 23)))) {
            return false;
        }
        return true;
    }

    public static boolean b() {
        String c;
        String[] k;
        if (!RomOsUtil.b() || (c = com.xunmeng.pinduoduo.basekit.util.n.c()) == null || (k = com.xunmeng.pinduoduo.aop_defensor.l.k(com.xunmeng.pinduoduo.aop_defensor.l.l(c), "\\.")) == null || k.length <= 0 || com.xunmeng.pinduoduo.basekit.commonutil.b.a(k[0]) < 12) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
        com.xunmeng.pinduoduo.service_hook.SystemServiceHooker.setHookEnable(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(java.lang.String r9, boolean r10) {
        /*
            boolean r0 = com.xunmeng.pinduoduo.service_hook.SystemServiceHooker.isHookEnable()
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            r4 = 0
            r2[r4] = r3
            java.lang.String r3 = ""
            java.lang.String r5 = "\u0005\u00071NW\u0005\u0007%s"
            java.lang.String r6 = "0"
            com.xunmeng.core.log.Logger.logI(r3, r5, r6, r2)
            com.xunmeng.pinduoduo.service_hook.SystemServiceHooker.setHookEnable(r4)
            android.app.Application r2 = com.xunmeng.pinduoduo.putils.NewBaseApplication.c()     // Catch: java.lang.Exception -> L27
            java.lang.String r5 = "location"
            java.lang.Object r2 = r2.getSystemService(r5)     // Catch: java.lang.Exception -> L27
            android.location.LocationManager r2 = (android.location.LocationManager) r2     // Catch: java.lang.Exception -> L27
            goto L43
        L27:
            r2 = move-exception
            java.lang.String r5 = "Pdd.PermissionUtil"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Laa
            r7.<init>()     // Catch: java.lang.Exception -> Laa
            java.lang.String r8 = "hasLocationPermissionSpecial:LocationMgr init err:"
            r7.append(r8)     // Catch: java.lang.Exception -> Laa
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> Laa
            r7.append(r2)     // Catch: java.lang.Exception -> Laa
            java.lang.String r2 = r7.toString()     // Catch: java.lang.Exception -> Laa
            com.xunmeng.core.log.Logger.logE(r5, r2, r6)     // Catch: java.lang.Exception -> Laa
            r2 = 0
        L43:
            if (r2 != 0) goto L4e
            java.lang.String r9 = "\u0005\u00071Od"
            com.xunmeng.core.log.Logger.logE(r3, r9, r6)     // Catch: java.lang.Exception -> Laa
            com.xunmeng.pinduoduo.service_hook.SystemServiceHooker.setHookEnable(r0)     // Catch: java.lang.Exception -> Laa
            return r4
        L4e:
            boolean r5 = com.xunmeng.pinduoduo.basekit.util.RomOsUtil.c()     // Catch: java.lang.Exception -> Laa
            java.lang.String r7 = "network"
            java.lang.String r8 = "gps"
            if (r5 == 0) goto L6c
            boolean r9 = r2.isProviderEnabled(r8)     // Catch: java.lang.Exception -> Laa
            if (r9 != 0) goto L66
            boolean r9 = r2.isProviderEnabled(r7)     // Catch: java.lang.Exception -> Laa
            if (r9 == 0) goto L65
            goto L66
        L65:
            r1 = 0
        L66:
            if (r1 != 0) goto L6b
            com.xunmeng.pinduoduo.service_hook.SystemServiceHooker.setHookEnable(r0)     // Catch: java.lang.Exception -> Laa
        L6b:
            return r1
        L6c:
            boolean r5 = com.xunmeng.pinduoduo.address.lbs.h.V()     // Catch: java.lang.Exception -> Laa
            if (r5 == 0) goto L7b
            boolean r5 = com.xunmeng.pinduoduo.basekit.util.RomOsUtil.d()     // Catch: java.lang.Exception -> Laa
            if (r5 == 0) goto L7b
            if (r10 != 0) goto L7b
            return r4
        L7b:
            boolean r10 = com.xunmeng.pinduoduo.address.lbs.h.S()     // Catch: java.lang.Exception -> Laa
            android.location.Location r10 = com.xunmeng.pinduoduo.address.lbs.location.d.b(r2, r8, r9, r10)     // Catch: java.lang.Exception -> Laa
            java.lang.String r5 = "\u0005\u00071Oz"
            com.xunmeng.core.log.Logger.logE(r3, r5, r6)     // Catch: java.lang.Exception -> Laa
            if (r10 != 0) goto L97
            boolean r10 = com.xunmeng.pinduoduo.address.lbs.h.S()     // Catch: java.lang.Exception -> Laa
            android.location.Location r10 = com.xunmeng.pinduoduo.address.lbs.location.d.b(r2, r7, r9, r10)     // Catch: java.lang.Exception -> Laa
            java.lang.String r9 = "\u0005\u00071OA"
            com.xunmeng.core.log.Logger.logE(r3, r9, r6)     // Catch: java.lang.Exception -> Laa
        L97:
            java.lang.String r9 = "\u0005\u00071OB\u0005\u0007%s"
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> Laa
            r2[r4] = r10     // Catch: java.lang.Exception -> Laa
            com.xunmeng.core.log.Logger.logV(r3, r9, r6, r2)     // Catch: java.lang.Exception -> Laa
            if (r10 == 0) goto La3
            goto La4
        La3:
            r1 = 0
        La4:
            if (r1 != 0) goto La9
            com.xunmeng.pinduoduo.service_hook.SystemServiceHooker.setHookEnable(r0)     // Catch: java.lang.Exception -> Laa
        La9:
            return r1
        Laa:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.address.lbs.a.p.c(java.lang.String, boolean):boolean");
    }

    public static boolean d() {
        if (com.xunmeng.pinduoduo.address.lbs.h.Q()) {
            return false;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_force_location_b23_5420", true) && Build.VERSION.SDK_INT < 23) {
            return true;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_force_location_meizu_be23_5420", true) && RomOsUtil.e()) {
            if (Build.VERSION.SDK_INT > 23) {
                return false;
            }
            return true;
        } else if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_force_location_huawei_be23_5420", true) && RomOsUtil.o()) {
            if (Build.VERSION.SDK_INT > 23) {
                return false;
            }
            return true;
        } else if (!RomOsUtil.d() || Build.VERSION.SDK_INT > 23) {
            return false;
        } else {
            return true;
        }
    }
}
