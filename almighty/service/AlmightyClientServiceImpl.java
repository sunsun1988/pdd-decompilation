package com.xunmeng.pinduoduo.almighty.service;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import cc.suitalk.ipcinvoker.type.IPCVoid;
import com.xunmeng.almighty.al.api.AlmightyClientService;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.almighty.client.thread.AlmightyQueueExecutor;
import com.xunmeng.almighty.config.AlmightyConfigSystem;
import com.xunmeng.almighty.container.ContainerCode;
import com.xunmeng.almighty.container.PluginStatus;
import com.xunmeng.almighty.file.listener.AlmightyFileDownloadListener;
import com.xunmeng.almighty.service.AlmightyService;
import com.xunmeng.almighty.service.ai.bean.QueueExecuteStrategy;
import com.xunmeng.almighty.service.container.AlmightyContainerManagerService;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AlmightyClientServiceImpl implements AlmightyClientService {
    private static final Map<String, Set<WeakReference<com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>>>>> optionPluginsListenerRefMap = new ConcurrentHashMap();
    public static final Map<String, Set<WeakReference<AlmightyCallback<PluginStatus>>>> pluginLifecycleListenerRefMap = new ConcurrentHashMap();
    private final com.xunmeng.almighty.client.thread.a executor = new AlmightyQueueExecutor(new QueueExecuteStrategy(), 2, AlmightyQueueExecutor.ThreadType.IO);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl$9  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass9 implements cc.suitalk.ipcinvoker.c<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WeakReference f6357a;
        final /* synthetic */ String b;

        AnonymousClass9(WeakReference weakReference, String str) {
            this.f6357a = weakReference;
            this.b = str;
        }

        @Override // cc.suitalk.ipcinvoker.c
        /* renamed from: d */
        public void i(Boolean bool) {
            final AlmightyFileDownloadListener almightyFileDownloadListener;
            WeakReference weakReference = this.f6357a;
            if (weakReference != null && (almightyFileDownloadListener = (AlmightyFileDownloadListener) weakReference.get()) != null) {
                if (bool != null && p.g(bool)) {
                    ThreadPool threadPool = ThreadPool.getInstance();
                    ThreadBiz threadBiz = ThreadBiz.Almighty;
                    final String str = this.b;
                    threadPool.ioTask(threadBiz, "Almighty#ServiceDownloadPluginCallback", new Runnable(almightyFileDownloadListener, str) { // from class: com.xunmeng.pinduoduo.almighty.service.e

                        /* renamed from: a  reason: collision with root package name */
                        private final AlmightyFileDownloadListener f6372a;
                        private final String b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f6372a.onSuccess(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f6372a = almightyFileDownloadListener;
                            this.b = str;
                        }
                    });
                    return;
                }
                ThreadPool threadPool2 = ThreadPool.getInstance();
                ThreadBiz threadBiz2 = ThreadBiz.Almighty;
                final String str2 = this.b;
                threadPool2.ioTask(threadBiz2, "Almighty#ServiceDownloadPluginCallback", new Runnable(almightyFileDownloadListener, str2) { // from class: com.xunmeng.pinduoduo.almighty.service.d

                    /* renamed from: a  reason: collision with root package name */
                    private final AlmightyFileDownloadListener f6371a;
                    private final String b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f6371a.onFailed(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6371a = almightyFileDownloadListener;
                        this.b = str2;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b implements cc.suitalk.ipcinvoker.b<String, Bundle> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(String str, final cc.suitalk.ipcinvoker.c<Bundle> cVar) {
            cc.suitalk.ipcinvoker.c<Bundle> cVar2 = new cc.suitalk.ipcinvoker.c<Bundle>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.b.1
                @Override // cc.suitalk.ipcinvoker.c
                /* renamed from: c */
                public void i(Bundle bundle) {
                    cc.suitalk.ipcinvoker.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.i(bundle);
                    }
                }
            };
            Bundle bundle = new Bundle();
            ArrayList<String> arrayList = new ArrayList<>();
            if (str == null) {
                cVar2.i(bundle);
            } else if (com.xunmeng.almighty.l.i.a(str)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071T1", "0");
                cVar2.i(bundle);
            } else {
                com.xunmeng.almighty.sdk.a b = com.xunmeng.almighty.client.a.b();
                if (b == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071T2", "0");
                    cVar2.i(bundle);
                    return;
                }
                AlmightyConfigSystem l = b.l();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(com.xunmeng.almighty.ctnmgr.g.a.i());
                while (V.hasNext()) {
                    com.xunmeng.almighty.ctn.a f = ((com.xunmeng.almighty.ctn.c) V.next()).f();
                    if (f != null) {
                        Map<String, String> h = f.h();
                        if (h.containsKey(str)) {
                            String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(h, str);
                            if (com.xunmeng.almighty.l.i.a(str2)) {
                                arrayList.add(f.a());
                            } else if (l.isHitTest(str2, false)) {
                                arrayList.add(f.a());
                            }
                        }
                    }
                }
                bundle.putStringArrayList("pluginList", arrayList);
                cVar2.i(bundle);
            }
        }

        private b() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class c implements cc.suitalk.ipcinvoker.b<String, com.xunmeng.almighty.bean.h> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(String str, final cc.suitalk.ipcinvoker.c<com.xunmeng.almighty.bean.h> cVar) {
            cc.suitalk.ipcinvoker.c<com.xunmeng.almighty.bean.h> cVar2 = new cc.suitalk.ipcinvoker.c<com.xunmeng.almighty.bean.h>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.c.1
                @Override // cc.suitalk.ipcinvoker.c
                /* renamed from: c */
                public void i(com.xunmeng.almighty.bean.h hVar) {
                    cc.suitalk.ipcinvoker.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.i(hVar);
                    }
                }
            };
            if (str == null) {
                cVar2.i(null);
            } else if (com.xunmeng.almighty.l.i.a(str)) {
                cVar2.i(null);
            } else {
                Context c = com.xunmeng.almighty.client.a.c();
                if (c == null) {
                    cVar2.i(null);
                    return;
                }
                AlmightyContainerManagerService almightyContainerManagerService = (AlmightyContainerManagerService) com.xunmeng.almighty.client.a.v(c, AlmightyContainerManagerService.class);
                if (almightyContainerManagerService == null) {
                    cVar2.i(null);
                } else {
                    cVar2.i(almightyContainerManagerService.w(str));
                }
            }
        }

        private c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class d implements cc.suitalk.ipcinvoker.b<PluginStatus, IPCVoid> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(final PluginStatus pluginStatus, final cc.suitalk.ipcinvoker.c<IPCVoid> cVar) {
            cc.suitalk.ipcinvoker.c<IPCVoid> cVar2 = new cc.suitalk.ipcinvoker.c<IPCVoid>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.d.1
                @Override // cc.suitalk.ipcinvoker.c
                /* renamed from: c */
                public void i(IPCVoid iPCVoid) {
                    cc.suitalk.ipcinvoker.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.i(iPCVoid);
                    }
                }
            };
            if (pluginStatus == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071SZ", "0");
                cVar2.i(null);
                return;
            }
            String str = pluginStatus.f1841a;
            if (com.xunmeng.almighty.l.i.a(str)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071T0", "0");
                cVar2.i(null);
                return;
            }
            Set<WeakReference> set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(AlmightyClientServiceImpl.pluginLifecycleListenerRefMap, str);
            if (set == null) {
                cVar2.i(null);
                return;
            }
            for (final WeakReference weakReference : set) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Almighty, "Almighty#ServicePluginLifecycleCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.d.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AlmightyCallback almightyCallback = (AlmightyCallback) weakReference.get();
                        if (almightyCallback != null) {
                            almightyCallback.callback(pluginStatus);
                        }
                    }
                });
            }
            cVar2.i(null);
        }

        private d() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class e implements cc.suitalk.ipcinvoker.b<Bundle, Boolean> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(Bundle bundle, final cc.suitalk.ipcinvoker.c<Boolean> cVar) {
            cc.suitalk.ipcinvoker.c<Boolean> cVar2 = new cc.suitalk.ipcinvoker.c<Boolean>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.e.1
                @Override // cc.suitalk.ipcinvoker.c
                /* renamed from: c */
                public void i(Boolean bool) {
                    cc.suitalk.ipcinvoker.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.i(bool);
                    }
                }
            };
            if (bundle == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071SX", "0");
                cVar2.i(null);
                return;
            }
            String string = bundle.getString("pluginId");
            if (com.xunmeng.almighty.l.i.a(string)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071SY", "0");
                cVar2.i(false);
                return;
            }
            boolean z = bundle.getBoolean("pauseResume");
            Context c = com.xunmeng.almighty.client.a.c();
            if (c == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071T9", "0");
                cVar2.i(false);
                return;
            }
            AlmightyContainerManagerService almightyContainerManagerService = (AlmightyContainerManagerService) com.xunmeng.almighty.client.a.v(c, AlmightyContainerManagerService.class);
            if (almightyContainerManagerService == null) {
                try {
                    Thread.sleep(3000L);
                } catch (InterruptedException unused) {
                }
                if (((AlmightyContainerManagerService) com.xunmeng.almighty.client.a.v(c, AlmightyContainerManagerService.class)) == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071Tw", "0");
                    cVar2.i(false);
                    return;
                }
                cVar2.i(false);
                return;
            }
            if (z) {
                almightyContainerManagerService.t(string);
            } else {
                almightyContainerManagerService.u(string);
            }
            cVar2.i(true);
        }

        private e() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class f implements cc.suitalk.ipcinvoker.b<Bundle, Boolean> {
        private static final Map<String, AlmightyCallback<PluginStatus>> c = new ConcurrentHashMap();

        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(Bundle bundle, final cc.suitalk.ipcinvoker.c<Boolean> cVar) {
            cc.suitalk.ipcinvoker.c<Boolean> cVar2 = new cc.suitalk.ipcinvoker.c<Boolean>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.f.1
                @Override // cc.suitalk.ipcinvoker.c
                /* renamed from: c */
                public void i(Boolean bool) {
                    cc.suitalk.ipcinvoker.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.i(bool);
                    }
                }
            };
            if (bundle == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071SW", "0");
                cVar2.i(null);
                return;
            }
            String string = bundle.getString("pluginId");
            if (com.xunmeng.almighty.l.i.a(string)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071Ta", "0");
                cVar2.i(null);
                return;
            }
            int i = bundle.getInt(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION);
            Map<String, AlmightyCallback<PluginStatus>> map = c;
            AlmightyCallback almightyCallback = (AlmightyCallback) com.xunmeng.pinduoduo.aop_defensor.l.h(map, string);
            if (1 == i) {
                if (almightyCallback == null) {
                    AlmightyCallback<PluginStatus> almightyCallback2 = new AlmightyCallback<PluginStatus>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.f.2
                        @Override // com.xunmeng.almighty.bean.AlmightyCallback
                        /* renamed from: b */
                        public void callback(PluginStatus pluginStatus) {
                            AlmightyClientServiceImpl.notifyPluginLifecycleCallback(pluginStatus);
                        }
                    };
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, string, almightyCallback2);
                    com.xunmeng.almighty.ctnv8.context.a.e(string, almightyCallback2);
                }
            } else if (2 == i && almightyCallback != null) {
                map.remove(string);
                com.xunmeng.almighty.ctnv8.context.a.f(string, almightyCallback);
            }
            cVar2.i(null);
        }

        private f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class g implements cc.suitalk.ipcinvoker.b<String, com.xunmeng.pinduoduo.almighty.service.f> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(String str, final cc.suitalk.ipcinvoker.c<com.xunmeng.pinduoduo.almighty.service.f> cVar) {
            final cc.suitalk.ipcinvoker.c<com.xunmeng.pinduoduo.almighty.service.f> cVar2 = new cc.suitalk.ipcinvoker.c<com.xunmeng.pinduoduo.almighty.service.f>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.g.1
                @Override // cc.suitalk.ipcinvoker.c
                /* renamed from: c */
                public void i(com.xunmeng.pinduoduo.almighty.service.f fVar) {
                    cc.suitalk.ipcinvoker.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.i(fVar);
                    }
                }
            };
            if (str == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071SQ", "0");
                cVar2.i(null);
            } else if (com.xunmeng.almighty.l.i.a(str)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071SS", "0");
                cVar2.i(null);
            } else {
                if (!com.xunmeng.almighty.client.a.k()) {
                    com.xunmeng.almighty.sdk.b.c();
                    com.xunmeng.almighty.sdk.b.d();
                    if (!com.xunmeng.almighty.client.a.k()) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00071Td", "0");
                        cVar2.i(new com.xunmeng.pinduoduo.almighty.service.f(new com.xunmeng.almighty.bean.d(ContainerCode.ALMIGHTY_NOT_START, null, "almighty not start"), false));
                        return;
                    }
                }
                Context c = com.xunmeng.almighty.client.a.c();
                if (c == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071Te", "0");
                    cVar2.i(null);
                    return;
                }
                AlmightyContainerManagerService almightyContainerManagerService = (AlmightyContainerManagerService) com.xunmeng.almighty.client.a.v(c, AlmightyContainerManagerService.class);
                if (almightyContainerManagerService == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071Ts", "0");
                    cVar2.i(new com.xunmeng.pinduoduo.almighty.service.f(new com.xunmeng.almighty.bean.d(ContainerCode.ALMIGHTY_NOT_START, null, "service is null"), false));
                    return;
                }
                almightyContainerManagerService.q(str, new com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.g.2
                    @Override // com.xunmeng.almighty.bean.c
                    public void a() {
                        cVar2.i(new com.xunmeng.pinduoduo.almighty.service.f(null, true));
                    }

                    @Override // com.xunmeng.almighty.bean.AlmightyCallback
                    /* renamed from: d */
                    public void callback(com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a> dVar) {
                        cVar2.i(new com.xunmeng.pinduoduo.almighty.service.f(dVar, false));
                    }
                });
            }
        }

        private g() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class h implements cc.suitalk.ipcinvoker.b<String, Boolean> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(String str, final cc.suitalk.ipcinvoker.c<Boolean> cVar) {
            cc.suitalk.ipcinvoker.c<Boolean> cVar2 = new cc.suitalk.ipcinvoker.c<Boolean>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.h.1
                @Override // cc.suitalk.ipcinvoker.c
                /* renamed from: c */
                public void i(Boolean bool) {
                    cc.suitalk.ipcinvoker.c cVar3 = cVar;
                    if (cVar3 != null) {
                        cVar3.i(bool);
                    }
                }
            };
            if (str == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071SQ", "0");
                cVar2.i(null);
            } else if (com.xunmeng.almighty.l.i.a(str)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071SS", "0");
                cVar2.i(false);
            } else {
                Context c = com.xunmeng.almighty.client.a.c();
                if (c == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071Te", "0");
                    cVar2.i(false);
                    return;
                }
                AlmightyContainerManagerService almightyContainerManagerService = (AlmightyContainerManagerService) com.xunmeng.almighty.client.a.v(c, AlmightyContainerManagerService.class);
                if (almightyContainerManagerService == null) {
                    cVar2.i(false);
                } else {
                    cVar2.i(Boolean.valueOf(almightyContainerManagerService.s(str)));
                }
            }
        }

        private h() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class i implements com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>> {
        private final String c;
        private final WeakReference<com.xunmeng.almighty.bean.c<ContainerCode>> d;
        private final long e = SystemClock.elapsedRealtime();

        @Override // com.xunmeng.almighty.bean.c
        public void a() {
            com.xunmeng.almighty.bean.c<ContainerCode> cVar;
            WeakReference<com.xunmeng.almighty.bean.c<ContainerCode>> weakReference = this.d;
            if (weakReference != null && (cVar = weakReference.get()) != null) {
                cVar.a();
            }
        }

        public i(String str, WeakReference<com.xunmeng.almighty.bean.c<ContainerCode>> weakReference) {
            this.c = str;
            this.d = weakReference;
        }

        @Override // com.xunmeng.almighty.bean.AlmightyCallback
        /* renamed from: b */
        public void callback(com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a> dVar) {
            com.xunmeng.almighty.bean.c<ContainerCode> cVar;
            com.xunmeng.pinduoduo.almighty.f.b.a(this.c, dVar, (float) (SystemClock.elapsedRealtime() - this.e));
            WeakReference<com.xunmeng.almighty.bean.c<ContainerCode>> weakReference = this.d;
            if (weakReference != null && (cVar = weakReference.get()) != null) {
                cVar.callback(dVar.f1812a);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class k implements com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>> {
        private final String c;
        private final com.xunmeng.almighty.bean.f<ContainerCode> d;
        private final long e = SystemClock.elapsedRealtime();

        @Override // com.xunmeng.almighty.bean.c
        public void a() {
            com.xunmeng.almighty.bean.f<ContainerCode> fVar = this.d;
            if (fVar != null) {
                fVar.a();
            }
        }

        public k(String str, com.xunmeng.almighty.bean.f<ContainerCode> fVar) {
            this.c = str;
            this.d = fVar;
        }

        @Override // com.xunmeng.almighty.bean.AlmightyCallback
        /* renamed from: b */
        public void callback(com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a> dVar) {
            com.xunmeng.pinduoduo.almighty.f.b.a(this.c, dVar, (float) (SystemClock.elapsedRealtime() - this.e));
            com.xunmeng.almighty.bean.f<ContainerCode> fVar = this.d;
            if (fVar != null) {
                fVar.callback(dVar.f1812a);
            }
        }
    }

    public static void notifyPluginLifecycleCallback(PluginStatus pluginStatus) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Uu\u0005\u0007%s", "0", pluginStatus.toString());
        Context c2 = com.xunmeng.almighty.client.a.c();
        if (c2 == null) {
            return;
        }
        String b2 = com.xunmeng.almighty.l.b.b(c2);
        if (com.xunmeng.almighty.l.i.a(b2)) {
            return;
        }
        com.xunmeng.almighty.client.h.b.b(b2, pluginStatus, d.class, null);
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    @Deprecated
    public synchronized void addEventListener(String str, String str2, Map<String, String> map, com.xunmeng.almighty.eventbus.a.a aVar) {
        com.xunmeng.almighty.client.a.r(str, str2, map, aVar);
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    @Deprecated
    public void addEventListener(String str, Map<String, String> map, com.xunmeng.almighty.eventbus.a.a aVar) {
        addEventListener(null, str, map, aVar);
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public com.xunmeng.almighty.bean.h getPluginState(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071S9\u0005\u0007%s", "0", str);
        if (com.xunmeng.almighty.l.i.a(str)) {
            return new com.xunmeng.almighty.bean.h();
        }
        String C = com.xunmeng.almighty.client.a.C();
        if (com.xunmeng.almighty.l.i.a(C)) {
            return new com.xunmeng.almighty.bean.h();
        }
        Context c2 = com.xunmeng.almighty.client.a.c();
        if (c2 == null) {
            return new com.xunmeng.almighty.bean.h();
        }
        if (!cc.suitalk.ipcinvoker.e.j(c2, C)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071SK\u0005\u0007%s", "0", C);
            return new com.xunmeng.almighty.bean.h();
        }
        com.xunmeng.almighty.bean.h hVar = (com.xunmeng.almighty.bean.h) com.xunmeng.almighty.client.h.b.c(C, str, c.class, 2500);
        if (hVar == null) {
            return new com.xunmeng.almighty.bean.h();
        }
        return hVar;
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void pauseDispatchData(String str) {
        pauseResumeDispatchData(0, str, true);
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    @Deprecated
    public synchronized void removeEventListener(String str, com.xunmeng.almighty.eventbus.a.a aVar) {
        removeEventListener(null, str, aVar);
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    @Deprecated
    public synchronized void removeEventListener(String str, String str2, com.xunmeng.almighty.eventbus.a.a aVar) {
        com.xunmeng.almighty.client.a.u(str, str2, aVar);
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void resumeDispatchData(String str) {
        pauseResumeDispatchData(0, str, false);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class j extends WeakReference<com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>>> {
        private i b;

        public j(String str, WeakReference<com.xunmeng.almighty.bean.c<ContainerCode>> weakReference) {
            super(null);
            this.b = new i(str, weakReference);
        }

        @Override // java.lang.ref.Reference
        public void clear() {
            super.clear();
            this.b = null;
        }

        @Override // java.lang.ref.Reference
        /* renamed from: a */
        public com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>> get() {
            return this.b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class l implements AlmightyCallback<Boolean> {
        private final String b;
        private final WeakReference<AlmightyCallback<Boolean>> c;
        private final long d = SystemClock.elapsedRealtime();

        public l(String str, WeakReference<AlmightyCallback<Boolean>> weakReference) {
            this.b = str;
            this.c = weakReference;
        }

        @Override // com.xunmeng.almighty.bean.AlmightyCallback
        /* renamed from: a */
        public void callback(Boolean bool) {
            AlmightyCallback<Boolean> almightyCallback;
            if (p.g(bool)) {
                com.xunmeng.pinduoduo.almighty.f.b.b(this.b, (float) (SystemClock.elapsedRealtime() - this.d));
            }
            WeakReference<AlmightyCallback<Boolean>> weakReference = this.c;
            if (weakReference != null && (almightyCallback = weakReference.get()) != null) {
                almightyCallback.callback(bool);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class m extends WeakReference<AlmightyCallback<Boolean>> {
        private l b;

        public m(String str, WeakReference<AlmightyCallback<Boolean>> weakReference) {
            super(null);
            this.b = new l(str, weakReference);
        }

        @Override // java.lang.ref.Reference
        public void clear() {
            super.clear();
            this.b = null;
        }

        @Override // java.lang.ref.Reference
        /* renamed from: a */
        public AlmightyCallback<Boolean> get() {
            return this.b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class n implements AlmightyCallback<Boolean> {
        private final String b;
        private final AlmightyCallback<Boolean> c;
        private final long d = SystemClock.elapsedRealtime();

        public n(String str, AlmightyCallback<Boolean> almightyCallback) {
            this.b = str;
            this.c = almightyCallback;
        }

        @Override // com.xunmeng.almighty.bean.AlmightyCallback
        /* renamed from: a */
        public void callback(Boolean bool) {
            if (p.g(bool)) {
                com.xunmeng.pinduoduo.almighty.f.b.b(this.b, (float) (SystemClock.elapsedRealtime() - this.d));
            }
            AlmightyCallback<Boolean> almightyCallback = this.c;
            if (almightyCallback != null) {
                almightyCallback.callback(bool);
            }
        }
    }

    public static void callback(AlmightyCallback<Boolean> almightyCallback, boolean z) {
        if (almightyCallback != null) {
            almightyCallback.callback(Boolean.valueOf(z));
        }
    }

    public static void startOptionalPluginTask(final String str, final com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>> cVar) {
        final com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>> cVar2 = new com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.4
            @Override // com.xunmeng.almighty.bean.c
            public void a() {
                com.xunmeng.almighty.bean.c.this.a();
            }

            @Override // com.xunmeng.almighty.bean.AlmightyCallback
            /* renamed from: c */
            public void callback(com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a> dVar) {
                com.xunmeng.almighty.bean.c.this.callback(dVar);
            }
        };
        if (!com.xunmeng.almighty.client.a.k()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071TO", "0");
            com.xunmeng.almighty.sdk.b.c();
            com.xunmeng.almighty.sdk.b.d();
            if (!com.xunmeng.almighty.client.a.k()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071TP", "0");
                cVar2.callback(com.xunmeng.almighty.bean.d.c(ContainerCode.ALMIGHTY_NOT_START, "almighty not start"));
                return;
            }
        }
        if (com.xunmeng.almighty.client.a.c() == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071TU", "0");
            cVar2.callback(com.xunmeng.almighty.bean.d.c(ContainerCode.ALMIGHTY_NOT_START, "almighty not start"));
            return;
        }
        final String C = com.xunmeng.almighty.client.a.C();
        if (com.xunmeng.almighty.l.i.a(C)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Ut", "0");
            cVar2.callback(com.xunmeng.almighty.bean.d.c(ContainerCode.ALMIGHTY_NOT_START, "almighty not start"));
            return;
        }
        cc.suitalk.ipcinvoker.f.d(C, str, g.class, new cc.suitalk.ipcinvoker.c<com.xunmeng.pinduoduo.almighty.service.f>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.5
            @Override // cc.suitalk.ipcinvoker.c
            /* renamed from: d */
            public void i(com.xunmeng.pinduoduo.almighty.service.f fVar) {
                if (fVar == null) {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                    cc.suitalk.ipcinvoker.f.d(C, str, g.class, new cc.suitalk.ipcinvoker.c<com.xunmeng.pinduoduo.almighty.service.f>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.5.1
                        @Override // cc.suitalk.ipcinvoker.c
                        /* renamed from: b */
                        public void i(com.xunmeng.pinduoduo.almighty.service.f fVar2) {
                            boolean z = false;
                            if (AbTest.instance().isFlowControl("ab_almighty_al_retry_invoke_5850", false)) {
                                if (fVar2 != null) {
                                    z = true;
                                }
                                com.xunmeng.pinduoduo.almighty.f.a.a(z);
                            }
                            if (fVar2 != null) {
                                if (fVar2.b) {
                                    cVar2.a();
                                    return;
                                } else {
                                    cVar2.callback(fVar2.f6373a);
                                    return;
                                }
                            }
                            cVar2.callback(com.xunmeng.almighty.bean.d.c(ContainerCode.OTHER_ERROR, "ipc error"));
                        }
                    });
                } else if (fVar.b) {
                    cVar2.a();
                } else {
                    cVar2.callback(fVar.f6373a);
                }
            }
        });
    }

    public static void startOptionalPluginTaskRef(final String str, final WeakReference<com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>>> weakReference) {
        final com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>> cVar = new com.xunmeng.almighty.bean.c<com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a>>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.2
            @Override // com.xunmeng.almighty.bean.c
            public void a() {
                com.xunmeng.almighty.bean.c cVar2;
                WeakReference weakReference2 = weakReference;
                if (weakReference2 != null && (cVar2 = (com.xunmeng.almighty.bean.c) weakReference2.get()) != null) {
                    cVar2.a();
                }
            }

            @Override // com.xunmeng.almighty.bean.AlmightyCallback
            /* renamed from: c */
            public void callback(com.xunmeng.almighty.bean.d<com.xunmeng.almighty.service.container.a> dVar) {
                com.xunmeng.almighty.bean.c cVar2;
                WeakReference weakReference2 = weakReference;
                if (weakReference2 != null && (cVar2 = (com.xunmeng.almighty.bean.c) weakReference2.get()) != null) {
                    cVar2.callback(dVar);
                }
            }
        };
        if (!com.xunmeng.almighty.client.a.k()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071SO", "0");
            com.xunmeng.almighty.sdk.b.c();
            com.xunmeng.almighty.sdk.b.d();
            if (!com.xunmeng.almighty.client.a.k()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Tj", "0");
                cVar.callback(com.xunmeng.almighty.bean.d.c(ContainerCode.ALMIGHTY_NOT_START, "almighty not start"));
                return;
            }
        }
        if (com.xunmeng.almighty.client.a.c() == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Tk", "0");
            cVar.callback(com.xunmeng.almighty.bean.d.c(ContainerCode.ALMIGHTY_NOT_START, "almighty not start"));
            return;
        }
        final String C = com.xunmeng.almighty.client.a.C();
        if (com.xunmeng.almighty.l.i.a(C)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071To", "0");
            cVar.callback(com.xunmeng.almighty.bean.d.c(ContainerCode.ALMIGHTY_NOT_START, "almighty not start"));
            return;
        }
        cc.suitalk.ipcinvoker.f.d(C, str, g.class, new cc.suitalk.ipcinvoker.c<com.xunmeng.pinduoduo.almighty.service.f>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.3
            @Override // cc.suitalk.ipcinvoker.c
            /* renamed from: e */
            public void i(com.xunmeng.pinduoduo.almighty.service.f fVar) {
                if (fVar == null) {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException unused) {
                    }
                    cc.suitalk.ipcinvoker.f.d(C, str, g.class, new cc.suitalk.ipcinvoker.c<com.xunmeng.pinduoduo.almighty.service.f>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.3.1
                        @Override // cc.suitalk.ipcinvoker.c
                        /* renamed from: b */
                        public void i(com.xunmeng.pinduoduo.almighty.service.f fVar2) {
                            boolean z = false;
                            if (AbTest.instance().isFlowControl("ab_almighty_al_retry_invoke_5850", false)) {
                                if (fVar2 != null) {
                                    z = true;
                                }
                                com.xunmeng.pinduoduo.almighty.f.a.a(z);
                            }
                            if (weakReference == null) {
                                Logger.logW(com.pushsdk.a.d, "\u0005\u00071So", "0");
                            } else if (fVar2 != null) {
                                if (fVar2.b) {
                                    cVar.a();
                                } else {
                                    cVar.callback(fVar2.f6373a);
                                }
                            } else {
                                cVar.callback(com.xunmeng.almighty.bean.d.c(ContainerCode.OTHER_ERROR, "ipc error"));
                            }
                        }
                    });
                } else if (fVar.b) {
                    cVar.a();
                } else {
                    cVar.callback(fVar.f6373a);
                }
            }
        });
    }

    public static void weakRefCallback(WeakReference<AlmightyCallback<Boolean>> weakReference, boolean z) {
        AlmightyCallback<Boolean> almightyCallback;
        if (weakReference != null && (almightyCallback = weakReference.get()) != null) {
            almightyCallback.callback(Boolean.valueOf(z));
        }
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void addPluginLifecycleListener(final String str, final WeakReference<AlmightyCallback<PluginStatus>> weakReference) {
        this.executor.a(new Runnable() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.10
            @Override // java.lang.Runnable
            public void run() {
                synchronized (AlmightyClientServiceImpl.pluginLifecycleListenerRefMap) {
                    Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(AlmightyClientServiceImpl.pluginLifecycleListenerRefMap, str);
                    if (set == null) {
                        set = Collections.synchronizedSet(new HashSet());
                        com.xunmeng.pinduoduo.aop_defensor.l.I(AlmightyClientServiceImpl.pluginLifecycleListenerRefMap, str, set);
                    }
                    set.add(weakReference);
                    String C = com.xunmeng.almighty.client.a.C();
                    if (com.xunmeng.almighty.l.i.a(C)) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("pluginId", str);
                    bundle.putInt(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, 1);
                    cc.suitalk.ipcinvoker.f.d(C, bundle, f.class, null);
                }
            }
        }, "Almighty#PluginLifecycle");
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void dispatch(Map<String, String> map) {
        if (map == null) {
            return;
        }
        com.xunmeng.almighty.client.a.i(map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$pauseResumeDispatchData$0$AlmightyClientServiceImpl(int i2, String str, boolean z) {
        pauseResumeDispatchData(i2 + 1, str, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$pauseResumeDispatchData$1$AlmightyClientServiceImpl(int i2, String str, boolean z) {
        pauseResumeDispatchData(i2 + 1, str, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$pauseResumeDispatchData$2$AlmightyClientServiceImpl(final int i2, final String str, final boolean z) {
        if (i2 >= 3) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Uw", "0");
        } else if (!com.xunmeng.almighty.client.a.k()) {
            ThreadPool.getInstance().delayTask(ThreadBiz.Almighty, "Almighty#PauseDispatch", new Runnable(this, i2, str, z) { // from class: com.xunmeng.pinduoduo.almighty.service.b

                /* renamed from: a  reason: collision with root package name */
                private final AlmightyClientServiceImpl f6369a;
                private final int b;
                private final String c;
                private final boolean d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6369a.lambda$pauseResumeDispatchData$0$AlmightyClientServiceImpl(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6369a = this;
                    this.b = i2;
                    this.c = str;
                    this.d = z;
                }
            }, 5000L);
        } else {
            Context c2 = com.xunmeng.almighty.client.a.c();
            if (c2 == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071TU", "0");
                return;
            }
            String C = com.xunmeng.almighty.client.a.C();
            if (com.xunmeng.almighty.l.i.a(C)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071Ut", "0");
            } else if (!cc.suitalk.ipcinvoker.e.j(c2, C)) {
                ThreadPool.getInstance().delayTask(ThreadBiz.Almighty, "Almighty#PauseDispatch", new Runnable(this, i2, str, z) { // from class: com.xunmeng.pinduoduo.almighty.service.c

                    /* renamed from: a  reason: collision with root package name */
                    private final AlmightyClientServiceImpl f6370a;
                    private final int b;
                    private final String c;
                    private final boolean d;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f6370a.lambda$pauseResumeDispatchData$1$AlmightyClientServiceImpl(this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6370a = this;
                        this.b = i2;
                        this.c = str;
                        this.d = z;
                    }
                }, 5000L);
            } else {
                Bundle bundle = new Bundle();
                bundle.putString("pluginId", str);
                bundle.putBoolean("pauseResume", z);
                cc.suitalk.ipcinvoker.f.d(C, bundle, e.class, null);
            }
        }
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void removePluginLifecycleListener(final String str, final WeakReference<AlmightyCallback<PluginStatus>> weakReference) {
        this.executor.a(new Runnable() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.11
            @Override // java.lang.Runnable
            public void run() {
                synchronized (AlmightyClientServiceImpl.pluginLifecycleListenerRefMap) {
                    Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(AlmightyClientServiceImpl.pluginLifecycleListenerRefMap, str);
                    if (set == null) {
                        return;
                    }
                    if (!set.contains(weakReference)) {
                        return;
                    }
                    set.remove(weakReference);
                    String C = com.xunmeng.almighty.client.a.C();
                    if (com.xunmeng.almighty.l.i.a(C)) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("pluginId", str);
                    bundle.putInt(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, 2);
                    cc.suitalk.ipcinvoker.f.d(C, bundle, f.class, null);
                }
            }
        }, "Almighty#PluginLifecycle");
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void startOptionalPlugin(final String str, final com.xunmeng.almighty.bean.f<ContainerCode> fVar) {
        this.executor.a(new Runnable() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.1
            @Override // java.lang.Runnable
            public void run() {
                String str2 = str;
                AlmightyClientServiceImpl.startOptionalPluginTask(str2, new k(str2, fVar));
            }
        }, "Almighty#StartOptionalPlugin");
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void startOptionalPlugin(final String str, final WeakReference<com.xunmeng.almighty.bean.c<ContainerCode>> weakReference) {
        this.executor.a(new Runnable() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.6
            @Override // java.lang.Runnable
            public void run() {
                AlmightyClientServiceImpl.startOptionalPluginTaskRef(str, new j(str, weakReference));
            }
        }, "Almighty#StartOptionalPlugin");
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void stopOptionalPlugin(final String str, AlmightyCallback<Boolean> almightyCallback) {
        final n nVar = new n(str, almightyCallback);
        this.executor.a(new Runnable() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.7
            @Override // java.lang.Runnable
            public void run() {
                if (com.xunmeng.almighty.client.a.c() == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071Sl", "0");
                    AlmightyClientServiceImpl.callback(nVar, false);
                    return;
                }
                String C = com.xunmeng.almighty.client.a.C();
                if (com.xunmeng.almighty.l.i.a(C)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071Sm", "0");
                    AlmightyClientServiceImpl.callback(nVar, false);
                    return;
                }
                cc.suitalk.ipcinvoker.f.d(C, str, h.class, new cc.suitalk.ipcinvoker.c<Boolean>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.7.1
                    @Override // cc.suitalk.ipcinvoker.c
                    /* renamed from: b */
                    public void i(Boolean bool) {
                        if (bool != null && p.g(bool)) {
                            AlmightyClientServiceImpl.callback(nVar, true);
                        } else {
                            AlmightyClientServiceImpl.callback(nVar, false);
                        }
                    }
                });
            }
        }, "Almighty#StopOptionalPlugin");
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void stopOptionalPlugin(final String str, WeakReference<AlmightyCallback<Boolean>> weakReference) {
        final m mVar = new m(str, weakReference);
        this.executor.a(new Runnable() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.8
            @Override // java.lang.Runnable
            public void run() {
                if (com.xunmeng.almighty.client.a.c() == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071Sl", "0");
                    AlmightyClientServiceImpl.weakRefCallback(mVar, false);
                    return;
                }
                String C = com.xunmeng.almighty.client.a.C();
                if (com.xunmeng.almighty.l.i.a(C)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071Sm", "0");
                    AlmightyClientServiceImpl.weakRefCallback(mVar, false);
                    return;
                }
                cc.suitalk.ipcinvoker.f.d(C, str, h.class, new cc.suitalk.ipcinvoker.c<Boolean>() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.8.1
                    @Override // cc.suitalk.ipcinvoker.c
                    /* renamed from: b */
                    public void i(Boolean bool) {
                        if (bool != null && p.g(bool)) {
                            AlmightyClientServiceImpl.weakRefCallback(mVar, true);
                        } else {
                            AlmightyClientServiceImpl.weakRefCallback(mVar, false);
                        }
                    }
                });
            }
        }, "Almighty#StopOptionalPlugin");
    }

    private void pauseResumeDispatchData(final int i2, final String str, final boolean z) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Almighty, "Almighty#PauseDispatch", new Runnable(this, i2, str, z) { // from class: com.xunmeng.pinduoduo.almighty.service.a

            /* renamed from: a  reason: collision with root package name */
            private final AlmightyClientServiceImpl f6368a;
            private final int b;
            private final String c;
            private final boolean d;

            @Override // java.lang.Runnable
            public void run() {
                this.f6368a.lambda$pauseResumeDispatchData$2$AlmightyClientServiceImpl(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6368a = this;
                this.b = i2;
                this.c = str;
                this.d = z;
            }
        });
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void downloadPlugin(String str, WeakReference<AlmightyFileDownloadListener> weakReference) {
        AlmightyFileDownloadListener almightyFileDownloadListener;
        String C = com.xunmeng.almighty.client.a.C();
        if (com.xunmeng.almighty.l.i.a(C)) {
            if (weakReference != null && (almightyFileDownloadListener = weakReference.get()) != null) {
                almightyFileDownloadListener.onFailed(str);
                return;
            }
            return;
        }
        cc.suitalk.ipcinvoker.f.d(C, str, a.class, new AnonymousClass9(weakReference, str));
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public List<String> getPluginListByEvent(String str) {
        String C = com.xunmeng.almighty.client.a.C();
        if (com.xunmeng.almighty.l.i.a(C)) {
            return Collections.emptyList();
        }
        if (com.xunmeng.almighty.client.a.B() && com.xunmeng.almighty.l.i.d(C, com.xunmeng.almighty.client.a.q())) {
            return Collections.emptyList();
        }
        Bundle bundle = (Bundle) com.xunmeng.almighty.client.h.b.c(C, str, b.class, 2500);
        if (bundle == null) {
            return Collections.emptyList();
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pluginList");
        if (stringArrayList == null) {
            return Collections.emptyList();
        }
        return stringArrayList;
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public <T extends AlmightyService> T getService(Context context, Class<T> cls) {
        return (T) com.xunmeng.almighty.client.a.v(context, cls);
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public <T extends AlmightyService> T getService(Context context, String str) {
        return (T) com.xunmeng.almighty.client.a.w(context, str);
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public <T extends AlmightyService> T getServiceOptional(Context context, Class<T> cls) {
        return (T) com.xunmeng.almighty.client.a.x(context, cls);
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public <T extends AlmightyService> T getServiceOptional(Context context, String str) {
        return (T) com.xunmeng.almighty.client.a.y(context, str);
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public boolean isEventAvailable(String str) {
        if (com.xunmeng.almighty.l.i.a(com.xunmeng.almighty.client.a.q()) || getPluginListByEvent(str).isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void addEventListener(String str, Map<String, String> map, WeakReference<com.xunmeng.almighty.eventbus.a.a> weakReference) {
        com.xunmeng.almighty.client.a.s(str, map, weakReference);
    }

    @Override // com.xunmeng.almighty.al.api.AlmightyClientService
    public void removeEventListener(String str, WeakReference<com.xunmeng.almighty.eventbus.a.a> weakReference) {
        com.xunmeng.almighty.client.a.t(str, weakReference);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a implements cc.suitalk.ipcinvoker.b<String, Boolean> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(String str, final cc.suitalk.ipcinvoker.c<Boolean> cVar) {
            if (str == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071T3", "0");
                cVar.i(false);
            } else if (com.xunmeng.almighty.l.i.a(str)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071T4", "0");
                cVar.i(false);
            } else {
                Context c = com.xunmeng.almighty.client.a.c();
                if (c == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071T5", "0");
                    cVar.i(false);
                    return;
                }
                AlmightyContainerManagerService almightyContainerManagerService = (AlmightyContainerManagerService) com.xunmeng.almighty.client.a.v(c, AlmightyContainerManagerService.class);
                if (almightyContainerManagerService == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071T6", "0");
                    cVar.i(false);
                    return;
                }
                almightyContainerManagerService.r(str, new AlmightyFileDownloadListener() { // from class: com.xunmeng.pinduoduo.almighty.service.AlmightyClientServiceImpl.a.1
                    @Override // com.xunmeng.almighty.file.listener.AlmightyFileDownloadListener
                    public void onFailed(String str2) {
                        cVar.i(false);
                    }

                    @Override // com.xunmeng.almighty.file.listener.AlmightyFileDownloadListener
                    public void onSuccess(String str2) {
                        cVar.i(true);
                    }
                });
            }
        }

        private a() {
        }
    }
}
