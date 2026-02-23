package com.xunmeng.pinduoduo.image_search.new_version.localFocus;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.bean.AlmightyAiCode;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.image_search.new_version.localFocus.i;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    private static Boolean l;

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.almighty.service.ai.a f16565a = com.xunmeng.almighty.service.ai.a.V();
    private com.xunmeng.pinduoduo.arch.foundation.a.a<a> m;
    private Runnable n;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_search.new_version.localFocus.i$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.b> {
        final /* synthetic */ com.xunmeng.almighty.service.ai.bean.b b;
        final /* synthetic */ String c;

        @Override // com.xunmeng.almighty.bean.AlmightyCallback
        /* renamed from: e */
        public void callback(com.xunmeng.almighty.bean.b bVar) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073JQ\u0005\u0007%s", "0", String.valueOf(com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar)));
            if (z.a()) {
                boolean z = com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar) == AlmightyAiCode.SUCCESS.getValue();
                if (com.xunmeng.pinduoduo.image_search.h.d.J() && !z) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073JW", "0");
                    if (i.this.f16565a != null) {
                        i.this.f16565a.x(NewBaseApplication.getContext(), this.b, new AlmightyCallback(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.m

                            /* renamed from: a  reason: collision with root package name */
                            private final i.AnonymousClass1 f16570a;

                            @Override // com.xunmeng.almighty.bean.AlmightyCallback
                            public void callback(Object obj) {
                                this.f16570a.f((com.xunmeng.almighty.bean.b) obj);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f16570a = this;
                            }
                        });
                        return;
                    }
                    return;
                }
                i.this.d(z, 2);
            } else if (com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar) != AlmightyAiCode.SUCCESS.getValue()) {
                if (com.xunmeng.pinduoduo.image_search.h.d.k()) {
                    com.xunmeng.pinduoduo.app_search_common.g.c.a(546663, String.valueOf(com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar)));
                }
                if (com.xunmeng.pinduoduo.apollo.a.l().s("app_image_search_load_thin_component_5720", true)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ks", "0");
                    i.this.f(this.c);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Kt", "0");
                i.this.g(this.c);
                i.this.d(false, 1);
            } else {
                i.this.d(true, 1);
            }
        }

        AnonymousClass1(com.xunmeng.almighty.service.ai.bean.b bVar, String str) {
            this.b = bVar;
            this.c = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(com.xunmeng.almighty.bean.b bVar) {
            boolean z;
            if (com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar) == AlmightyAiCode.SUCCESS.getValue()) {
                z = true;
            } else {
                z = false;
            }
            Logger.logI("PDD.ImageSearchComponentFlowManager", "preload simple ret: " + z, "0");
            i.this.d(z, 2);
        }

        @Override // com.xunmeng.almighty.bean.c
        public void a() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f16566a;
        public int b;

        public String toString() {
            return "ImageSearchCompStatusInfo{success=" + this.f16566a + ", compType=" + this.b + '}';
        }

        public a(boolean z, int i) {
            this.f16566a = z;
            this.b = i;
        }
    }

    public synchronized void d(boolean z, int i) {
        if (this.m != null) {
            a aVar = new a(z, i);
            PLog.logI("PDD.ImageSearchComponentFlowManager", "notifyModelState:" + aVar.toString(), "0");
            this.m.a(aVar);
            this.m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(String str, com.xunmeng.almighty.bean.b bVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Mb\u0005\u0007%s", "0", Integer.valueOf(bVar.f1811a.getValue()));
        if (bVar.f1811a == AlmightyAiCode.SUCCESS) {
            d(true, 0);
        } else {
            d(false, 0);
        }
        g(str);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(this.n);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(com.xunmeng.almighty.bean.b bVar) {
        String str = "preloadComponent preload error  status=" + com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar);
        PLog.logI("PDD.ImageSearchComponentFlowManager", str, "0");
        if (com.xunmeng.pinduoduo.image_search.h.d.k() && com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.j(bVar) != AlmightyAiCode.SUCCESS.getValue()) {
            com.xunmeng.pinduoduo.app_search_common.g.c.a(546661, str);
        }
    }

    private void o(com.xunmeng.almighty.service.ai.bean.b bVar, String str) {
        if (this.f16565a == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073LD", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073LE", "0");
        this.f16565a.C(NewBaseApplication.getContext(), bVar, new AnonymousClass1(bVar, str));
    }

    public void c(com.xunmeng.pinduoduo.arch.foundation.a.a<a> aVar, String str) {
        this.m = aVar;
        String g = com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.g();
        if (z.a()) {
            g = com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.h();
            if (!e()) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073JT", "0");
                d(false, 2);
                return;
            } else if (this.f16565a == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073Kz", "0");
                d(false, 2);
                return;
            }
        } else if (!e()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073JT", "0");
            d(false, 1);
            return;
        } else if (this.f16565a == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Kz", "0");
            d(false, 1);
            return;
        }
        o(com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.a(g, str), str);
    }

    public void f(final String str) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073LF", "0");
        System.currentTimeMillis();
        h(new AlmightyCallback(this, str) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.j

            /* renamed from: a  reason: collision with root package name */
            private final i f16567a;
            private final String b;

            @Override // com.xunmeng.almighty.bean.AlmightyCallback
            public void callback(Object obj) {
                this.f16567a.k(this.b, (com.xunmeng.almighty.bean.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16567a = this;
                this.b = str;
            }
        }, str);
        this.n = new o(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.k

            /* renamed from: a  reason: collision with root package name */
            private final i f16568a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f16568a.j((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16568a = this;
            }
        });
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("ImageSearchComponentFlowManager#tryLoadThinComponent", this.n, com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.c());
    }

    public void g(String str) {
        com.xunmeng.almighty.service.ai.a aVar = this.f16565a;
        if (aVar != null) {
            aVar.x(NewBaseApplication.getContext(), com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.a(com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.g(), str), l.f16569a);
        }
    }

    public void h(AlmightyCallback almightyCallback, String str) {
        com.xunmeng.almighty.service.ai.a aVar = this.f16565a;
        if (aVar != null) {
            aVar.x(NewBaseApplication.getContext(), com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.a(com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.i(), str), almightyCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(String str) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073LH", "0");
        d(false, 0);
    }

    public static boolean e() {
        if (z.a()) {
            Boolean valueOf = Boolean.valueOf(com.xunmeng.pinduoduo.image_search.h.d.b("ab_image_search_local_scan_low_machine_6100", true));
            l = valueOf;
            return com.xunmeng.pinduoduo.aop_defensor.p.g(valueOf);
        }
        if (l == null) {
            l = Boolean.valueOf(com.xunmeng.pinduoduo.image_search.h.d.b("ab_image_search_local_scan_switch_6100", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(l);
    }

    public com.xunmeng.almighty.service.ai.a b() {
        return this.f16565a;
    }
}
