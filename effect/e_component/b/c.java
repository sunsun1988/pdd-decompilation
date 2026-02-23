package com.xunmeng.pinduoduo.effect.e_component.b;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.effect_core_api.foundation.aa;
import com.xunmeng.effect_core_api.foundation.k;
import com.xunmeng.effect_core_api.foundation.m;
import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.effect.e_component.utils.CompFetchMonitor;
import com.xunmeng.pinduoduo.effect.e_component.utils.h;
import com.xunmeng.pinduoduo.effect.foundation.IFetcherListener;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f14387a = com.xunmeng.pinduoduo.effect.e_component.a.b.a("EffectComponentLoad");
    public static final long b = r();
    private final Map<String, Boolean> o = new ConcurrentHashMap();
    public final aa c = com.xunmeng.effect_core_api.foundation.d.a().SO_LOADER();
    private boolean p = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public final class a implements IFetcherListener {
        private final IFetcherListener b;
        private long c = SystemClock.elapsedRealtime();

        public a(IFetcherListener iFetcherListener) {
            this.b = iFetcherListener;
        }

        @Override // com.xunmeng.pinduoduo.effect.foundation.IFetcherListener
        public void onFetchEnd(String str, IFetcherListener.UpdateResult updateResult, String str2) {
            o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
            String str3 = c.f14387a;
            LOG.e(str3, "onFetchEnd(FetchListenerWrapper.java) call with: compId = [" + str + "], result = [" + updateResult + "], errorMsg = [" + str2 + "]");
            CompFetchMonitor.ComponentType componentType = CompFetchMonitor.ComponentType.COMPS_ORIGIN;
            if (!c.this.n(str)) {
                componentType = CompFetchMonitor.ComponentType.COMPS_LOCAL;
            }
            CompFetchMonitor.ComponentType componentType2 = componentType;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.c;
            int i = AnonymousClass5.f14392a[updateResult.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        CompFetchMonitor.b(CompFetchMonitor.CompsFetchType.COMPS_FETCH_LATEST, CompFetchMonitor.CompsFetchResult.COMPS_FETCH_NO_UPDATE, componentType2, (float) elapsedRealtime, null, str);
                    }
                } else {
                    CompFetchMonitor.b(CompFetchMonitor.CompsFetchType.COMPS_FETCH_LATEST, CompFetchMonitor.CompsFetchResult.COMPS_FETCH_SUCCESS, componentType2, (float) elapsedRealtime, null, str);
                }
            } else {
                CompFetchMonitor.b(CompFetchMonitor.CompsFetchType.COMPS_FETCH_LATEST, CompFetchMonitor.CompsFetchResult.COMPS_FETCH_FAIL, componentType2, (float) elapsedRealtime, new RuntimeException(str2), str);
            }
            IFetcherListener iFetcherListener = this.b;
            if (iFetcherListener != null) {
                iFetcherListener.onFetchEnd(str, updateResult, str2);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void onResult(int i, Map<String, String> map);
    }

    public void d() {
        j(null);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.effect.e_component.b.c$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14392a;

        static {
            int[] iArr = new int[IFetcherListener.UpdateResult.values().length];
            f14392a = iArr;
            try {
                iArr[IFetcherListener.UpdateResult.FAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14392a[IFetcherListener.UpdateResult.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14392a[IFetcherListener.UpdateResult.NO_UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static long r() {
        return com.xunmeng.pinduoduo.effect.e_component.utils.b.a("effectResource.load_base_wait_timeoutMs", 45000L);
    }

    public void g(final CountDownLatch countDownLatch, final Map<String, String> map) {
        this.c.f(new k.a() { // from class: com.xunmeng.pinduoduo.effect.e_component.b.c.2
            @Override // com.xunmeng.effect_core_api.foundation.k.a
            public void onReady(String str) {
                c.this.c.d(null);
                o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                String str2 = c.f14387a;
                LOG.e(str2, "downloadScriptX:" + str);
                countDownLatch.countDown();
            }

            @Override // com.xunmeng.effect_core_api.foundation.k.a
            public void onFailed(String str, String str2) {
                o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                String str3 = c.f14387a;
                LOG.e(str3, "downloadScriptX:" + str + ";" + str2);
                countDownLatch.countDown();
                l.I(map, str, String.valueOf(str2));
            }

            @Override // com.xunmeng.effect_core_api.foundation.k.a
            public void onLocalSoCheckEnd(boolean z, List list) {
                com.xunmeng.effect_core_api.foundation.l.a(this, z, list);
            }
        });
    }

    public void i(final CountDownLatch countDownLatch, final Map<String, String> map, g gVar, boolean z) {
        ArrayList arrayList = new ArrayList(this.c.b(gVar.b));
        arrayList.add(gVar.b);
        final CountDownLatch countDownLatch2 = new CountDownLatch(l.u(arrayList));
        com.xunmeng.effect_core_api.foundation.d.a().dynamicSO().b(arrayList, new k.a() { // from class: com.xunmeng.pinduoduo.effect.e_component.b.c.4
            @Override // com.xunmeng.effect_core_api.foundation.k.a
            public void onReady(String str) {
                countDownLatch2.countDown();
                if (countDownLatch2.getCount() == 0) {
                    try {
                        d.b().d(com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().a(), str, null);
                    } catch (Throwable th) {
                        com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(th, c.f14387a);
                    }
                    countDownLatch.countDown();
                }
                o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                String str2 = c.f14387a;
                LOG.e(str2, "downloadSo:" + str);
            }

            @Override // com.xunmeng.effect_core_api.foundation.k.a
            public void onFailed(String str, String str2) {
                o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                String str3 = c.f14387a;
                LOG.e(str3, "downloadSo:" + str + ";" + str2);
                countDownLatch.countDown();
                l.I(map, str, String.valueOf(str2));
            }

            @Override // com.xunmeng.effect_core_api.foundation.k.a
            public void onLocalSoCheckEnd(boolean z2, List list) {
                com.xunmeng.effect_core_api.foundation.l.a(this, z2, list);
            }
        }, z);
    }

    public void j(IFetcherListener iFetcherListener) {
        q(Collections.singletonList("com.xunmeng.pinduoduo.effect.commonLuaRes"), "effect_lua_download", iFetcherListener);
    }

    public void k(IFetcherListener iFetcherListener) {
        q(Collections.singletonList("com.xunmeng.effect.renderengine.imgenhance.res"), "effect_image_enhance_download", iFetcherListener);
    }

    public String l() {
        if (!n("com.xunmeng.effect.renderengine.imgenhance.res")) {
            return com.pushsdk.a.d;
        }
        String t = t("com.xunmeng.effect.renderengine.imgenhance.res");
        o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
        String str = f14387a;
        LOG.e(str, "getImageEnhanceComponentDir call with: componentDir = " + t);
        return t;
    }

    public boolean n(String str) {
        Boolean bool = (Boolean) l.h(this.o, str);
        if (bool != null && p.g(bool)) {
            return true;
        }
        String c = com.xunmeng.effect_core_api.foundation.d.a().VITA().c(str);
        String t = t(str);
        if (h.a(str + c)) {
            l.I(this.o, str, true);
            return true;
        } else if (TextUtils.isEmpty(t)) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().j(f14387a, "checkComponentFilesLegal call with: componentDir is null");
            return false;
        } else {
            o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
            String str2 = f14387a;
            LOG.e(str2, "checkComponentFilesLegal call with: componentDir = " + t);
            try {
                String[] e = com.xunmeng.effect_core_api.foundation.d.a().VITA().e(str);
                if (e == null) {
                    com.xunmeng.effect_core_api.foundation.d.a().LOG().j(str2, "checkComponentFilesLegal call with: componentFiles is null");
                    return false;
                }
                for (String str3 : e) {
                    if (!TextUtils.isEmpty(str3)) {
                        if (!com.xunmeng.pinduoduo.effect.e_component.utils.d.a(t + File.separator + str3)) {
                            com.xunmeng.effect_core_api.foundation.d.a().LOG().j(f14387a, "checkComponentFilesLegal call with: illegal file = " + str3);
                            return false;
                        }
                    }
                }
                h.b(str + c, true);
                this.o.put(str, true);
                return true;
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.effect.e_component.c.a.e().g(th);
                return false;
            }
        }
    }

    private void q(List<String> list, String str, IFetcherListener iFetcherListener) {
        com.xunmeng.effect_core_api.foundation.d.a().VITA().i(list, str, new a(iFetcherListener), true);
    }

    private boolean s(String str, String str2) {
        int i;
        int i2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        String[] k = l.k(str2, "\\.");
        String[] k2 = l.k(str, "\\.");
        int max = Math.max(l.m(str2), l.m(str));
        for (int i3 = 0; i3 < max; i3++) {
            if (i3 < k.length) {
                i = com.xunmeng.pinduoduo.aop_defensor.h.c(k[i3]);
            } else {
                i = 0;
            }
            if (i3 < k2.length) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.h.c(k2[i3]);
            } else {
                i2 = 0;
            }
            if (i != i2) {
                if (i2 <= i) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    private String t(String str) {
        Set<String> a2 = com.xunmeng.effect_core_api.foundation.d.a().VITA().a();
        if (a2 != null && a2.contains(str)) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.effect_core_api.foundation.d.a().VITA().d(str);
    }

    public void e(final List<g> list, final boolean z, final b bVar) {
        com.xunmeng.effect_core_api.foundation.d.a().THREAD_V2().f(SubThreadBiz.EffectDownload.getName(), new Runnable() { // from class: com.xunmeng.pinduoduo.effect.e_component.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                int i;
                o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                String str = c.f14387a;
                LOG.e(str, "resourceList " + list);
                CountDownLatch countDownLatch = new CountDownLatch(l.u(list));
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    g gVar = (g) V.next();
                    if (TextUtils.equals(gVar.f14396a, "component")) {
                        c.this.h(countDownLatch, concurrentHashMap, gVar, z);
                    } else if (TextUtils.equals(gVar.f14396a, "so")) {
                        c.this.i(countDownLatch, concurrentHashMap, gVar, z);
                    } else if (TextUtils.equals(gVar.f14396a, "scripX")) {
                        c.this.g(countDownLatch, concurrentHashMap);
                    } else {
                        m EXCEPTION = com.xunmeng.effect_core_api.foundation.d.a().EXCEPTION();
                        EXCEPTION.a(new IllegalArgumentException("type is wrong:" + gVar.f14396a));
                    }
                }
                boolean z2 = false;
                try {
                    z2 = countDownLatch.await(c.b, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    o LOG2 = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                    String str2 = c.f14387a;
                    LOG2.e(str2, "interrupted " + e.getLocalizedMessage());
                }
                if (concurrentHashMap.isEmpty() && z2) {
                    i = 10000;
                } else if (!z2 && concurrentHashMap.isEmpty()) {
                    i = 10001;
                } else {
                    i = 10002;
                }
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.onResult(i, concurrentHashMap);
                }
            }
        });
    }

    public int f(String str, List<g> list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet = new HashSet();
        Iterator V = l.V(list);
        while (true) {
            boolean z = true;
            if (V.hasNext()) {
                g gVar = (g) V.next();
                hashSet.add(gVar.b);
                com.xunmeng.effect_core_api.foundation.d.a().LOG().e(f14387a, "isBaseResourceFileReady resource: " + gVar);
                if (TextUtils.equals(gVar.f14396a, "component")) {
                    boolean z2 = !com.xunmeng.effect_core_api.foundation.d.a().VITA().f(gVar.b);
                    if (!s(com.xunmeng.effect_core_api.foundation.d.a().VITA().c(gVar.b), gVar.c) && !TextUtils.equals(com.xunmeng.effect_core_api.foundation.d.a().VITA().c(gVar.b), gVar.c)) {
                        z = false;
                    }
                    if (z2 || !z) {
                        return 10003;
                    }
                } else if (TextUtils.equals(gVar.f14396a, "so")) {
                    if (!d.b().c(com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().a(), gVar.b)) {
                        return 10004;
                    }
                } else if (TextUtils.equals(gVar.f14396a, "scripX")) {
                    if (!this.c.e()) {
                        return 10005;
                    }
                } else {
                    com.xunmeng.effect_core_api.foundation.d.a().EXCEPTION().a(new IllegalArgumentException("type is wrong:" + gVar.f14396a));
                }
            } else {
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (!this.p) {
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    HashMap hashMap3 = new HashMap();
                    l.K(hashMap2, "eType", "resourceReady");
                    l.K(hashMap, Consts.DURATION, Float.valueOf((float) (elapsedRealtime2 - elapsedRealtime)));
                    l.K(hashMap3, "resourceList", hashSet.toString());
                    com.xunmeng.effect_core_api.foundation.d.a().PMM().b(91380, hashMap2, hashMap3, hashMap, new HashMap());
                    this.p = true;
                    return 10000;
                }
                return 10000;
            }
        }
    }

    public void h(final CountDownLatch countDownLatch, final Map<String, String> map, g gVar, boolean z) {
        com.xunmeng.effect_core_api.foundation.d.a().VITA().j(Collections.singletonList(gVar.b), new IFetcherListener() { // from class: com.xunmeng.pinduoduo.effect.e_component.b.c.3
            @Override // com.xunmeng.pinduoduo.effect.foundation.IFetcherListener
            public void onFetchEnd(String str, IFetcherListener.UpdateResult updateResult, String str2) {
                o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                String str3 = c.f14387a;
                LOG.e(str3, "downloadComponent:" + str + ":" + updateResult + ";" + str2);
                countDownLatch.countDown();
                if (updateResult == IFetcherListener.UpdateResult.FAIL) {
                    l.I(map, str, String.valueOf(str2));
                }
            }
        }, z);
    }

    public String m() {
        if (com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().f()) {
            File file = new File(com.xunmeng.effect_core_api.foundation.d.a().STORAGE().a(), "commonLuaRes_debug");
            if (l.G(file) && l.G(new File(file, "main.js"))) {
                return file.getAbsolutePath();
            }
        }
        CompFetchMonitor.CompsFetchType d = CompFetchMonitor.d("commonLuaRes_times");
        boolean n = n("com.xunmeng.pinduoduo.effect.commonLuaRes");
        if (d != null && n) {
            CompFetchMonitor.a(d, CompFetchMonitor.CompsFetchResult.COMPS_FETCH_SUCCESS, CompFetchMonitor.ComponentType.COMPS_ORIGIN, "com.xunmeng.pinduoduo.effect.commonLuaRes");
        } else if (d != null) {
            CompFetchMonitor.a(d, CompFetchMonitor.CompsFetchResult.COMPS_FETCH_SUCCESS, CompFetchMonitor.ComponentType.COMPS_LOCAL, "com.xunmeng.pinduoduo.effect.commonLuaRes");
        }
        if (!n) {
            return com.pushsdk.a.d;
        }
        String str = t("com.xunmeng.pinduoduo.effect.commonLuaRes") + "/effectLuaRes/commonLuaRes";
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(f14387a, "componentDir = " + str);
        return str;
    }
}
