package com.xunmeng.pinduoduo.lego.v8.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.widget.Toast;
import com.aimi.android.hybrid.bridge.Bridge;
import com.aimi.android.hybrid.bridge.Bridge$$CC;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.bridge.Request;
import com.aimi.android.hybrid.bridge.Response;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.hybrid.host.FragmentHybridHost;
import com.xunmeng.pinduoduo.lego.v8.core.g;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.event.OnPagePullToRefreshEvent;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g implements s {
    private static PddHandler M;
    private Object G;
    private com.aimi.android.hybrid.b.a H;
    private AtomicInteger J;
    private FragmentHybridHost K;

    /* renamed from: a  reason: collision with root package name */
    public c f16848a;
    public com.aimi.android.hybrid.b.i b;
    public Page c;
    public Map<Integer, Object> e;
    public String h;
    private int I = 0;
    public Map<String, t> d = new HashMap();
    public boolean f = false;
    private int L = 10000000;
    public Map<Integer, Object[]> g = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a implements com.aimi.android.hybrid.b.i {
        private Bridge.CallNativeHandler d;

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public void callback(long j, final Response response) {
            final int i = (int) j;
            com.xunmeng.pinduoduo.lego.a.f(new Runnable(this, response, i) { // from class: com.xunmeng.pinduoduo.lego.v8.core.i

                /* renamed from: a  reason: collision with root package name */
                private final g.a f16851a;
                private final Response b;
                private final int c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16851a.c(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16851a = this;
                    this.b = response;
                    this.c = i;
                }
            });
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(String str, Object obj) {
            Object j = g.this.j();
            if (j != null) {
                try {
                    if (j instanceof Parser.Node) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new Parser.Node(-1000000L));
                        arrayList.add(new Parser.Node(0L));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", str);
                        jSONObject.put("payload", obj);
                        arrayList.add(com.xunmeng.el.v8.c.a.d(jSONObject));
                        g.this.f16848a.cf().s((Parser.Node) j, arrayList);
                    } else {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("name", str);
                        jSONObject2.put("payload", obj);
                        g.this.f16848a.cf().x((com.xunmeng.pinduoduo.m2.core.ah) j, new com.xunmeng.pinduoduo.m2.core.ah[]{new com.xunmeng.pinduoduo.m2.core.ah(-1000000L), new com.xunmeng.pinduoduo.m2.core.ah(0L), com.xunmeng.el.v8.c.a.e(jSONObject2)});
                    }
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
                if (g.this.f16848a != null) {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw = g.this.f16848a.bw();
                    bw.c("LegoV8.HybridManager", 140003, "LegoBridgeImpl.sendNotification action:" + str);
                }
            }
            t tVar = (t) com.xunmeng.pinduoduo.aop_defensor.l.h(g.this.d, str);
            if (tVar != null) {
                tVar.onNotify(g.this.b, str, obj);
            }
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public void callNative(Request request) {
            Object obj;
            if (g.this.f16848a != null) {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw = g.this.f16848a.bw();
                StringBuilder sb = new StringBuilder();
                sb.append("LegoBridgeImpl.callNative, callId:");
                if (request != null) {
                    obj = Long.valueOf(request.getCallID());
                } else {
                    obj = com.pushsdk.a.d;
                }
                sb.append(obj);
                bw.c("LegoV8.HybridManager", 140001, sb.toString());
            }
            Bridge.CallNativeHandler callNativeHandler = getCallNativeHandler();
            if (callNativeHandler != null) {
                callNativeHandler.onCallNative(this, request);
            } else {
                com.xunmeng.pinduoduo.lego.log.d.b("LegoV8.HybridManager", "callNative before set CallNativeHandler");
            }
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public Context getContext() {
            return g.this.f16848a.bI();
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public boolean isConnected() {
            return !g.this.f;
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public Long optCallId(String str) {
            if (str != null && !TextUtils.isEmpty(str) && str.startsWith("__aimi_function_")) {
                try {
                    return Long.valueOf(Long.parseLong(str.substring(16)));
                } catch (Throwable th) {
                    com.xunmeng.pinduoduo.lego.log.d.d("LegoV8.HybridManager", "error when parse callback id", th);
                    return null;
                }
            }
            return null;
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public void sendNotification(final String str, final Object obj) {
            com.xunmeng.pinduoduo.lego.a.f(new Runnable(this, str, obj) { // from class: com.xunmeng.pinduoduo.lego.v8.core.j

                /* renamed from: a  reason: collision with root package name */
                private final g.a f16852a;
                private final String b;
                private final Object c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16852a.b(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16852a = this;
                    this.b = str;
                    this.c = obj;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Removed duplicated region for block: B:63:0x018a  */
        /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final /* synthetic */ void c(com.aimi.android.hybrid.bridge.Response r12, int r13) {
            /*
                Method dump skipped, instructions count: 424
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.core.g.a.c(com.aimi.android.hybrid.bridge.Response, int):void");
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public com.aimi.android.hybrid.b.m getRunningData() {
            return Bridge$$CC.getRunningData(this);
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public void removeCallback(long j) {
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public void setCallNativeHandler(Bridge.CallNativeHandler callNativeHandler) {
            this.d = callNativeHandler;
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public void setContext(Context context) {
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public void connect() {
            Bridge$$CC.connect(this);
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public void disconnect() {
            Bridge$$CC.disconnect(this);
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public Bridge.CallNativeHandler getCallNativeHandler() {
            return this.d;
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public boolean supportDuplicateResponse() {
            return true;
        }

        @Override // com.aimi.android.hybrid.bridge.Bridge
        public void callback(long j, Response response, android.support.v4.util.c cVar) {
            Bridge$$CC.callback(this, j, response, cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void D(final String str, final String str2, final JSONObject jSONObject, final long j, Object obj) {
        l(true);
        k().post("HybridManager#callNativeAsync", new Runnable(this, str, str2, jSONObject, j) { // from class: com.xunmeng.pinduoduo.lego.v8.core.h

            /* renamed from: a  reason: collision with root package name */
            private final g f16850a;
            private final String b;
            private final String c;
            private final JSONObject d;
            private final long e;

            @Override // java.lang.Runnable
            public void run() {
                this.f16850a.F(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16850a = this;
                this.b = str;
                this.c = str2;
                this.d = jSONObject;
                this.e = j;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void s(String str, Object obj) {
        Object f;
        try {
            if (obj == null) {
                f = new JSONObject();
            } else if (obj instanceof Parser.Node) {
                f = com.xunmeng.el.v8.c.a.a((Parser.Node) obj);
            } else {
                f = com.xunmeng.el.v8.c.a.f((com.xunmeng.pinduoduo.m2.core.ah) obj, null);
            }
            com.xunmeng.pinduoduo.m.a a2 = new com.xunmeng.pinduoduo.m.a().a("name", str);
            if (f == null) {
                f = new JSONObject();
            }
            AMNotification.get().send(new BridgeRequest(this.b, this.H, new com.aimi.android.hybrid.h.c("JSNotification", "send", a2.e("payload", f).f().toString())), new n(this.f16848a.cf(), null));
            c cVar = this.f16848a;
            if (cVar != null) {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
                bw.c("LegoV8.notif", 190003, "send notif: " + str);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void v() {
        this.f = true;
        R();
        this.d.clear();
        Q();
    }

    private void N() {
        if (this.H != null) {
            return;
        }
        this.H = new com.aimi.android.hybrid.b.a();
        com.aimi.android.hybrid.b.n nVar = new com.aimi.android.hybrid.b.n() { // from class: com.xunmeng.pinduoduo.lego.v8.core.g.1
            @Override // com.aimi.android.hybrid.b.n
            public com.aimi.android.hybrid.b.m getRunningData() {
                return new com.aimi.android.hybrid.b.m();
            }

            @Override // com.aimi.android.hybrid.b.n
            public int getEngineCount() {
                return com.aimi.android.hybrid.b.o.a(this);
            }

            @Override // com.aimi.android.hybrid.b.n
            public boolean M_() {
                return false;
            }

            @Override // com.aimi.android.hybrid.b.n
            public void a(Object obj, String str) {
            }

            @Override // com.aimi.android.hybrid.b.n
            public void b(String str, ValueCallback<String> valueCallback) {
            }
        };
        a aVar = new a();
        this.b = aVar;
        this.H.c(nVar, aVar);
    }

    private boolean O() {
        if (this.H == null) {
            return false;
        }
        if (this.c == null && this.f16848a.aE() != null && this.f16848a.aE().f16755a) {
            this.H.p().b(Context.class, this.f16848a.bI());
            this.H.o(new com.xunmeng.pinduoduo.hybrid.a.a(new com.xunmeng.pinduoduo.hybrid.b.a() { // from class: com.xunmeng.pinduoduo.lego.v8.core.g.2
                @Override // com.xunmeng.pinduoduo.hybrid.b.a
                public String a() {
                    String cI = g.this.f16848a.cI();
                    String cJ = g.this.f16848a.cJ();
                    if (TextUtils.isEmpty(cJ)) {
                        return Uri.encode(cI) + ".html";
                    }
                    return cJ;
                }

                @Override // com.xunmeng.pinduoduo.hybrid.b.a
                public String b() {
                    return g.this.f16848a.cH();
                }

                @Override // com.xunmeng.pinduoduo.hybrid.b.a
                public String d() {
                    return a();
                }

                @Override // com.xunmeng.pinduoduo.hybrid.b.a
                public String c() {
                    return "LegoView";
                }
            }));
            return true;
        }
        return true;
    }

    private boolean P() {
        boolean z = false;
        if (this.H == null || this.c == null) {
            return false;
        }
        Fragment p = p();
        if (p != null) {
            FragmentHybridHost fragmentHybridHost = new FragmentHybridHost(p);
            this.K = fragmentHybridHost;
            fragmentHybridHost.setUserVisibleHint(p.getUserVisibleHint());
            this.H.j(this.K);
        }
        Page page = this.c;
        if (page != null && page.u() != null && this.c.u().r() != null) {
            try {
                this.H.m(new LegoAMUIControl(this.c, this.f16848a), "JSUIControl");
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        String o = this.c.o();
        PLog.logI("LegoV8.HybridManager", "originUrl is:" + o, "0");
        boolean isEmpty = TextUtils.isEmpty(o);
        final String str = com.pushsdk.a.d;
        if (isEmpty) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Nf", "0");
            this.h = com.pushsdk.a.d;
        } else {
            Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(o);
            String path = a2.getPath();
            String a3 = com.xunmeng.pinduoduo.aop_defensor.q.a(a2, "lego_ssr_api");
            if (TextUtils.isEmpty(a3)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073NK", "0");
                a3 = path;
            } else {
                z = true;
            }
            this.h = a3;
            str = path;
        }
        com.xunmeng.pinduoduo.hybrid.b.a aVar = new com.xunmeng.pinduoduo.hybrid.b.a() { // from class: com.xunmeng.pinduoduo.lego.v8.core.g.3
            @Override // com.xunmeng.pinduoduo.hybrid.b.a
            public String a() {
                return g.this.h;
            }

            @Override // com.xunmeng.pinduoduo.hybrid.b.a
            public String b() {
                return g.this.c.C();
            }

            @Override // com.xunmeng.pinduoduo.hybrid.b.a
            public String c() {
                return g.this.c.D();
            }

            @Override // com.xunmeng.pinduoduo.hybrid.b.a
            public String d() {
                return str;
            }
        };
        this.H.p().b(com.xunmeng.pinduoduo.hybrid.b.a.class, aVar);
        this.H.p().b(Context.class, this.c.m());
        this.H.p().b(Activity.class, this.c.n());
        this.H.p().b(Fragment.class, this.c.l());
        this.H.p().b(Page.class, this.c);
        this.H.i().c(new com.xunmeng.pinduoduo.meepo.core.b.b(this.H.i().b(), this.c));
        this.H.o(new com.xunmeng.pinduoduo.hybrid.a.a(aVar));
        if (z) {
            this.H.n(new com.xunmeng.pinduoduo.hybrid.permission.c(aVar, "jsapi.lego_jsapi_permission_config"));
        }
        if (this.f16848a.bQ() != null && ((com.xunmeng.pinduoduo.lego.view.b) this.f16848a.bQ()).Q() != null) {
            ((com.xunmeng.pinduoduo.lego.view.b) this.f16848a.bQ()).Q().c(this.H);
        }
        return true;
    }

    private void Q() {
        com.aimi.android.hybrid.b.a aVar;
        if (this.f16848a != null && (aVar = this.H) != null) {
            aVar.e();
        }
    }

    private void R() {
        if (this.b != null) {
            AMNotification.get().remove(this.b);
        }
    }

    private int S(Object obj, Object obj2) {
        int i = this.L;
        this.L = i + 1;
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.g, Integer.valueOf(i), new Object[]{obj, obj2});
        return i;
    }

    public static PddHandler k() {
        PddHandler pddHandler = M;
        if (pddHandler != null) {
            return pddHandler;
        }
        PddHandler build = HandlerBuilder.generate(ThreadBiz.Lego, ThreadPool.getInstance().getSubBizHandlerThread(SubThreadBiz.LegoCallNative, "HybridManager#getCallNativeLooperHandler").getLooper()).noLog().build();
        M = build;
        return build;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void A(int i, int i2, Intent intent) {
        FragmentHybridHost fragmentHybridHost = this.K;
        if (fragmentHybridHost != null) {
            fragmentHybridHost.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void C(String str, String str2, JSONObject jSONObject, long j, Object obj) {
        Request request = new Request(str, str2, jSONObject, j);
        try {
            l(true);
            this.b.callNative(request);
        } catch (Exception e) {
            String str3 = str + "." + str2 + ":" + jSONObject;
            this.f16848a.bw().e("LegoV8.HybridManager", "PinBridgeHandler_callNative2 catch exception: " + str3, e);
            this.f16848a.cf().c.ad(654, Arrays.asList(str, str2, jSONObject), e);
            String h = com.xunmeng.pinduoduo.aop_defensor.h.h("jsapi调用错误，可联系lego客服, target=%s, error=%s ", str3, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            PLog.logE("LegoV8.HybridManager", h, "0");
            if (com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
                Toast.makeText(this.f16848a.bI(), h, 1).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(String str, String str2, JSONObject jSONObject, long j) {
        try {
            this.b.callNative(new Request(str, str2, jSONObject, j));
        } catch (Exception e) {
            String str3 = str + "." + str2 + ":" + jSONObject;
            this.f16848a.bw().e("LegoV8.HybridManager", "PinBridgeHandler_callNative2 catch exception: " + str3, e);
            this.f16848a.cf().c.ad(654, Arrays.asList(str, str2, jSONObject), e);
            String h = com.xunmeng.pinduoduo.aop_defensor.h.h("jsapi调用错误，可联系lego客服, target=%s, error=%s ", str3, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            PLog.logE("LegoV8.HybridManager", h, "0");
            if (com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
                Toast.makeText(this.f16848a.bI(), h, 1).show();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public int m(Object obj) {
        if (this.J == null) {
            this.J = new AtomicInteger(0);
        }
        int incrementAndGet = this.J.incrementAndGet();
        if (this.e == null) {
            this.e = new HashMap();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, Integer.valueOf(incrementAndGet), obj);
        return incrementAndGet;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void n(Object obj) {
        this.c = (Page) obj;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public Fragment p() {
        Page page = this.c;
        if (page != null) {
            return page.l();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void t(Context context) {
        com.aimi.android.hybrid.b.i iVar = this.b;
        if (iVar != null) {
            iVar.setContext(context);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void x(boolean z) {
        FragmentHybridHost fragmentHybridHost = this.K;
        if (fragmentHybridHost != null) {
            fragmentHybridHost.setUserVisibleHint(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public boolean y() {
        FragmentHybridHost fragmentHybridHost = this.K;
        if (fragmentHybridHost != null) {
            return fragmentHybridHost.onBackPressed();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void z(boolean z) {
        FragmentHybridHost fragmentHybridHost = this.K;
        if (fragmentHybridHost != null) {
            fragmentHybridHost.onHiddenChanged(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(c cVar) {
        this.f16848a = cVar;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void B(String str, String str2, JSONObject jSONObject, Object obj, Object obj2) {
        Request request = new Request(str, str2, jSONObject, S(obj, obj2));
        try {
            l(true);
            this.b.callNative(request);
        } catch (Exception e) {
            String str3 = str + "." + str2 + ":" + jSONObject;
            this.f16848a.bw().e("LegoV8.HybridManager", "PinBridgeHandler_callNative catch exception: " + str3, e);
            this.f16848a.cf().c.ad(130, Arrays.asList(str, str2, jSONObject), e);
            String h = com.xunmeng.pinduoduo.aop_defensor.h.h("jsapi调用错误，可联系lego客服, target=%s, error=%s ", str3, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            PLog.logE("LegoV8.HybridManager", h, "0");
            if (com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
                Toast.makeText(this.f16848a.bI(), h, 1).show();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public Object l(boolean z) {
        int i;
        N();
        if (z && (i = this.I) < 2) {
            if (i == 0 && O()) {
                this.I = 1;
            }
            if (this.I == 1 && P()) {
                this.I = 2;
            }
        }
        return this.H;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void q(String str, Object obj, Object obj2, Object obj3) {
        try {
            N();
            if (this.d.containsKey(str)) {
                r(str);
            }
            AMNotification.get().register(new BridgeRequest(this.b, this.H, new com.aimi.android.hybrid.h.c("JSNotification", "register", new com.xunmeng.pinduoduo.m.a().a("name", str).f().toString())), new n(this.f16848a.cf(), obj2));
            this.d.put(str, new t(this, this.f16848a, obj, str));
            c cVar = this.f16848a;
            if (cVar != null) {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
                bw.c("LegoV8.notif", 190001, "registerPinNotification: " + str);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void r(String str) {
        try {
            N();
            AMNotification.get().unregister(new BridgeRequest(this.b, this.H, new com.aimi.android.hybrid.h.c("JSNotification", "unregister", new com.xunmeng.pinduoduo.m.a().a("name", str).f().toString())), new n(this.f16848a.cf(), null));
            this.d.remove(str);
            c cVar = this.f16848a;
            if (cVar != null) {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
                bw.c("LegoV8.notif", 190001, "unregisterPinNotification: " + str);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void w() {
        Page o = o();
        if (o != null) {
            ((OnPagePullToRefreshEvent) com.xunmeng.pinduoduo.meepo.core.event.a.b(OnPagePullToRefreshEvent.class).c(o).e()).onPagePullToRefresh();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public void i(Object obj) {
        this.G = obj;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.s
    public String E() {
        return "__aimi_function_";
    }

    public Object j() {
        return this.G;
    }

    public Page o() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.aimi.android.hybrid.b.i u() {
        return this.b;
    }
}
