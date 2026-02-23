package com.xunmeng.pinduoduo.fastjs.main;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.android.meco.base.WebViewType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ResourceReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.fastjs.autodowngrade.Component;
import com.xunmeng.pinduoduo.fastjs.utils.p;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import meco.logger.MecoShell;
import mecox.webkit.WebSettings;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class FastJS {
    public static boolean isDelayInit;
    public static boolean sendBroadcast;
    private static final AtomicBoolean hasInit = new AtomicBoolean(false);
    private static final AtomicBoolean hasFinishInit = new AtomicBoolean(false);
    private static final Map<String, Object> sMecoLoadInfoMap = new ConcurrentHashMap();
    private static final AtomicLong beginInitCore = new AtomicLong(0);
    private static final boolean reportEnsureInitStack = com.xunmeng.pinduoduo.apollo.a.l().s("ab_report_ensure_init_stack_5890", false);
    private static volatile WebViewKernelType webViewKernelType = WebViewKernelType.NONE;
    private static volatile WebViewKernelSpecificType webViewKernelSpecificType = WebViewKernelSpecificType.NONE;
    private static final AtomicLong webViewKernelInitTime = new AtomicLong(0);
    private static final boolean refreshCoreInfoIoTask = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_refresh_core_info_iotask_6400", "false"));
    private static final com.xunmeng.pinduoduo.aa.b sLifecycleCallbacks = new com.xunmeng.pinduoduo.aa.b() { // from class: com.xunmeng.pinduoduo.fastjs.main.FastJS.1
        @Override // com.xunmeng.pinduoduo.aa.b
        public void m_() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073p7", "0");
        }

        @Override // com.xunmeng.pinduoduo.aa.b
        public void n_() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073pD", "0");
            com.xunmeng.pinduoduo.fastjs.b.c.a().b();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a implements com.android.meco.base.c.a {
        @Override // com.android.meco.base.c.a
        public void report(int i, int i2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073p2\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Integer.valueOf(i2));
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "metricId", String.valueOf(i2));
            ITracker.PMMReport().customReport(new c.a().q(i).l(hashMap).v());
        }

        @Override // com.android.meco.base.c.a
        public void reportDaily(int i, int i2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073pF\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Integer.valueOf(i2));
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "metricId", String.valueOf(i2));
            ITracker.PMMReport().customReport(new c.a().q(i).l(hashMap).v());
        }

        @Override // com.android.meco.base.c.a
        public void reportStaticResourceLoadMetrics(com.android.meco.base.c.c cVar) {
            ResourceReportParams.a r = new ResourceReportParams.a().f(cVar.a()).g(cVar.b()).n(cVar.c()).o(cVar.d()).p(cVar.e()).q(cVar.f()).m(cVar.g()).i(com.xunmeng.pinduoduo.glide.monitor.d.f(cVar.h())).j(com.xunmeng.pinduoduo.glide.monitor.d.g(cVar.j())).k(cVar.j()).h(cVar.i()).r(true);
            if (!cVar.l()) {
                r.l(ResourceReportParams.ResourceType.FILE);
            }
            ResourceReportParams s = r.s();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qQ\u0005\u0007%s", "0", s.toString());
            ITracker.PMMReport().staticResourceReport(s);
        }

        @Override // com.android.meco.base.c.a
        public void reportKV(int i, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "foreground", String.valueOf(com.xunmeng.pinduoduo.aa.a.a().d()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "start_by_user", String.valueOf(com.aimi.android.common.build.b.v()));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073pT\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), com.android.meco.base.utils.h.a(map), com.android.meco.base.utils.h.a(map2), com.android.meco.base.utils.h.a(map3));
            com.aimi.android.common.cmt.a.a().E(i, map, map2, map3);
        }

        @Override // com.android.meco.base.c.a
        public void reportPMM(int i, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "foreground", String.valueOf(com.xunmeng.pinduoduo.aa.a.a().d()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "start_by_user", String.valueOf(com.aimi.android.common.build.b.v()));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qH\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), com.android.meco.base.utils.h.a(map), com.android.meco.base.utils.h.a(map2), com.android.meco.base.utils.h.a(map3));
            ITracker.PMMReport().customReport(new c.a().q(i).l(map).n(map2).o(map3).v());
        }

        private a() {
        }
    }

    public static String getX5DefaultUA(Context context, boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ti\u0005\u0007%b", "0", Boolean.valueOf(z));
        if (context == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073tj", "0");
            return null;
        } else if (z) {
            return WebSettings.getDefaultUserAgent(context);
        } else {
            File E = com.xunmeng.pinduoduo.aop_defensor.l.E(context);
            if (E == null || !E.canWrite() || !com.xunmeng.pinduoduo.aop_defensor.l.G(E)) {
                return null;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073tk", "0");
            return com.xunmeng.pinduoduo.fastjs.utils.h.a(context);
        }
    }

    public static void onAppStart(Context context, boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073pz\u0005\u0007%b", "0", Boolean.valueOf(z));
        isDelayInit = z;
        parallelRequestPreConnect();
        tryInit(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.fastjs.main.FastJS$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14917a;

        static {
            int[] iArr = new int[WebViewType.values().length];
            f14917a = iArr;
            try {
                iArr[WebViewType.MECO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum WebViewKernelSpecificType {
        NONE("none"),
        MECO("meco"),
        SYSTEM("system");
        
        public final String name;

        WebViewKernelSpecificType(String str) {
            this.name = str;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum WebViewKernelType {
        NONE("none"),
        MECO("meco"),
        SYSTEM("system");
        
        public final String name;

        WebViewKernelType(String str) {
            this.name = str;
        }
    }

    private static void correctKernelTypeAfterInit() {
        WebViewType webViewType = mecox.c.b.f26391a;
        if (webViewType == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073rf", "0");
            webViewKernelType = WebViewKernelType.NONE;
            webViewKernelSpecificType = WebViewKernelSpecificType.NONE;
        } else if (webViewType == WebViewType.MECO) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073rJ", "0");
            webViewKernelType = WebViewKernelType.MECO;
            webViewKernelSpecificType = WebViewKernelSpecificType.MECO;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073rK", "0");
            webViewKernelType = WebViewKernelType.SYSTEM;
            webViewKernelSpecificType = WebViewKernelSpecificType.SYSTEM;
        }
    }

    private static synchronized void doInit(Context context) {
        synchronized (FastJS.class) {
            AtomicBoolean atomicBoolean = hasInit;
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qg", "0");
            if (context == null || (context instanceof Activity)) {
                context = NewBaseApplication.getContext();
            }
            com.xunmeng.pinduoduo.aa.a.a().f(sLifecycleCallbacks);
            com.xunmeng.pinduoduo.fastjs.utils.m.e();
            com.xunmeng.pinduoduo.fastjs.g.c.a();
            f.b(context);
            com.xunmeng.pinduoduo.fastjs.debug.a.a();
            initMecoSDK();
            com.xunmeng.pinduoduo.fastjs.b.b.a().b();
        }
    }

    private static void doInitMecoSDK() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073qX", "0");
        beginInitCore.set(SystemClock.elapsedRealtime());
        mecox.c.a.b(NewBaseApplication.getContext(), m.b().d(), MecoApiProviderImpl.m(), new l(), new a(), k.g);
        p.a("FastJS#doInitMecoSDK", c.f14923a);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073qY", "0");
        if (mecox.c.a.e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qZ", "0");
            correctKernelTypeAfterInit();
        }
    }

    public static void ensureInit(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073pd", "0");
        if (reportEnsureInitStack && com.xunmeng.pinduoduo.fastjs.h.a.a()) {
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(new Throwable("FastJS#ensureInit"));
        }
        doInit(context);
    }

    public static String getCoreInfoFromMMKV() {
        return com.xunmeng.pinduoduo.ag.a.d("fastjs_mmkv_module", true, "Web").b("origin_core_info");
    }

    public static Map<String, String> getCrashReasonMap() {
        String str;
        HashMap hashMap = new HashMap();
        if (com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_get_web_core_type_api_change_6460", "false"))) {
            str = getWebViewKernelTypeName().toUpperCase();
        } else {
            str = com.xunmeng.pinduoduo.fastjs.utils.m.f14942a;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "browserType", str);
        Logger.logD(com.pushsdk.a.d, "\u0005\u00073sE\u0005\u0007%s", "0", hashMap);
        return hashMap;
    }

    public static Map<String, Long> getWebViewKernelInitTimeInfo() {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "webview_kernel_init_time", Long.valueOf(webViewKernelInitTime.get()));
        return hashMap;
    }

    public static String getWebViewKernelSpecificTypeName() {
        return webViewKernelSpecificType.name;
    }

    public static String getWebViewKernelTypeName() {
        return webViewKernelType.name;
    }

    private static void initMecoSDK() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073qx", "0");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        doInitMecoSDK();
        webViewKernelInitTime.set(SystemClock.elapsedRealtime() - elapsedRealtime);
        MecoApiProviderImpl.m().n();
        com.xunmeng.pinduoduo.fastjs.debug.a.b();
        hasFinishInit.set(true);
        notifyFastJsFinished();
        ThreadPool.getInstance().delayTask(ThreadBiz.Uno, "FastJS#tryExecClearX5DirStrategy", b.f14922a, 5000L);
    }

    public static boolean isFinishInit() {
        return hasFinishInit.get();
    }

    public static boolean isMecoCoreInitialized() {
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(sMecoLoadInfoMap, "bool_meco_core_loaded");
        if (h == null) {
            return false;
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) h);
    }

    public static boolean isWebViewKernelInited() {
        if (webViewKernelType != WebViewKernelType.NONE) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$doInitMecoSDK$1$FastJS() {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073tL", "0");
            mecox.c.a.c();
            onCoreInitFinish();
        } catch (Throwable th) {
            Logger.e("Uno.FastJS", "doInitMecoSDK", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$parallelRequestPreConnect$0$FastJS() {
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Class.forName("com.xunmeng.pinduoduo.web.parallelrequesthtml.ParallelRequestHtmlUtil").getMethod("quickCallPreconnect", new Class[0]).invoke(null, new Object[0]);
            Logger.logI("Uno.FastJS", "parallelRequestPreConnect: cost: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms", "0");
        } catch (Exception e) {
            Logger.e("Uno.FastJS", "parallelRequestPreConnect: error is ", e);
        }
    }

    private static void notifyRefreshCacheCoreInfo(CurrentCoreInfo currentCoreInfo) {
        Message0 message0 = new Message0("FastJs.message_center_core_info");
        message0.put("FastJs.message_key_core_info", currentCoreInfo);
        MessageCenter.getInstance().send(message0);
    }

    private static void onCoreInitFinish() {
        WebViewType webViewType = mecox.c.b.f26391a;
        if (webViewType == null || com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass2.f14917a, webViewType.ordinal()) != 1) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073rX", "0");
        com.xunmeng.pinduoduo.fastjs.autodowngrade.a.a(Component.MECO).c();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073rY", "0");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = beginInitCore;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073sr\u0005\u0007%d", "0", Long.valueOf(elapsedRealtime - atomicLong.get()));
        com.xunmeng.pinduoduo.fastjs.f.a.b("Uno.FastJS", "[pdd_verify---]:initMeco: framework_init_time_MECO:%d", Long.valueOf(SystemClock.elapsedRealtime() - atomicLong.get()));
        com.xunmeng.pinduoduo.fastjs.utils.k.b(com.xunmeng.pinduoduo.fastjs.precreate.c.b);
        notifyMecoInitFinish();
        CurrentCoreInfo currentCoreInfo = new CurrentCoreInfo();
        currentCoreInfo.setUa(MecoShell.getInstance().getMecoUserAgent());
        currentCoreInfo.setCoreName("MECO");
        currentCoreInfo.setCoreVersion(MecoShell.getInstance().getMecoCoreVersion());
        tryRefreshLocalCoreInfo(currentCoreInfo);
    }

    public static void onMecoDowngradeToSystem() {
        webViewKernelType = WebViewKernelType.SYSTEM;
        webViewKernelSpecificType = WebViewKernelSpecificType.SYSTEM;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void onRefreshMecoLoadInfo(Map<String, Object> map) {
        sMecoLoadInfoMap.putAll(map);
        if (sendBroadcast) {
            sendBroadcast = false;
            FastJSBroadcastReceiver.b(NewBaseApplication.getContext());
        }
    }

    public static void saveCoreInfoToMMKV(String str) {
        com.xunmeng.pinduoduo.ag.a.d("fastjs_mmkv_module", true, "Web").putString("origin_core_info", str);
    }

    public static void tryRefreshLocalCoreInfo(final CurrentCoreInfo currentCoreInfo) {
        if (currentCoreInfo == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073t6", "0");
            return;
        }
        Runnable runnable = new Runnable(currentCoreInfo) { // from class: com.xunmeng.pinduoduo.fastjs.main.d

            /* renamed from: a  reason: collision with root package name */
            private final CurrentCoreInfo f14924a;

            @Override // java.lang.Runnable
            public void run() {
                FastJS.lambda$tryRefreshLocalCoreInfo$2$FastJS(this.f14924a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14924a = currentCoreInfo;
            }
        };
        if (refreshCoreInfoIoTask) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073t7", "0");
            ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "FastJS#tryRefreshLocalCoreInfo", runnable);
            return;
        }
        runnable.run();
    }

    public static boolean useMecoKernel() {
        if (webViewKernelType == WebViewKernelType.MECO) {
            return true;
        }
        return false;
    }

    public static boolean useSpecificSystemKernel() {
        if (webViewKernelSpecificType == WebViewKernelSpecificType.SYSTEM) {
            return true;
        }
        return false;
    }

    public static boolean useSystemKernel() {
        if (webViewKernelType == WebViewKernelType.SYSTEM) {
            return true;
        }
        return false;
    }

    public static Map<String, Object> getMecoCoreTrackInfo() {
        if (!isMecoCoreInitialized()) {
            return null;
        }
        Map<String, Object> map = sMecoLoadInfoMap;
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$tryRefreshLocalCoreInfo$2$FastJS(CurrentCoreInfo currentCoreInfo) {
        String json = currentCoreInfo.toJson();
        if (!TextUtils.equals(json, getCoreInfoFromMMKV())) {
            saveCoreInfoToMMKV(json);
            notifyRefreshCacheCoreInfo(currentCoreInfo);
        }
    }

    private static void notifyFastJsFinished() {
        MessageCenter.getInstance().send(new Message0("FastJs.message_center_finish_init"));
    }

    private static void notifyMecoInitFinish() {
        if (com.xunmeng.pinduoduo.fastjs.e.a.a().b()) {
            MessageCenter.getInstance().send(new Message0("FastJs.message_center_meco_init_finished"));
        } else {
            com.xunmeng.pinduoduo.fastjs.e.b.f14908a.e(true);
        }
    }

    private static void parallelRequestPreConnect() {
        if (!com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_fast_js_touch_pre_connect", "false"))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qf", "0");
        } else {
            ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "FastJS#parallelRequestPreConnect", com.xunmeng.pinduoduo.fastjs.main.a.f14921a);
        }
    }

    public static boolean tryInit(Context context) {
        if (com.xunmeng.pinduoduo.fastjs.h.a.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073oC", "0");
            com.xunmeng.pinduoduo.fastjs.h.b.a("fail");
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073pc", "0");
        com.xunmeng.pinduoduo.fastjs.h.b.a("success");
        doInit(context);
        return true;
    }

    public static WebViewKernelSpecificType getWebViewKernelSpecificType() {
        return webViewKernelSpecificType;
    }

    public static WebViewKernelType getWebViewKernelType() {
        return webViewKernelType;
    }
}
