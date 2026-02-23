package com.xunmeng.pinduoduo.app_lego.v8.preload;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_lego.v8.preload.i;
import com.xunmeng.pinduoduo.app_lego.v8.preload.v;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.lego.service.ILegoPreloadService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class LegoPreloadServiceImpl implements ILegoPreloadService {
    @Override // com.xunmeng.pinduoduo.lego.service.ILegoPreloadService
    public void preloadLDS(String str) {
        preloadLDSWithCallback(str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$preloadLDSWithCallback$2$LegoPreloadServiceImpl(ILegoPreloadService.a aVar, bg bgVar) {
        if (!TextUtils.isEmpty(bgVar.e)) {
            aVar.a(bgVar.e);
        } else {
            aVar.a(bgVar.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$startProcess$3$LegoPreloadServiceImpl(String str) {
        try {
            p.a("deleteCsPreloadFile, key:" + str);
            if (i.a.d(str)) {
                i.a.c(str);
            }
        } catch (Exception unused) {
            p.a("deleteCsPreloadFile exception");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$startProcess$4$LegoPreloadServiceImpl(final String str, Object obj) {
        if (obj instanceof JSONObject) {
            p.a("get config success, start write file");
            i.a.a(str, obj.toString());
            p.a("get config success, end write file");
            if (i.a.d(str)) {
                p.a("file exist after write");
            }
            ThreadPool.getInstance().delayTask(ThreadBiz.Lego, "LegoPreloadServiceImpl#deleteCsFile", new Runnable(str) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.f

                /* renamed from: a  reason: collision with root package name */
                private final String f7560a;

                @Override // java.lang.Runnable
                public void run() {
                    LegoPreloadServiceImpl.lambda$startProcess$3$LegoPreloadServiceImpl(this.f7560a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7560a = str;
                }
            }, 180000L);
        }
    }

    private void onCallback(com.xunmeng.pinduoduo.lego.service.k<Boolean> kVar, boolean z) {
        if (kVar != null) {
            kVar.a(Boolean.valueOf(z));
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoPreloadService
    public com.xunmeng.pinduoduo.lego.service.c findLDSCache(String str) {
        com.xunmeng.pinduoduo.lego.log.d.f("LegoPreloadService", "findLDSCache legoSsrAPi=" + str);
        return i.w(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$preloadSubLibWithBundleCache$0$LegoPreloadServiceImpl(com.xunmeng.pinduoduo.lego.service.k kVar, Object obj) {
        com.xunmeng.pinduoduo.lego.log.d.f("LegoPreloadService", "preloadSubLibWithBundleCache success");
        onCallback(kVar, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$preloadSubLibWithBundleCache$1$LegoPreloadServiceImpl(com.xunmeng.pinduoduo.lego.service.k kVar, Object obj) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007262", "0");
        onCallback(kVar, false);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoPreloadService
    public boolean preloadLDSForCS(String str, String str2) {
        JSONObject jSONObject;
        p.a("preloadLDSForCS called, url:" + str + ", key:" + str2);
        p.a("hit gray preloadLDSForCS");
        try {
            ForwardProps C = com.xunmeng.pinduoduo.router.e.C(str);
            if (C.getProps() != null) {
                jSONObject = new JSONObject(C.getProps());
            } else {
                jSONObject = new JSONObject();
            }
            String optString = jSONObject.optString("lego_ssr_api");
            if ("pdd_lego_v8_container".equals(C.getType()) && !TextUtils.isEmpty(optString)) {
                p.a("type is lego, start preloadLDSForCS");
                startProcess(jSONObject, str, optString, str2);
                return true;
            }
            return false;
        } catch (Exception e) {
            p.a("preloadLDSForCS exception");
            ThrowableExtension.printStackTrace(e);
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoPreloadService
    public String preloadLDSForRouter(String str, Bundle bundle) {
        ForwardProps C;
        JSONObject jSONObject;
        String optString;
        com.xunmeng.pinduoduo.lego.log.e.a("start preloadLDSForRouter");
        try {
            C = com.xunmeng.pinduoduo.router.e.C(str);
            jSONObject = new JSONObject(C.getProps());
            optString = jSONObject.optString("lego_ssr_api");
        } catch (Exception e) {
            com.xunmeng.pinduoduo.lego.log.e.a("end preloadLDSForRouter with exception");
            ThrowableExtension.printStackTrace(e);
        }
        if ("pdd_lego_v8_container".equals(C.getType()) && !TextUtils.isEmpty(optString)) {
            String optString2 = jSONObject.optString("_cs_preload_id");
            if (bundle != null) {
                bundle.putLong("_lego_router", SystemClock.elapsedRealtime());
                bundle.putLong("_lego_router_start", System.currentTimeMillis());
            }
            String str2 = SystemClock.elapsedRealtime() + com.pushsdk.a.d;
            bq a2 = bi.a(optString, str, str2, com.xunmeng.pinduoduo.lego.v8.utils.k.h());
            if (!TextUtils.isEmpty(optString2) && (a2 instanceof v)) {
                ((v) a2).D(optString2);
            }
            if (a2.E(jSONObject)) {
                i.l().b(str2, a2);
                com.xunmeng.pinduoduo.lego.log.e.a("end preloadLDSForRouter");
                return str2;
            }
            return null;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoPreloadService
    public void preloadLDSWithCallback(String str, final ILegoPreloadService.a aVar) {
        String str2 = SystemClock.elapsedRealtime() + com.pushsdk.a.d;
        v vVar = (v) bi.a(str, com.pushsdk.a.d, "preloadLDS-" + str2, "preloadLDS-" + str2);
        if (aVar != null) {
            vVar.C(true, new android.support.v4.util.c(aVar) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.c

                /* renamed from: a  reason: collision with root package name */
                private final ILegoPreloadService.a f7555a;

                @Override // android.support.v4.util.c
                public void accept(Object obj) {
                    LegoPreloadServiceImpl.lambda$preloadLDSWithCallback$2$LegoPreloadServiceImpl(this.f7555a, (bg) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7555a = aVar;
                }
            });
        } else {
            vVar.C(true, null);
        }
        vVar.E(new JSONObject());
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoPreloadService
    public void preloadSubLibWithBundleCache(String str, final com.xunmeng.pinduoduo.lego.service.k<Boolean> kVar) {
        if (!com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_android_enable_sub_lib_preload_6730", true)) {
            com.xunmeng.pinduoduo.lego.log.d.f("LegoPreloadService", "preloadSubLibWithBundleCache not allowed");
            onCallback(kVar, false);
        } else if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.lego.log.d.f("LegoPreloadService", "preloadSubLibWithBundleCache routerUrl is empty");
            onCallback(kVar, false);
        } else {
            ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(str);
            String str2 = com.pushsdk.a.d;
            if (url2ForwardProps != null) {
                try {
                    if (url2ForwardProps.getProps() != null) {
                        str2 = new JSONObject(url2ForwardProps.getProps()).optString("lego_ssr_api");
                    }
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
            if (TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.lego.log.d.f("LegoPreloadService", "preloadSubLibWithBundleCache ssrPath is empty");
                onCallback(kVar, false);
                return;
            }
            com.xunmeng.pinduoduo.lego.log.d.f("LegoPreloadService", "preloadSubLibWithBundleCache ssrPath: " + str2);
            g j = i.l().j(str2, setDisableVita(str), true);
            if (j != null && !com.xunmeng.pinduoduo.lego.dependency.a.g().P(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), j.g)) {
                if (LegoLDSApolloInstance.LEGO_LDS_CACHE_LOAD_ENABLE.isOn()) {
                    if (j.y == null) {
                        com.xunmeng.pinduoduo.lego.log.d.f("LegoPreloadService", "preloadSubLibWithBundleCache has no lib");
                        onCallback(kVar, true);
                        return;
                    }
                    j.y.r().I(new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(this, kVar) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.a
                        private final LegoPreloadServiceImpl b;
                        private final com.xunmeng.pinduoduo.lego.service.k c;

                        @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                        public void a(Object obj) {
                            this.b.lambda$preloadSubLibWithBundleCache$0$LegoPreloadServiceImpl(this.c, obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = kVar;
                        }
                    }, new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(this, kVar) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.b
                        private final LegoPreloadServiceImpl b;
                        private final com.xunmeng.pinduoduo.lego.service.k c;

                        @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                        public void a(Object obj) {
                            this.b.lambda$preloadSubLibWithBundleCache$1$LegoPreloadServiceImpl(this.c, obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = kVar;
                        }
                    });
                    return;
                }
                com.xunmeng.pinduoduo.lego.log.d.f("LegoPreloadService", "preloadSubLibWithBundleCache cache invalid");
                onCallback(kVar, false);
                return;
            }
            com.xunmeng.pinduoduo.lego.log.d.f("LegoPreloadService", "preloadSubLibWithBundleCache cache is null or needUpgrade");
            onCallback(kVar, false);
        }
    }

    public void startProcess(JSONObject jSONObject, String str, String str2, final String str3) {
        boolean z;
        p.a("start preload lds");
        com.xunmeng.pinduoduo.lego.v8.core.ao aoVar = new com.xunmeng.pinduoduo.lego.v8.core.ao();
        p.a("start cache param");
        String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        int i = -1;
        if (!TextUtils.isEmpty(optString)) {
            Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(optString);
            if (cc.b(a2, "lego_cache_enable", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            i = cc.b(a2, "cache_expire_duration", -1);
        } else {
            z = false;
        }
        p.a("end cache param");
        aoVar.f16841a = System.currentTimeMillis();
        com.xunmeng.pinduoduo.lego.v8.utils.j jVar = new com.xunmeng.pinduoduo.lego.v8.utils.j(com.xunmeng.pinduoduo.lego.v8.utils.k.h());
        p.a("start readCache");
        aoVar.m = SystemClock.elapsedRealtime();
        aoVar.n = System.currentTimeMillis();
        v.a readCache = readCache(z, i, aoVar, str2, setDisableVita(str), jVar);
        aoVar.o = System.currentTimeMillis();
        p.a("end readCache");
        if (com.xunmeng.pinduoduo.lego.dependency.a.g().P(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), readCache.c)) {
            p.a(com.xunmeng.pinduoduo.aop_defensor.h.h("needUpgrade: %s < %s", com.xunmeng.pinduoduo.lego.dependency.a.g().Q(com.xunmeng.pinduoduo.lego.dependency.a.g().l()), readCache.c));
            readCache.f7580a = null;
            readCache.b = null;
            readCache.c = null;
            readCache.e = null;
            readCache.d = 0L;
        }
        p.a("start getConfig");
        aoVar.J = System.currentTimeMillis();
        aoVar.P = SystemClock.elapsedRealtime();
        v.G(str2, jSONObject, false, readCache.f7580a, readCache.b, aoVar, false, com.pushsdk.a.d, jVar).m(new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(str3) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.d
            private final String b;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
            public void a(Object obj) {
                LegoPreloadServiceImpl.lambda$startProcess$4$LegoPreloadServiceImpl(this.b, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str3;
            }
        }, e.b);
        p.a("end getConfig");
        p.a("end preload lds");
    }

    private v.a readCache(boolean z, int i, com.xunmeng.pinduoduo.lego.v8.core.ao aoVar, String str, boolean z2, com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        Pair<Long, g> k = i.l().k(str, z, i, aoVar, z2, dVar);
        g gVar = (g) k.second;
        if (gVar != null) {
            return new v.a((g) k.second, gVar.f, gVar.g, gVar.h, com.xunmeng.pinduoduo.aop_defensor.p.c((Long) k.first));
        }
        return new v.a(null, null, null, null, com.xunmeng.pinduoduo.aop_defensor.p.c((Long) k.first));
    }

    private boolean setDisableVita(String str) {
        if (cc.b(com.xunmeng.pinduoduo.aop_defensor.r.a(str), "forbid_compackage", 0) != 1) {
            return false;
        }
        return true;
    }
}
