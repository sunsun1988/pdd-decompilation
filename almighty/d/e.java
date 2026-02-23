package com.xunmeng.pinduoduo.almighty.d;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cc.suitalk.ipcinvoker.type.IPCVoid;
import com.xunmeng.almighty.config.AlmightyConfigSystem;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e implements AlmightyConfigSystem {
    public static final Map<String, com.xunmeng.core.config.d> i = new HashMap();
    private final Map<String, Set<com.xunmeng.almighty.config.a.d>> m = new HashMap();
    private final Map<String, Set<com.xunmeng.almighty.config.a.a>> n = new HashMap();
    private final Map<String, Boolean> o = new HashMap();
    private final Set<com.xunmeng.almighty.config.a.b> p = new HashSet();
    private final Set<com.xunmeng.almighty.config.a.c> q = new HashSet();
    private final Set<com.xunmeng.almighty.config.a.b> r = new HashSet();
    private final cc.suitalk.ipcinvoker.event.b<Bundle> s;
    private final cc.suitalk.ipcinvoker.event.b<Bundle> t;
    private final cc.suitalk.ipcinvoker.event.b<Bundle> u;
    private String v;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a implements cc.suitalk.ipcinvoker.b<String, IPCVoid> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(String str, final cc.suitalk.ipcinvoker.c<IPCVoid> cVar) {
            cc.suitalk.ipcinvoker.c<IPCVoid> cVar2 = new cc.suitalk.ipcinvoker.c<IPCVoid>() { // from class: com.xunmeng.pinduoduo.almighty.d.e.a.1
                @Override // cc.suitalk.ipcinvoker.c
                /* renamed from: c */
                public void i(IPCVoid iPCVoid) {
                    cc.suitalk.ipcinvoker.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.i(iPCVoid);
                    }
                }
            };
            if (TextUtils.isEmpty(str)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071Ri", "0");
                cVar2.i(null);
                return;
            }
            synchronized (e.i) {
                if (((com.xunmeng.core.config.d) com.xunmeng.pinduoduo.aop_defensor.l.h(e.i, str)) != null) {
                    cVar2.i(null);
                    return;
                }
                com.xunmeng.core.config.d dVar = new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.almighty.d.e.a.2
                    @Override // com.xunmeng.core.config.d
                    public void onConfigChanged(String str2, String str3, String str4) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Rg\u0005\u0007%s\u0005\u0007%s", "0", str2, str4);
                        com.xunmeng.pinduoduo.almighty.e.g.d(str2, str3, str4);
                    }
                };
                com.xunmeng.pinduoduo.aop_defensor.l.I(e.i, str, dVar);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071RA\u0005\u0007%s\u0005\u0007%d", "0", str, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(dVar)));
                Configuration.getInstance().registerListener(str, dVar);
                cVar2.i(null);
            }
        }

        private a() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class b implements cc.suitalk.ipcinvoker.b<IPCVoid, Boolean> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(IPCVoid iPCVoid, cc.suitalk.ipcinvoker.c<Boolean> cVar) {
            if (cVar != null) {
                cVar.i(Boolean.valueOf(com.xunmeng.pinduoduo.arch.config.m.j().r(2)));
            }
        }

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class c implements cc.suitalk.ipcinvoker.b<String, IPCVoid> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(String str, final cc.suitalk.ipcinvoker.c<IPCVoid> cVar) {
            cc.suitalk.ipcinvoker.c<IPCVoid> cVar2 = new cc.suitalk.ipcinvoker.c<IPCVoid>() { // from class: com.xunmeng.pinduoduo.almighty.d.e.c.1
                @Override // cc.suitalk.ipcinvoker.c
                /* renamed from: c */
                public void i(IPCVoid iPCVoid) {
                    cc.suitalk.ipcinvoker.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.i(iPCVoid);
                    }
                }
            };
            if (TextUtils.isEmpty(str)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071RE", "0");
                cVar2.i(null);
                return;
            }
            synchronized (e.i) {
                com.xunmeng.core.config.d dVar = (com.xunmeng.core.config.d) com.xunmeng.pinduoduo.aop_defensor.l.h(e.i, str);
                if (dVar == null) {
                    cVar2.i(null);
                    return;
                }
                e.i.remove(str);
                Logger.logD(com.pushsdk.a.d, "\u0005\u00071RF\u0005\u0007%s", "0", str);
                Configuration.getInstance().unregisterListener(str, dVar);
                cVar2.i(null);
            }
        }

        private c() {
        }
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public synchronized void b(String str, com.xunmeng.almighty.config.a.d dVar) {
        c("almighty", str, dVar);
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public void a(com.xunmeng.almighty.config.a.b bVar) {
        synchronized (this.p) {
            this.p.add(bVar);
        }
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public void c(String str, String str2, com.xunmeng.almighty.config.a.d dVar) {
        String str3 = str + "." + str2;
        synchronized (this.m) {
            Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.m, str3);
            if (set == null) {
                set = new HashSet();
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.m, str3, set);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Rk\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            set.add(dVar);
            if (set.size() == 1) {
                com.xunmeng.almighty.client.h.b.c(this.v, str3, a.class, 2500);
            }
        }
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public void d(String str, com.xunmeng.almighty.config.a.d dVar) {
        e("almighty", str, dVar);
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public void e(String str, String str2, com.xunmeng.almighty.config.a.d dVar) {
        String str3 = str + "." + str2;
        synchronized (this.m) {
            Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.m, str3);
            if (set == null) {
                return;
            }
            set.remove(dVar);
            if (set.isEmpty()) {
                this.m.remove(str3);
                com.xunmeng.almighty.client.h.b.b(this.v, str3, c.class, null);
            }
        }
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public void f(String str, com.xunmeng.almighty.config.a.a aVar) {
        synchronized (this.n) {
            Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.n, str);
            if (set == null) {
                set = new HashSet();
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, str, set);
            }
            boolean isHitTest = isHitTest(str, false);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.o, str, Boolean.valueOf(isHitTest));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Ry\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(isHitTest));
            set.add(aVar);
        }
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public void g(String str, com.xunmeng.almighty.config.a.a aVar) {
        synchronized (this.n) {
            Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.n, str);
            if (set == null) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071RO\u0005\u0007%s", "0", str);
            set.remove(aVar);
            if (set.isEmpty()) {
                this.n.remove(str);
                this.o.remove(str);
            }
        }
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public String getString(String str, String str2) {
        return getString("almighty", str, str2);
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public void h(com.xunmeng.almighty.config.a.c cVar) {
        Boolean bool = (Boolean) com.xunmeng.almighty.client.h.b.c(this.v, null, b.class, 2500);
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            cVar.a(true);
        }
        synchronized (this.q) {
            this.q.add(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(Bundle bundle) {
        int size;
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("key");
        String string2 = bundle.getString("currentValue");
        if (TextUtils.isEmpty(string)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071S1", "0");
            return;
        }
        synchronized (this.m) {
            Set<com.xunmeng.almighty.config.a.d> set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.m, string);
            if (set == null) {
                size = 0;
            } else {
                size = set.size();
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Se\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", string, string2, Integer.valueOf(size));
            if (set == null) {
                return;
            }
            int indexOf = string.indexOf(46);
            if (indexOf == -1) {
                return;
            }
            String b2 = com.xunmeng.pinduoduo.aop_defensor.i.b(string, 0, indexOf);
            String a2 = com.xunmeng.pinduoduo.aop_defensor.i.a(string, indexOf + 1);
            for (com.xunmeng.almighty.config.a.d dVar : set) {
                dVar.b(b2, a2, string2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(Bundle bundle) {
        final boolean isHitTest;
        synchronized (this.r) {
            for (final com.xunmeng.almighty.config.a.b bVar : this.r) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Almighty, "Almighty#AbChangeCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.almighty.d.e.3
                    @Override // java.lang.Runnable
                    public void run() {
                        bVar.a();
                    }
                });
            }
        }
        synchronized (this.n) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00071Sr\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(this.r.size()), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.M(this.n)));
            for (final String str : this.n.keySet()) {
                Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, str);
                if (bool != null && (isHitTest = isHitTest(str, false)) != com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.o, str, Boolean.valueOf(isHitTest));
                    Set<com.xunmeng.almighty.config.a.a> set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.n, str);
                    if (set != null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071ST\u0005\u0007%s\u0005\u0007%b\u0005\u0007%d", "0", str, Boolean.valueOf(isHitTest), Integer.valueOf(set.size()));
                        for (final com.xunmeng.almighty.config.a.a aVar : set) {
                            ThreadPool.getInstance().ioTask(ThreadBiz.Almighty, "Almighty#AbItemChangeCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.almighty.d.e.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    aVar.a(str, isHitTest);
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(Bundle bundle) {
        final boolean z;
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("checkUpdate");
        String string2 = bundle.getString("updateResult");
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("update_success", string2)) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00071Tc", "0");
            synchronized (this.p) {
                for (final com.xunmeng.almighty.config.a.b bVar : this.p) {
                    ThreadPool.getInstance().ioTask(ThreadBiz.Almighty, "Almighty#ConfigChangeCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.almighty.d.e.1
                        @Override // java.lang.Runnable
                        public void run() {
                            bVar.a();
                        }
                    });
                }
            }
        }
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R("not_update", string) && !com.xunmeng.pinduoduo.aop_defensor.l.R("update_success", string2)) {
            z = false;
        } else {
            z = true;
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00071Tv\u0005\u0007%b", "0", Boolean.valueOf(z));
        synchronized (this.q) {
            for (final com.xunmeng.almighty.config.a.c cVar : this.q) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Almighty, "Almighty#ConfigUpdateCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.almighty.d.e.2
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.a(z);
                    }
                });
            }
        }
    }

    public e(Context context) {
        String b2 = com.xunmeng.almighty.l.b.b(context);
        b2 = b2 == null ? com.pushsdk.a.d : b2;
        this.v = b2;
        com.xunmeng.almighty.client.h.c cVar = new com.xunmeng.almighty.client.h.c(b2, com.xunmeng.pinduoduo.almighty.e.g.class);
        this.s = cVar;
        com.xunmeng.almighty.client.h.c cVar2 = new com.xunmeng.almighty.client.h.c(b2, com.xunmeng.pinduoduo.almighty.e.e.class);
        this.t = cVar2;
        com.xunmeng.almighty.client.h.c cVar3 = new com.xunmeng.almighty.client.h.c(b2, com.xunmeng.pinduoduo.almighty.e.a.class);
        this.u = cVar3;
        cc.suitalk.ipcinvoker.event.c cVar4 = new cc.suitalk.ipcinvoker.event.c(this) { // from class: com.xunmeng.pinduoduo.almighty.d.f

            /* renamed from: a  reason: collision with root package name */
            private final e f6314a;

            @Override // cc.suitalk.ipcinvoker.c
            public void i(Object obj) {
                this.f6314a.l((Bundle) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6314a = this;
            }
        };
        cc.suitalk.ipcinvoker.event.c cVar5 = new cc.suitalk.ipcinvoker.event.c(this) { // from class: com.xunmeng.pinduoduo.almighty.d.g

            /* renamed from: a  reason: collision with root package name */
            private final e f6315a;

            @Override // cc.suitalk.ipcinvoker.c
            public void i(Object obj) {
                this.f6315a.k((Bundle) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6315a = this;
            }
        };
        cc.suitalk.ipcinvoker.event.c cVar6 = new cc.suitalk.ipcinvoker.event.c(this) { // from class: com.xunmeng.pinduoduo.almighty.d.h

            /* renamed from: a  reason: collision with root package name */
            private final e f6316a;

            @Override // cc.suitalk.ipcinvoker.c
            public void i(Object obj) {
                this.f6316a.j((Bundle) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6316a = this;
            }
        };
        cVar2.c(cVar4);
        cVar.c(cVar6);
        cVar3.c(cVar5);
        if (TextUtils.equals(b2, cc.suitalk.ipcinvoker.e.g())) {
            Configuration.getInstance().registerConfigStatListener(i.b);
            AbTest.instance().addAbChangeListener(j.f6317a);
        }
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public String getAbTestString(String str, String str2) {
        return AbTest.optional().c(str, str2);
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public String getString(String str, String str2, String str3) {
        Configuration configuration = Configuration.getInstance();
        return configuration.getConfiguration(str + "." + str2, str3);
    }

    @Override // com.xunmeng.almighty.config.AlmightyConfigSystem
    public boolean isHitTest(String str, boolean z) {
        return AbTest.instance().isFlowControl(str, z);
    }
}
