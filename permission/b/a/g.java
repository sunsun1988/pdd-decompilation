package com.xunmeng.pinduoduo.permission.b.a;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.Settings;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends com.xunmeng.pinduoduo.permission.b.d {
    private int s = -1;

    @Override // com.xunmeng.pinduoduo.permission.b.d
    public int o(Context context, String str) {
        String[] strArr = {str};
        if (Build.VERSION.SDK_INT >= 28) {
            return K(context, "content://com.vivo.permissionmanager.provider.permission/control_locked_screen_action", "pkgname = ?", strArr, "currentstate", 0);
        }
        if (L(context) == 2) {
            return K(context, "content://com.vivo.permissionmanager.provider.permission/control_locked_screen_action", "pkgname = ?", strArr, "currentstate", 0);
        }
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
        r8.s = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0057, code lost:
        r8.s = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int L(android.content.Context r9) {
        /*
            r8 = this;
            int r0 = r8.s
            r1 = -1
            if (r0 <= r1) goto L6
            return r0
        L6:
            if (r9 != 0) goto L9
            return r1
        L9:
            android.content.pm.PackageManager r9 = r9.getPackageManager()
            if (r9 != 0) goto L10
            return r1
        L10:
            r0 = 2
            r1 = 8
            r2 = 0
            java.lang.String r3 = "com.vivo.permissionmanager"
            android.content.pm.PackageInfo r3 = com.xunmeng.pinduoduo.aop_defensor.d.a(r9, r3, r1)     // Catch: java.lang.Exception -> L36
            if (r3 == 0) goto L36
            android.content.pm.ProviderInfo[] r3 = r3.providers     // Catch: java.lang.Exception -> L36
            if (r3 == 0) goto L36
            int r4 = r3.length     // Catch: java.lang.Exception -> L36
            r5 = 0
        L22:
            if (r5 >= r4) goto L36
            r6 = r3[r5]     // Catch: java.lang.Exception -> L36
            java.lang.String r6 = r6.authority     // Catch: java.lang.Exception -> L36
            java.lang.String r7 = "com.vivo.permissionmanager.provider.permission"
            boolean r6 = android.text.TextUtils.equals(r6, r7)     // Catch: java.lang.Exception -> L36
            if (r6 == 0) goto L33
            r8.s = r0     // Catch: java.lang.Exception -> L36
            goto L36
        L33:
            int r5 = r5 + 1
            goto L22
        L36:
            r3 = 1
            int r4 = r8.s     // Catch: java.lang.Exception -> L5d
            if (r4 >= r0) goto L5e
            java.lang.String r0 = "com.iqoo.secure"
            android.content.pm.PackageInfo r9 = com.xunmeng.pinduoduo.aop_defensor.d.a(r9, r0, r1)     // Catch: java.lang.Exception -> L5d
            if (r9 == 0) goto L5e
            android.content.pm.ProviderInfo[] r9 = r9.providers     // Catch: java.lang.Exception -> L5d
            if (r9 == 0) goto L5e
            int r0 = r9.length     // Catch: java.lang.Exception -> L5d
            r1 = 0
        L49:
            if (r1 >= r0) goto L5e
            r4 = r9[r1]     // Catch: java.lang.Exception -> L5d
            java.lang.String r4 = r4.authority     // Catch: java.lang.Exception -> L5d
            java.lang.String r5 = "com.iqoo.secure.provider.secureprovider"
            boolean r4 = android.text.TextUtils.equals(r4, r5)     // Catch: java.lang.Exception -> L5d
            if (r4 == 0) goto L5a
            r8.s = r3     // Catch: java.lang.Exception -> L5d
            goto L5e
        L5a:
            int r1 = r1 + 1
            goto L49
        L5d:
        L5e:
            int r9 = r8.s
            if (r9 >= r3) goto L64
            r8.s = r2
        L64:
            int r9 = r8.s
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.permission.b.a.g.L(android.content.Context):int");
    }

    @Override // com.xunmeng.pinduoduo.permission.b.d, com.xunmeng.pinduoduo.permission.b.a
    public int d(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                if (!Settings.canDrawOverlays(context.getApplicationContext())) {
                    return 2;
                }
                return 1;
            } catch (Exception e) {
                Logger.e("PermissionChecker", "FuntouchPermissionChecker.checkOverlay: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), e);
                return 3;
            }
        }
        String[] strArr = {com.xunmeng.pinduoduo.aop_defensor.l.F(context)};
        int L = L(context);
        if (L != 1) {
            if (L != 2) {
                int K = K(context, "content://com.vivo.permissionmanager.provider.permission/float_window_apps", "pkgname = ?", strArr, "currentmode", 0);
                if (K == 3) {
                    int K2 = K(context, "content://com.iqoo.secure.provider.secureprovider/allowfloatwindowapp", "pkgname = ?", strArr, "currentlmode", 0);
                    if (K2 == 3) {
                        return 1;
                    }
                    return K2;
                }
                return K;
            }
            return K(context, "content://com.vivo.permissionmanager.provider.permission/float_window_apps", "pkgname = ?", strArr, "currentmode", 0);
        }
        return K(context, "content://com.iqoo.secure.provider.secureprovider/allowfloatwindowapp", "pkgname = ?", strArr, "currentlmode", 0);
    }

    @Override // com.xunmeng.pinduoduo.permission.b.d
    public int q(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            return H(context, str, 24);
        }
        String[] strArr = {str};
        int L = L(context);
        if (L != 1) {
            if (L != 2) {
                int K = K(context, "content://com.vivo.permissionmanager.provider.permission/float_window_apps", "pkgname = ?", strArr, "currentmode", 0);
                if (K == 3) {
                    int K2 = K(context, "content://com.iqoo.secure.provider.secureprovider/allowfloatwindowapp", "pkgname = ?", strArr, "currentlmode", 0);
                    if (K2 == 3) {
                        return 1;
                    }
                    return K2;
                }
                return K;
            }
            return K(context, "content://com.vivo.permissionmanager.provider.permission/float_window_apps", "pkgname = ?", strArr, "currentmode", 0);
        }
        return K(context, "content://com.iqoo.secure.provider.secureprovider/allowfloatwindowapp", "pkgname = ?", strArr, "currentlmode", 0);
    }

    private int K(Context context, String str, String str2, String[] strArr, String str3, int i) {
        try {
            Cursor a2 = com.xunmeng.pinduoduo.sensitive_api_impl.a.a(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.permission.checker.a.g_0"), r.a(str), null, str2, strArr, null, "com.xunmeng.pinduoduo.permission.checker.a.g_0");
            if (a2 != null) {
                if (a2.moveToFirst()) {
                    int i2 = a2.getInt(a2.getColumnIndex(str3));
                    a2.close();
                    if (i2 == i) {
                        return 1;
                    }
                    return 2;
                }
                a2.close();
                return 3;
            }
            return 3;
        } catch (Exception e) {
            Logger.e("PermissionChecker", "FuntouchPermissionChecker.checkByContentResolver: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), e);
            return 3;
        }
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int e(Context context) {
        return o(context, com.xunmeng.pinduoduo.aop_defensor.l.F(context));
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int a(Context context) {
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int b(Context context) {
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int f(Context context) {
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.a
    public int j(Context context) {
        return 1;
    }

    @Override // com.xunmeng.pinduoduo.permission.b.d
    public int p(Context context, String str) {
        return 3;
    }
}
