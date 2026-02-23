package com.xunmeng.pinduoduo.basekit.http.manager;

import android.app.PddActivityThread;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.cookie.PDDCookieManager;
import com.xunmeng.pinduoduo.basekit.http.dns.HttpDns;
import com.xunmeng.pinduoduo.basekit.http.entity.FileProps;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.e.i;
import com.xunmeng.pinduoduo.net_adapter.hera.a.a;
import com.xunmeng.pinduoduo.net_base.hera.a.e;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.user_agent.d;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.f;
import okhttp3.h;
import okhttp3.k;
import okhttp3.q;
import okhttp3.r;
import okhttp3.w;
import okhttp3.x;
import okhttp3.y;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f8774a = true;
    public static boolean b;
    private static volatile b r;
    private final OkHttpClient s;
    private OkHttpClient t;
    private OkHttpClient u;
    private OkHttpClient v;
    private static x x = new x() { // from class: com.xunmeng.pinduoduo.basekit.http.manager.b.1
        @Override // okhttp3.x
        public void a(String str, String str2, Object... objArr) {
            Logger.logI(str, str2, "0", objArr);
        }

        @Override // okhttp3.x
        public void b(String str, String str2, Object... objArr) {
            Logger.logE(str, str2, "0", objArr);
        }
    };
    private static r.a y = new r.a() { // from class: com.xunmeng.pinduoduo.basekit.http.manager.b.3
        @Override // okhttp3.r.a
        public r a(f fVar) {
            return new com.aimi.android.common.http.c.b();
        }
    };
    private static z z = new z() { // from class: com.xunmeng.pinduoduo.basekit.http.manager.b.4
        @Override // okhttp3.z
        public ah b(z.a aVar) throws IOException {
            af y2;
            af a2 = aVar.a();
            String n = a2.n("User-Agent");
            if (TextUtils.isEmpty(n)) {
                af.a t = a2.t();
                t.o("User-Agent", b.i());
                if (b.h(a2)) {
                    t.o("p-appua", com.xunmeng.pinduoduo.user_agent.c.a());
                }
                y2 = t.y();
            } else {
                y2 = a2.t().p("User-Agent").o("User-Agent", okhttp3.internal.c.N(n)).y();
            }
            af afVar = y2;
            try {
                return aVar.b(afVar);
            } catch (Exception e2) {
                throw new IOException(e2);
            } catch (OutOfMemoryError e3) {
                HashMap hashMap = new HashMap();
                String httpUrl = afVar.j().toString();
                hashMap.put(BaseFragment.EXTRA_KEY_PUSH_URL, httpUrl);
                try {
                    StringBuilder sb = new StringBuilder();
                    Map<String, List<String>> j = afVar.m().j();
                    if (j != null && !j.isEmpty()) {
                        for (Map.Entry<String, List<String>> entry : j.entrySet()) {
                            sb.append(entry.getKey() + ":");
                            if (entry.getValue() != null && !entry.getValue().isEmpty()) {
                                for (String str : entry.getValue()) {
                                    if (str.length() <= 120) {
                                        sb.append(str);
                                    } else {
                                        sb.append(str.substring(0, 120) + "_split_len" + str.length());
                                    }
                                }
                            }
                            sb.append("|");
                        }
                    } else {
                        PLog.logW(com.pushsdk.a.d, "\u0005\u00072Le", "0");
                    }
                    hashMap.put("headers", sb.toString());
                    hashMap.put("exception", e3.getMessage());
                    hashMap.put("OKHttpErrorType", String.valueOf(1));
                    ITracker.error().c(NewBaseApplication.getContext()).e(30057).d(44401).g(hashMap).l();
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00072Lf\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", httpUrl, sb.toString(), Log.getStackTraceString(e3));
                } catch (Throwable th) {
                    hashMap.put("exception", th.getMessage());
                    hashMap.put("OKHttpErrorType", String.valueOf(2));
                    ITracker.error().c(NewBaseApplication.getContext()).e(30057).d(44401).g(hashMap).l();
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00072Lg\u0005\u0007%s", "0", th.getMessage());
                }
                throw new IOException(e3);
            }
        }
    };
    private static List<String> B = null;
    private static final List<Protocol> C = okhttp3.internal.c.r(Protocol.HTTP_2, Protocol.HTTP_1_1);
    private static final List<Protocol> D = okhttp3.internal.c.r(Protocol.HTTP_1_1);
    private static List<Protocol> E = null;
    private static final Object F = new Object();
    public static int e = -1;
    static boolean f = true;
    private int w = -1;
    public final MessageReceiver c = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.basekit.http.manager.b.2
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            if (BotMessageConstants.APP_GO_TO_FRONT.equals(message0.name)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072KB", "0");
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("HttpManager#onReceive0", new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.http.manager.b.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.basiccomponent.a.a.a(true);
                    }
                });
                b.this.g(true);
            } else if (BotMessageConstants.APP_GO_TO_BACK.equals(message0.name)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072KC", "0");
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("HttpManager#onReceive1", new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.http.manager.b.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.basiccomponent.a.a.a(false);
                    }
                });
                b.this.g(false);
            }
        }
    };
    public AtomicBoolean d = new AtomicBoolean(false);
    private Runnable A = new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.http.manager.b.5
        @Override // java.lang.Runnable
        public void run() {
            OkHttpClient okHttpClient;
            k az;
            boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("ab_enbale_lowpower_for_okhttp_4740", true);
            if (b.f8774a && s) {
                w.a().d();
                ArrayList<WeakReference<OkHttpClient>> c = w.a().c();
                synchronized (w.class) {
                    Iterator<WeakReference<OkHttpClient>> it = c.iterator();
                    while (it.hasNext()) {
                        WeakReference<OkHttpClient> next = it.next();
                        if (next != null && (okHttpClient = next.get()) != null && (az = okHttpClient.az()) != null) {
                            az.d();
                            PLog.logI("Pdd.HttpManager", "allCount:" + az.c() + "\t idleCount:" + az.b(), "0");
                        }
                    }
                }
            } else {
                PLog.logI("Pdd.HttpManager", "enableLowpower:" + b.f8774a + "\t configEnableLowPower:" + s, "0");
            }
            b.this.d.set(false);
        }
    };
    private boolean G = false;

    public synchronized OkHttpClient l() {
        if (this.t == null) {
            OkHttpClient.a aS = this.s.aS();
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_certificate_pinning_enable_66100", true)) {
                aS.ac(O());
            }
            this.t = aS.ao();
        }
        return this.t;
    }

    private OkHttpClient.StartedReqRetryOnConnectionFailureStrategy H() {
        if (this.w == -1) {
            this.w = e.a(com.xunmeng.pinduoduo.apollo.a.l().y("Network.okhttpStartedReqRetryOnConnFailedStrategy", "1"), 1);
        }
        OkHttpClient.StartedReqRetryOnConnectionFailureStrategy startedReqRetryOnConnectionFailureStrategy = OkHttpClient.StartedReqRetryOnConnectionFailureStrategy.CanRetryGET;
        int i = this.w;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    PLog.logW(com.pushsdk.a.d, "\u0005\u00072KF\u0005\u0007%d", "0", Integer.valueOf(i));
                } else {
                    startedReqRetryOnConnectionFailureStrategy = OkHttpClient.StartedReqRetryOnConnectionFailureStrategy.CanNotRetry;
                }
            } else {
                startedReqRetryOnConnectionFailureStrategy = OkHttpClient.StartedReqRetryOnConnectionFailureStrategy.CanRetryGET;
            }
        } else {
            startedReqRetryOnConnectionFailureStrategy = OkHttpClient.StartedReqRetryOnConnectionFailureStrategy.CanRetryAll;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072L9\u0005\u0007%s", "0", startedReqRetryOnConnectionFailureStrategy);
        return startedReqRetryOnConnectionFailureStrategy;
    }

    private static String I(String str) {
        try {
            String path = Uri.parse(str).getPath();
            if (path != null && !path.startsWith("/")) {
                return "/" + path;
            }
            return path;
        } catch (Throwable th) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072LV\u0005\u0007%s\u0005\u0007%s", "0", str, th);
            return null;
        }
    }

    private static final List<Protocol> K() {
        int i;
        List<Protocol> list;
        if (E == null) {
            synchronized (F) {
                if (E == null) {
                    boolean L = L();
                    if (L) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    e = i;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072MQ\u0005\u0007%s", "0", Boolean.valueOf(L));
                    if (L) {
                        list = D;
                    } else {
                        list = C;
                    }
                    E = list;
                }
            }
        }
        return E;
    }

    private static boolean L() {
        if (!com.xunmeng.pinduoduo.e.e.a("ab_eanble_use_http1_for_reduce_crash", false, true)) {
            return false;
        }
        return true;
    }

    private void Q(int i) {
        OkHttpClient.a ag = new OkHttpClient().aS().P(10L, TimeUnit.SECONDS).R(10L, TimeUnit.SECONDS).Q(i, TimeUnit.SECONDS).ah(c.b().c()).aa(S()).an(y).aj(z).Y(PDDCookieManager.a(NewBaseApplication.b)).af(R()).ae(H()).ag(K());
        if (Build.VERSION.SDK_INT > 25) {
            ag.ab(new com.xunmeng.pinduoduo.http.a());
        }
        this.v = ag.ao();
    }

    private Dispatcher R() {
        if (com.xunmeng.pinduoduo.e.e.c("ab_use_quickCall_executorService", true)) {
            return new Dispatcher(com.xunmeng.pinduoduo.arch.quickcall.a.b().a());
        }
        return new Dispatcher();
    }

    private q S() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072NA", "0");
        return new HttpDns();
    }

    private void U(String str, String str2, String str3, HashMap<String, String> hashMap, Throwable th) {
        StringBuilder sb = new StringBuilder((int) TDnsSourceType.kDSourceProxy);
        sb.append(str);
        sb.append(" url ");
        sb.append(str2);
        sb.append("params ");
        sb.append(str3);
        sb.append("headers ");
        V(hashMap, sb);
        sb.append("exception ");
        sb.append(Log.getStackTraceString(th));
        PLog.logE("Pdd.HttpManager", sb.toString(), "0");
        sb.setLength(0);
    }

    private void V(HashMap<String, String> hashMap, StringBuilder sb) {
        if (hashMap != null && hashMap.size() > 0) {
            for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                String key = entry.getKey();
                if (key != null && !"AccessToken".equals(key) && !"User-Agent".equals(key)) {
                    sb.append(key);
                    sb.append(" = ");
                    sb.append(entry.getValue());
                    sb.append("\n");
                }
            }
        }
    }

    public static boolean h(af afVar) {
        if (afVar != null) {
            try {
                if (afVar.j() != null) {
                    String I = I(afVar.j().toString());
                    if (TextUtils.isEmpty(I)) {
                        return false;
                    }
                    if (B == null) {
                        String y2 = com.xunmeng.pinduoduo.apollo.a.l().y("Network.need_add_ua_apis_v2", "[\"/api/flow/hungary/window/global/v2\"]");
                        if (TextUtils.isEmpty(y2)) {
                            return false;
                        }
                        B = JSONFormatUtils.fromJson2List(y2, String.class);
                    }
                    if (B.contains(I)) {
                        PLog.logV(com.pushsdk.a.d, "\u0005\u00072Mj\u0005\u0007%s", "0", afVar.j());
                        String g = d.c.f25165a.g();
                        if (g != null) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Mt\u0005\u0007%s\u0005\u0007%s", "0", afVar.j(), g);
                            return true;
                        } else if (!d.c.f25165a.f()) {
                            return true;
                        } else {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Mu\u0005\u0007%s", "0", afVar.j());
                            return false;
                        }
                    }
                }
            } catch (Throwable th) {
                PLog.e("Pdd.HttpManager", "needAddPAppUa  e:%s", th);
            }
        }
        return false;
    }

    public static b n() {
        if (r == null) {
            synchronized (b.class) {
                if (r == null) {
                    r = new b();
                }
            }
        }
        return r;
    }

    public void g(boolean z2) {
        if (z2) {
            if (this.d.get()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Lm\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z2), Boolean.valueOf(this.d.get()));
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).removeCallbacks(this.A);
                this.d.set(false);
                return;
            }
            return;
        }
        long b2 = e.b(com.xunmeng.pinduoduo.apollo.a.l().y("Network.background_evit_connnection_delay_ms", "20000"), 20000L);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072LM\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", Boolean.valueOf(z2), Boolean.valueOf(this.d.get()), Long.valueOf(b2));
        if (!this.d.get()) {
            this.d.set(true);
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).postDelayed("httpManager#onForeground", this.A, b2);
        }
    }

    public OkHttpClient m() {
        if (this.u == null) {
            T();
        }
        return this.u;
    }

    public File o(Object obj, String str, FileProps fileProps, int i, boolean z2, int i2) {
        if (!f) {
            return null;
        }
        try {
            ah execute = this.s.aQ(new af.a().u(obj).l(str).w(q(str)).y()).execute();
            if (execute != null && execute.q()) {
                return com.xunmeng.pinduoduo.basekit.http.a.a.a(execute.x().i(), execute.x().b(), fileProps, this, i2);
            }
        } catch (IOException e2) {
            U("downloadRequest failBack " + z2, str, com.pushsdk.a.d, null, e2);
        }
        return null;
    }

    private b() {
        Context context = NewBaseApplication.getContext();
        if (context != null) {
            String currentProcessName = PddActivityThread.currentProcessName();
            String packageName = context.getPackageName();
            b = TextUtils.equals(packageName + ":titan", currentProcessName);
        }
        OkHttpClient.aJ(x);
        OkHttpClient.aL(new y() { // from class: com.xunmeng.pinduoduo.basekit.http.manager.b.7
            @Override // okhttp3.y
            public boolean b() {
                if (Build.VERSION.SDK_INT == 23) {
                    return true;
                }
                return false;
            }
        });
        P();
        int i = 30;
        int a2 = e.a(i.b("ab_exp_api_client_read_timeout_value", String.valueOf(30)), 30);
        if (a2 > 5 && a2 <= 30) {
            i = a2;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072O8\u0005\u0007%d", "0", Integer.valueOf(i));
        Q(i);
        OkHttpClient.a ag = new OkHttpClient().aS().P(10L, TimeUnit.SECONDS).R(10L, TimeUnit.SECONDS).Q(i, TimeUnit.SECONDS).ah(c.b().c()).aa(S()).an(y).aj(z).af(R()).aj(com.xunmeng.pinduoduo.apollo.a.m()).Y(PDDCookieManager.a(NewBaseApplication.b)).ae(H()).ag(K());
        if (Build.VERSION.SDK_INT > 25) {
            ag.ab(new com.xunmeng.pinduoduo.http.a());
        }
        this.s = ag.ao();
    }

    private static boolean J() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_use_ua_v2_5210", true);
    }

    private static String M() {
        if (com.xunmeng.pinduoduo.basekit.a.b.b() == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072N2", "0");
            return okhttp3.internal.d.a();
        }
        String b2 = com.xunmeng.pinduoduo.basekit.a.b.b().b();
        if (b2 != null) {
            return okhttp3.internal.c.N(b2);
        }
        return okhttp3.internal.d.a();
    }

    private static String N() {
        String b2;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_use_fake_webview_ua_5210", false) && !d.c.f25165a.f()) {
            b2 = com.xunmeng.pinduoduo.user_agent.c.a();
        } else if (com.xunmeng.pinduoduo.basekit.a.b.b() == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072N3", "0");
            return okhttp3.internal.d.a();
        } else {
            b2 = com.xunmeng.pinduoduo.basekit.a.b.b().b();
        }
        if (b2 != null) {
            return okhttp3.internal.c.N(b2);
        }
        return okhttp3.internal.d.a();
    }

    private h O() {
        List<String> d = a.c().d();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Nr\u0005\u0007%d", "0", Integer.valueOf(d.size()));
        HashMap hashMap = new HashMap();
        if (!d.isEmpty()) {
            hashMap.put("*.pinduoduo.com", d);
            hashMap.put("*.yangkeduo.com", d);
        }
        a.C0744a c0744a = new a.C0744a();
        c0744a.b(hashMap);
        c0744a.a(com.xunmeng.pinduoduo.basekit.http.tls.a.b());
        return c0744a.c();
    }

    private void P() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Network, "HttpManager#initNetworkUtility", new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.http.manager.b.6
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(BotMessageConstants.APP_GO_TO_FRONT);
                arrayList.add(BotMessageConstants.APP_GO_TO_BACK);
                MessageCenter.getInstance().register(b.this.c, arrayList);
                com.xunmeng.pinduoduo.app_status.c.b(new com.xunmeng.pinduoduo.app_status.f() { // from class: com.xunmeng.pinduoduo.basekit.http.manager.b.6.1
                    @Override // com.xunmeng.pinduoduo.app_status.f
                    public void b(boolean z2) {
                        com.xunmeng.basiccomponent.a.a.a(z2);
                    }
                });
            }
        });
    }

    private void T() {
        long b2 = e.b(Configuration.getInstance().getConfiguration("Network.eventTrackClientConnTimeout", String.valueOf(8)), 8L);
        long b3 = e.b(Configuration.getInstance().getConfiguration("Network.eventTrackReadTimeout", String.valueOf(5)), 5L);
        long b4 = e.b(Configuration.getInstance().getConfiguration("Network.eventTrackWriteTimeout", String.valueOf(5)), 5L);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072O1\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(b2), Long.valueOf(b3), Long.valueOf(b4));
        OkHttpClient.a ag = new OkHttpClient().aS().P(b2, TimeUnit.SECONDS).R(b4, TimeUnit.SECONDS).Q(b3, TimeUnit.SECONDS).ah(c.b().c()).aa(S()).an(y).aj(z).af(R()).Y(PDDCookieManager.b(NewBaseApplication.b, "stat")).ae(H()).ag(K());
        if (Build.VERSION.SDK_INT > 25) {
            ag.ab(new com.xunmeng.pinduoduo.http.a());
        }
        this.u = ag.ao();
    }

    public static String i() {
        if (J()) {
            return N();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072N1", "0");
        return M();
    }

    public static int q(String str) {
        if (str.contains(com.xunmeng.pinduoduo.aj.b.d())) {
            return 1;
        }
        if (str.contains(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b)) || str.contains(com.xunmeng.pinduoduo.aj.b.b()) || str.contains(com.xunmeng.pinduoduo.aj.b.c())) {
            return 2;
        }
        if (!str.contains(com.xunmeng.pinduoduo.aj.b.g()) && !str.contains(com.xunmeng.pinduoduo.aj.b.f())) {
            return 2;
        }
        return 3;
    }

    public static boolean p() {
        return f;
    }

    public OkHttpClient j() {
        return this.v;
    }

    public OkHttpClient k() {
        return this.s;
    }
}
