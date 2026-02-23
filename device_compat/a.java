package com.xunmeng.pinduoduo.device_compat;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a g;
    private Class<? extends com.xunmeng.pinduoduo.device_compat.a.b> h;
    private com.xunmeng.pinduoduo.device_compat.a.b i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a e() {
        if (g == null) {
            g = new a();
        }
        return g;
    }

    public static com.xunmeng.pinduoduo.device_compat.d.a a() {
        return j().a();
    }

    public static com.xunmeng.pinduoduo.device_compat.b.a b() {
        return j().b();
    }

    public static com.xunmeng.pinduoduo.device_compat.shortcut.a c() {
        return j().c();
    }

    public static com.xunmeng.pinduoduo.device_compat.e.a d() {
        return j().d();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.xunmeng.pinduoduo.device_compat.a.b j() {
        /*
            com.xunmeng.pinduoduo.device_compat.a r0 = e()
            com.xunmeng.pinduoduo.device_compat.a.b r0 = r0.i
            if (r0 != 0) goto L30
            com.xunmeng.pinduoduo.device_compat.a r1 = e()
            java.lang.Class<? extends com.xunmeng.pinduoduo.device_compat.a.b> r1 = r1.h
            if (r1 == 0) goto L29
            java.lang.Object r1 = r1.newInstance()     // Catch: java.lang.Exception -> L1f
            com.xunmeng.pinduoduo.device_compat.a.b r1 = (com.xunmeng.pinduoduo.device_compat.a.b) r1     // Catch: java.lang.Exception -> L1f
            com.xunmeng.pinduoduo.device_compat.a r0 = e()     // Catch: java.lang.Exception -> L1d
            r0.i = r1     // Catch: java.lang.Exception -> L1d
            goto L28
        L1d:
            r0 = move-exception
            goto L23
        L1f:
            r1 = move-exception
            r3 = r1
            r1 = r0
            r0 = r3
        L23:
            java.lang.String r2 = "Pdd.DeviceCompat"
            com.xunmeng.core.log.Logger.e(r2, r0)
        L28:
            r0 = r1
        L29:
            if (r0 != 0) goto L30
            com.xunmeng.pinduoduo.device_compat.a.a r0 = new com.xunmeng.pinduoduo.device_compat.a.a
            r0.<init>()
        L30:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.device_compat.a.j():com.xunmeng.pinduoduo.device_compat.a.b");
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Class<? extends com.xunmeng.pinduoduo.device_compat.a.b> cls) {
        this.h = cls;
    }
}
