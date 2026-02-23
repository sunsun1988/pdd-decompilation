package com.xunmeng.pinduoduo.basekit.c;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.c.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g extends a {
    private static volatile g h;
    public final List<a.InterfaceC0484a> c = new CopyOnWriteArrayList();
    public ContentResolver d;
    private boolean i;
    private ContentObserver j;

    public static g e() {
        if (h == null) {
            synchronized (g.class) {
                if (h == null) {
                    h = new g();
                }
            }
        }
        return h;
    }

    private void k() {
        if (!this.i && Build.VERSION.SDK_INT >= 17) {
            com.xunmeng.pinduoduo.aop_defensor.b.a(this.d, Settings.Global.getUriFor("oplus_system_folding_mode"), false, this.j, "com.xunmeng.pinduoduo.basekit.device.OppoFoldCompat");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072IQ", "0");
            this.i = true;
        }
    }

    private void l() {
        com.xunmeng.pinduoduo.aop_defensor.b.b(this.d, this.j, "com.xunmeng.pinduoduo.basekit.device.OppoFoldCompat");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072J9", "0");
        this.i = false;
    }

    private g() {
        if (!g()) {
            return;
        }
        this.d = com.xunmeng.pinduoduo.sa.e.c.a(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.basekit.device.OppoFoldCompat");
        this.j = new ContentObserver(HandlerBuilder.generateMain(ThreadBiz.HX).buildOrigin("OppoFoldCompat#init")) { // from class: com.xunmeng.pinduoduo.basekit.c.g.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                String str;
                boolean z2;
                super.onChange(z);
                int i = Settings.Global.getInt(g.this.d, "oplus_system_folding_mode", -1);
                Object[] objArr = new Object[3];
                objArr[0] = Boolean.valueOf(z);
                if (uri != null) {
                    str = uri.toString();
                } else {
                    str = com.pushsdk.a.d;
                }
                objArr[1] = str;
                objArr[2] = Integer.valueOf(i);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072IN\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                Iterator V = l.V(g.this.c);
                while (V.hasNext()) {
                    a.InterfaceC0484a interfaceC0484a = (a.InterfaceC0484a) V.next();
                    if (interfaceC0484a != null) {
                        if (i == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        interfaceC0484a.b(z2);
                    }
                }
            }
        };
    }

    public static int f() {
        if (!g() || Build.VERSION.SDK_INT < 17) {
            return -1;
        }
        return Settings.Global.getInt(com.xunmeng.pinduoduo.sa.e.c.a(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.basekit.device.OppoFoldCompat"), "oplus_system_folding_mode", -1);
    }

    public static boolean g() {
        boolean hasSystemFeature = NewBaseApplication.getContext().getPackageManager().hasSystemFeature("oplus.feature.largescreen");
        Logger.logI("Pdd.OppoFoldCompat", "isFoldModel.isLargeScreen:" + hasSystemFeature, "0");
        return hasSystemFeature;
    }

    @Override // com.xunmeng.pinduoduo.basekit.c.a
    public void a(a.InterfaceC0484a interfaceC0484a) {
        if (!g()) {
            return;
        }
        k();
        if (!this.c.contains(interfaceC0484a)) {
            this.c.add(interfaceC0484a);
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.c.a
    public void b(a.InterfaceC0484a interfaceC0484a) {
        if (!g()) {
            return;
        }
        this.c.remove(interfaceC0484a);
        if (l.u(this.c) <= 0) {
            l();
        }
    }
}
