package com.xunmeng.pinduoduo.basekit.c;

import android.content.ComponentCallbacks;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.c.a;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j extends a {
    private static volatile j h;
    private volatile boolean i;
    public int c = -1;
    public final List<a.InterfaceC0484a> d = new CopyOnWriteArrayList();
    private final ComponentCallbacks j = new ComponentCallbacks() { // from class: com.xunmeng.pinduoduo.basekit.c.j.1
        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            boolean z;
            Logger.logI("HonorFoldCompat", "onConfigurationChanged:" + configuration, "0");
            int f = j.f();
            Logger.logI("HonorFoldCompat", "onConfigurationChanged.displayMode:" + f, "0");
            if (f != j.this.c) {
                j.this.c = f;
                Iterator V = l.V(j.this.d);
                while (V.hasNext()) {
                    a.InterfaceC0484a interfaceC0484a = (a.InterfaceC0484a) V.next();
                    if (f == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    interfaceC0484a.b(z);
                }
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int m(android.content.ContentResolver r3) {
        /*
            r0 = 0
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Le
            r2 = 17
            if (r1 < r2) goto L17
            java.lang.String r1 = "hn_fold_display_mode_prepare"
            int r3 = android.provider.Settings.Global.getInt(r3, r1)     // Catch: java.lang.Exception -> Le
            goto L18
        Le:
            java.lang.String r3 = ""
            java.lang.String r1 = "\u0005\u00072Jj"
            java.lang.String r2 = "0"
            com.xunmeng.core.log.Logger.logE(r3, r1, r2)
        L17:
            r3 = 0
        L18:
            r1 = 1
            if (r3 != r1) goto L1c
            return r1
        L1c:
            r1 = 2
            if (r3 != r1) goto L20
            return r0
        L20:
            r3 = -1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basekit.c.j.m(android.content.ContentResolver):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int n(android.content.ContentResolver r3) {
        /*
            r0 = 0
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Le
            r2 = 17
            if (r1 < r2) goto L17
            java.lang.String r1 = "hw_fold_display_mode_prepare"
            int r3 = android.provider.Settings.Global.getInt(r3, r1)     // Catch: java.lang.Exception -> Le
            goto L18
        Le:
            java.lang.String r3 = ""
            java.lang.String r1 = "\u0005\u00072JI"
            java.lang.String r2 = "0"
            com.xunmeng.core.log.Logger.logE(r3, r1, r2)
        L17:
            r3 = 0
        L18:
            r1 = 1
            if (r3 != r1) goto L1c
            return r1
        L1c:
            r1 = 2
            if (r3 != r1) goto L20
            return r0
        L20:
            r0 = 3
            if (r3 != r0) goto L24
            return r1
        L24:
            r3 = -1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basekit.c.j.n(android.content.ContentResolver):int");
    }

    public static j e() {
        if (h == null) {
            synchronized (j.class) {
                if (h == null) {
                    h = new j();
                }
            }
        }
        return h;
    }

    private void k() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Jb", "0");
        this.i = false;
        NewBaseApplication.getContext().unregisterComponentCallbacks(this.j);
    }

    private void l() {
        if (this.i) {
            return;
        }
        this.i = true;
        Context context = NewBaseApplication.getContext();
        this.c = f();
        Logger.logI("HonorFoldCompat", "init.displayMode:" + this.c, "0");
        context.registerComponentCallbacks(this.j);
    }

    private j() {
    }

    public static int f() {
        if (!g()) {
            return -1;
        }
        ContentResolver a2 = com.xunmeng.pinduoduo.sa.e.c.a(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.basekit.device.b_4");
        if (RomOsUtil.q()) {
            return m(a2);
        }
        if (!RomOsUtil.p()) {
            return -1;
        }
        return n(a2);
    }

    public static boolean g() {
        boolean z;
        boolean z2 = true;
        if (!RomOsUtil.p() && !RomOsUtil.q()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        PackageManager packageManager = NewBaseApplication.getContext().getPackageManager();
        if (!packageManager.hasSystemFeature("com.hihonor.hardware.sensor.posture") && !packageManager.hasSystemFeature("com.huawei.hardware.sensor.posture")) {
            z2 = false;
        }
        Logger.logI("HonorFoldCompat", "isFoldModel:" + z2, "0");
        return z2;
    }

    @Override // com.xunmeng.pinduoduo.basekit.c.a
    public void a(a.InterfaceC0484a interfaceC0484a) {
        if (!g() || this.d.contains(interfaceC0484a)) {
            return;
        }
        this.d.add(interfaceC0484a);
        Logger.logI("HonorFoldCompat", "register:" + interfaceC0484a, "0");
        l();
    }

    @Override // com.xunmeng.pinduoduo.basekit.c.a
    public void b(a.InterfaceC0484a interfaceC0484a) {
        if (!g()) {
            return;
        }
        this.d.remove(interfaceC0484a);
        if (l.u(this.d) <= 0) {
            k();
        }
    }
}
