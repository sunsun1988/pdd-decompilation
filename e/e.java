package com.xunmeng.pinduoduo.e;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    private static final Map<String, a> g = new HashMap();
    private static volatile boolean h;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f14373a;
        public boolean b;

        public String toString() {
            return "AbModel{abKey='" + this.f14373a + "', defaultValue=" + this.b + '}';
        }

        public a(String str, boolean z) {
            this.f14373a = str;
            this.b = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final com.xunmeng.pinduoduo.mmkv.a f14374a = com.xunmeng.pinduoduo.ag.a.d("multi_process_cold_start", true, "Startup");
    }

    public static void b() {
        final ArrayList arrayList;
        try {
            h = true;
            Map<String, a> map = g;
            synchronized (map) {
                arrayList = new ArrayList(map.values());
                map.clear();
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000728h\u0005\u0007%s", "0", arrayList);
            i(arrayList);
            AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e(arrayList) { // from class: com.xunmeng.pinduoduo.e.f

                /* renamed from: a  reason: collision with root package name */
                private final List f14375a;

                @Override // com.xunmeng.core.ab.api.e
                public void b() {
                    e.f(this.f14375a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14375a = arrayList;
                }
            });
            if (AbTest.instance().isFlowControl("app_startup_ab_remove_useless_key_6170", false)) {
                j();
            }
        } catch (Throwable th) {
            Logger.e("StartupAbHelper", th);
        }
    }

    public static boolean c(String str, boolean z) {
        return a(str, z, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(List list) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007291\u0005\u0007%s", "0", list);
        i(list);
    }

    @Deprecated
    public static boolean a(String str, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        try {
            com.xunmeng.pinduoduo.mmkv.a l = l();
            if (h) {
                boolean isFlowControl = AbTest.instance().isFlowControl(str, z);
                Logger.logI(com.pushsdk.a.d, "\u0005\u000727d\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(isFlowControl));
                if (AbTest.instance().isFlowControl("app_startup_add_ab_exp_in_idle_63600", false) && l.getBoolean(str, z) != isFlowControl) {
                    l.putBoolean(str, isFlowControl).apply();
                }
                return isFlowControl;
            }
            boolean z3 = l.getBoolean(str, z);
            Map<String, a> map = g;
            synchronized (map) {
                map.put(str, new a(str, z));
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000727f\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z3));
            if (com.xunmeng.pinduoduo.e.a.b().a()) {
                if (z3 == AbTest.instance().isFlowControl(str, z)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000727K\u0005\u0007%s", "0", str);
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000727O\u0005\u0007%s", "0", str);
                }
            }
            return z3;
        } catch (Throwable th) {
            Logger.e("StartupAbHelper", th);
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d() {
        String[] i = k().i();
        if (i != null) {
            for (String str : i) {
                if (!AbTest.instance().isFlowControl(str, false) && AbTest.instance().isFlowControl(str, true)) {
                    k().remove(str);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000728m\u0005\u0007%s", "0", str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(List list) {
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                boolean isFlowControl = AbTest.instance().isFlowControl(aVar.f14373a, aVar.b);
                com.xunmeng.pinduoduo.mmkv.a l = l();
                boolean z = l.getBoolean(aVar.f14373a, aVar.b);
                if (isFlowControl != z) {
                    l.putBoolean(aVar.f14373a, isFlowControl);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000728V\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", aVar.f14373a, Boolean.valueOf(z), Boolean.valueOf(isFlowControl));
                }
            }
        } catch (Throwable th) {
            Logger.e("StartupAbHelper", th);
        }
    }

    private static void i(final List<a> list) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Startup, "StartupAbHelper#refreshAb", new Runnable(list) { // from class: com.xunmeng.pinduoduo.e.g

            /* renamed from: a  reason: collision with root package name */
            private final List f14376a;

            @Override // java.lang.Runnable
            public void run() {
                e.e(this.f14376a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14376a = list;
            }
        });
    }

    private static void j() {
        if (com.aimi.android.common.build.b.i()) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Startup, "StartupAbHelper#removeDefaultValueAb", h.f14377a);
        }
    }

    private static com.xunmeng.pinduoduo.mmkv.a l() {
        return k();
    }

    private static com.xunmeng.pinduoduo.mmkv.a k() {
        return b.f14374a;
    }
}
