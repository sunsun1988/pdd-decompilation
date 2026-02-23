package com.xunmeng.pinduoduo.vita.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.g;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.arch.vita.model.ScanCompInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.o;
import com.xunmeng.pinduoduo.arch.vita.utils.z;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static volatile b f25226a;
    private static Class<? extends b> m;
    public static final com.xunmeng.pinduoduo.mmkv.a b = new MMKVCompat.a(MMKVModuleSource.BS, "vita-debugger").a(MMKVCompat.ProcessMode.multiProcess).e().f();
    private static boolean n = false;
    public static boolean c = false;
    public static String d = com.pushsdk.a.d;
    private static String o = null;
    private static final e p = e.a();
    private static final g.a q = new g.a() { // from class: com.xunmeng.pinduoduo.vita.a.a.1
        @Override // com.xunmeng.pinduoduo.arch.vita.g.a
        public void a(boolean z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075xx", "0");
            a.i();
        }
    };

    private static void s(final String str) {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00075yH\u0005\u0007%s", "0", str);
        d = str;
        k.a().e().c(str, new g.c() { // from class: com.xunmeng.pinduoduo.vita.a.a.2
            @Override // com.xunmeng.pinduoduo.arch.vita.g.c
            public void a() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075xU\u0005\u0007%s", "0", str);
                a.c = false;
                a.b.putLong("KEY_VITA_LATEST_UPDATE_TIME", System.currentTimeMillis());
                a.f25226a.g((ScanCompInfo) o.d(a.d, ScanCompInfo.class));
                a.i();
            }
        }, new g.b() { // from class: com.xunmeng.pinduoduo.vita.a.a.3
            @Override // com.xunmeng.pinduoduo.arch.vita.g.b
            public void a() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075xU\u0005\u0007%s", "0", str);
                a.c = true;
                a.b.putLong("KEY_VITA_LATEST_UPDATE_TIME", System.currentTimeMillis());
                a.i();
            }
        });
    }

    static {
        t();
    }

    public static b e() {
        if (f25226a == null) {
            synchronized (b.class) {
                if (f25226a == null) {
                    f25226a = r();
                    if (f25226a == null) {
                        com.xunmeng.pinduoduo.arch.vita.d.f.a("DummyVitaTransProto");
                        f25226a = new d();
                    }
                    f();
                }
            }
        }
        return f25226a;
    }

    public static void f() {
        boolean b2 = f25226a.b();
        g(b2);
        if (b2) {
            i();
        }
    }

    public static void g(boolean z) {
        if (n == z) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075xz\u0005\u0007%b", "0", Boolean.valueOf(z));
        n = z;
        k.a().e().a(z);
    }

    public static void j(String str) {
        if (str != null && !l.R(str, o)) {
            i();
            o = str;
        }
    }

    private static b r() {
        b bVar = f25226a;
        if (bVar == null) {
            try {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075xy\u0005\u0007%s", "0", m.getName());
                Constructor<? extends b> declaredConstructor = m.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(new Object[0]);
            } catch (Exception e) {
                Logger.e("VitaDebugger.VitaScanDebug", "VitaTransProto#newInstance fails: ", e);
                return bVar;
            }
        }
        return bVar;
    }

    private static void t() {
        m = com.xunmeng.pinduoduo.vita.adapter.f.a.class;
    }

    public static void h(String str, boolean z) {
        if (z.b() && l.R("component", str)) {
            g(z);
        }
    }

    public static void i() {
        if (!z.b()) {
            return;
        }
        long j = b.getLong("KEY_VITA_LATEST_UPDATE_TIME", 0L);
        List<ScanCompInfo> i = k.a().e().i();
        ArrayList arrayList = new ArrayList(l.u(i));
        Iterator V = l.V(i);
        while (V.hasNext()) {
            ScanCompInfo scanCompInfo = (ScanCompInfo) V.next();
            if (scanCompInfo != null) {
                arrayList.add(scanCompInfo.componentId);
            }
        }
        boolean z = c;
        String str = com.pushsdk.a.d;
        if (z) {
            ScanCompInfo scanCompInfo2 = (ScanCompInfo) o.d(d, ScanCompInfo.class);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075xT\u0005\u0007%s", "0", scanCompInfo2.componentId);
            str = scanCompInfo2.componentId;
        }
        f25226a.c(j, arrayList, str);
        p.b();
    }

    public static void k(String str) {
        if (!z.b() || TextUtils.isEmpty(str)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075yc\u0005\u0007%s", "0", str);
        c e = e().e(str);
        if (l.R("component", e.f25227a)) {
            if (TextUtils.isEmpty(e.b)) {
                k.a().e().d(null, q);
            } else {
                k.a().e().d(e.b, q);
            }
        }
    }

    public static void l() {
        f f = e().f();
        if (f != null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075yG\u0005\u0007%s", "0", f.c);
            if (z.b() && l.R("component", f.c)) {
                s(f.d);
            }
        }
    }
}
