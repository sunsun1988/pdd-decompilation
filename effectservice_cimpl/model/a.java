package com.xunmeng.pinduoduo.effectservice_cimpl.model;

import android.os.Looper;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.effectservice.d.b;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectData;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectTabData;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectTabResult;
import com.xunmeng.pinduoduo.effectservice_cimpl.b.h;
import com.xunmeng.pinduoduo.effectservice_cimpl.b.i;
import com.xunmeng.pinduoduo.effectservice_cimpl.d.g;
import com.xunmeng.pinduoduo.effectservice_cimpl.entity.EffectServiceId;
import com.xunmeng.pinduoduo.effectservice_cimpl.entity.WhiteListResponseResult;
import com.xunmeng.pinduoduo.effectservice_cimpl.model.a;
import com.xunmeng.pinduoduo.effectservice_cimpl.reporter.EffectFilterLoadStage;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f14587a = g.a("DefaultEffectServiceModelService");
    static final /* synthetic */ boolean d = true;
    private final boolean A;
    private final boolean B;
    private final List<com.xunmeng.pinduoduo.effectservice_cimpl.model.a.c> C;
    private EffectServiceId D;
    public final boolean b;
    public final int c;
    private final boolean z;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.effectservice_cimpl.model.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    private static abstract class AbstractC0618a<Data> implements com.xunmeng.pinduoduo.effectservice.c.a<String> {

        /* renamed from: a  reason: collision with root package name */
        private boolean f14599a;
        public final int j;

        public AbstractC0618a() {
            this(-1);
        }

        /* renamed from: f */
        public abstract void n(int i, String str);

        /* renamed from: g */
        public abstract void o(int i, Data data);

        public void l(final int i, final Data data) {
            if (this.f14599a) {
                External.instance.scheduler().executeInUI(new Runnable(this, i, data) { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.d

                    /* renamed from: a  reason: collision with root package name */
                    private final a.AbstractC0618a f14607a;
                    private final int b;
                    private final Object c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f14607a.o(this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14607a = this;
                        this.b = i;
                        this.c = data;
                    }
                }, "DefaultEffectServiceModelService#onResponseSuccess");
            } else {
                o(i, data);
            }
        }

        public void m(final int i, final String str) {
            if (this.f14599a) {
                External.instance.scheduler().executeInUI(new Runnable(this, i, str) { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.e

                    /* renamed from: a  reason: collision with root package name */
                    private final a.AbstractC0618a f14608a;
                    private final int b;
                    private final String c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f14608a.n(this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14608a = this;
                        this.b = i;
                        this.c = str;
                    }
                }, "DefaultEffectServiceModelService#onResponseError");
            } else {
                n(i, str);
            }
        }

        public AbstractC0618a(int i) {
            this.j = i;
        }

        @Override // com.xunmeng.pinduoduo.effectservice.c.a
        @Deprecated
        /* renamed from: k */
        public final void onResponseSuccess(final int i, final String str) {
            boolean z;
            if (Looper.getMainLooper() == Looper.myLooper()) {
                z = a.d;
            } else {
                z = false;
            }
            this.f14599a = z;
            Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.a.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    ELogger logger = External.instance.logger();
                    String str2 = a.f14587a;
                    logger.i(str2, "onResponseSuccess() called with: code = [" + i + "], s = [" + str + "]");
                    Class cls = (Class) ((ParameterizedType) AbstractC0618a.this.getClass().getGenericSuperclass()).getActualTypeArguments()[0];
                    Object fromJson = External.instance.jsonUtil().fromJson(str, cls);
                    if (AbstractC0618a.this.j != -1) {
                        if (fromJson != null) {
                            i.b().d().cacheBizTypeEffectList(AbstractC0618a.this.j, str);
                            ELogger logger2 = External.instance.logger();
                            String str3 = a.f14587a;
                            logger2.i(str3, "bizType: " + AbstractC0618a.this.j + " cache effect list to local success");
                        } else if (i.b().d().getBizTypeCachedEffectList(AbstractC0618a.this.j) != null) {
                            fromJson = External.instance.jsonUtil().fromJson(str, cls);
                        }
                    }
                    if (fromJson != null) {
                        AbstractC0618a.this.l(i, fromJson);
                    } else {
                        AbstractC0618a.this.m(-1, "result Data is null");
                    }
                }
            };
            if (this.f14599a) {
                External.instance.scheduler().executeInIo(runnable, "DefaultEffectServiceModelService#onResponseSuccess");
            } else {
                runnable.run();
            }
        }

        @Override // com.xunmeng.pinduoduo.effectservice.c.a
        @Deprecated
        public final void onResponseError(final int i, final String str) {
            boolean z;
            if (Looper.getMainLooper() == Looper.myLooper()) {
                z = a.d;
            } else {
                z = false;
            }
            this.f14599a = z;
            Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.a.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    ELogger logger = External.instance.logger();
                    String str2 = a.f14587a;
                    logger.i(str2, "onResponseError() called with: errorCode = [" + i + "], errorMsg = [" + str + "]，bizType:" + AbstractC0618a.this.j);
                    if (AbstractC0618a.this.j != -1) {
                        String bizTypeCachedEffectList = i.b().d().getBizTypeCachedEffectList(AbstractC0618a.this.j);
                        ELogger logger2 = External.instance.logger();
                        String str3 = a.f14587a;
                        logger2.i(str3, "onResponseError local:" + bizTypeCachedEffectList);
                        if (TextUtils.isEmpty(bizTypeCachedEffectList)) {
                            AbstractC0618a.this.m(i, str);
                            return;
                        }
                        Object fromJson = External.instance.jsonUtil().fromJson(bizTypeCachedEffectList, (Class) ((ParameterizedType) AbstractC0618a.this.getClass().getGenericSuperclass()).getActualTypeArguments()[0]);
                        if (fromJson != null) {
                            AbstractC0618a.this.l(CommandConfig.VIDEO_DUMP, fromJson);
                            return;
                        } else {
                            AbstractC0618a.this.m(-1, "result Data is null");
                            return;
                        }
                    }
                    AbstractC0618a.this.m(i, str);
                }
            };
            if (this.f14599a) {
                External.instance.scheduler().executeInIo(runnable, "DefaultEffectServiceModelService#onResponseError");
            } else {
                runnable.run();
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class c {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14602a = new a();
    }

    public synchronized long s() {
        return i.b().d().get240WhiteListTestId();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b extends JSONObject {
        @Override // org.json.JSONObject
        public JSONObject put(String str, Object obj) {
            try {
                return super.put(str, obj);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }

        b() {
        }
    }

    private static int F(int i) {
        if (i != 16) {
            if (i != 21) {
                return 0;
            }
            return 2;
        }
        return 1;
    }

    private long H() {
        EffectServiceId effectServiceId = this.D;
        if (effectServiceId == null) {
            String configuration = External.instance.configuration().getConfiguration("effect_service.change_face_ab_id", null);
            if (!TextUtils.isEmpty(configuration)) {
                EffectServiceId effectServiceId2 = (EffectServiceId) External.instance.jsonUtil().fromJson(configuration, EffectServiceId.class);
                this.D = effectServiceId2;
                if (effectServiceId2 != null) {
                    ELogger logger = External.instance.logger();
                    String str = f14587a;
                    logger.i(str, "getChangeFaceAbBizId json result: " + configuration);
                    return this.D.biz_id;
                }
            }
            return i.b().d().getChangeFaceAuthAbBizId();
        }
        return effectServiceId.biz_id;
    }

    public void f(com.xunmeng.pinduoduo.effectservice.d.b bVar) {
        int i;
        b bVar2 = new b();
        final int b2 = bVar.b();
        bVar2.put("tab_id", String.valueOf(bVar.d()));
        bVar2.put("biz_type", String.valueOf(b2));
        bVar2.put("page_size", String.valueOf(bVar.i()));
        bVar2.put("sdk_version", String.valueOf(bVar.c()));
        if (!TextUtils.isEmpty(bVar.f())) {
            bVar2.put("bubble_tab_id", bVar.f());
        }
        if (!TextUtils.isEmpty(bVar.g())) {
            bVar2.put("bubble_material_id", bVar.g());
        }
        if (bVar.a() > 0) {
            bVar2.put("effect_fetch_scene", String.valueOf(bVar.a()));
        }
        ELogger logger = External.instance.logger();
        String str = f14587a;
        logger.i(str, "loadEffectTabList params:" + bVar2.toString());
        final com.xunmeng.pinduoduo.effectservice_cimpl.reporter.a d2 = new com.xunmeng.pinduoduo.effectservice_cimpl.reporter.a().e((Map) new Gson().fromJson(bVar2.toString(), new TypeToken<Map<String, String>>() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a_1$1
        }.getType())).d("level", String.valueOf(com.xunmeng.pinduoduo.effectservice_cimpl.b.c.a().b(1L)));
        com.xunmeng.pinduoduo.effectservice_cimpl.d.f a2 = com.xunmeng.pinduoduo.effectservice_cimpl.d.f.a();
        a2.b(86400000L, "report_request_init" + b2, new Runnable(b2) { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.b

            /* renamed from: a  reason: collision with root package name */
            private final int f14605a;

            @Override // java.lang.Runnable
            public void run() {
                new com.xunmeng.pinduoduo.effectservice_cimpl.reporter.a().d("biz_type", String.valueOf(this.f14605a)).d("level", String.valueOf(com.xunmeng.pinduoduo.effectservice_cimpl.b.c.a().b(1L))).d("status", "request").h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14605a = b2;
            }
        });
        if (b2 == 3) {
            com.xunmeng.pinduoduo.effect.e_component.f.a aVar = com.xunmeng.pinduoduo.effect.e_component.f.a.f14405a;
            com.xunmeng.pinduoduo.effect.e_component.f.e eVar = new com.xunmeng.pinduoduo.effect.e_component.f.e();
            aVar.d(eVar.i("loadEffectTabList" + b2).j(d));
        }
        final com.xunmeng.pinduoduo.effectservice.c.a<VideoEffectTabResult> j = bVar.j();
        com.xunmeng.pinduoduo.effectservice.c.b d3 = i.b().d();
        String bVar3 = bVar2.toString();
        String a3 = h.a();
        boolean J = J();
        long h = bVar.h();
        if (bVar.e()) {
            i = b2;
        } else {
            i = -1;
        }
        d3.requestServerData(bVar3, a3, J, h, new AbstractC0618a<VideoEffectTabResult>(i) { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.9
            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            /* renamed from: e */
            public void g(int i2, VideoEffectTabResult videoEffectTabResult) {
                ELogger logger2 = External.instance.logger();
                String str2 = a.f14587a;
                logger2.i(str2, "onResponseSuc() code = " + i2);
                if (videoEffectTabResult.getResult() != null) {
                    if (b2 == 1) {
                        d2.f("material_count", Float.valueOf(l.u(videoEffectTabResult.getResult()))).g();
                    } else if (l.u(videoEffectTabResult.getResult()) > 0) {
                        d2.f("material_count", Float.valueOf(l.u(((VideoEffectTabData) l.y(videoEffectTabResult.getResult(), 0)).getMaterials()))).g();
                    }
                }
                a.this.l(videoEffectTabResult, b2);
                j.onResponseSuccess(i2, videoEffectTabResult);
            }

            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            public void f(int i2, String str2) {
                d2.d(Consts.ERRPR_CODE, String.valueOf(i2)).g();
                ELogger logger2 = External.instance.logger();
                String str3 = a.f14587a;
                logger2.i(str3, "onResponseErr() code = " + i2 + ", errorMsg = " + str2);
                j.onResponseError(i2, str2);
            }
        });
    }

    public void g(int i, int i2, long j, boolean z, String str, String str2, long j2, com.xunmeng.pinduoduo.effectservice.c.a<VideoEffectTabResult> aVar) {
        ELogger logger = External.instance.logger();
        String str3 = f14587a;
        logger.i(str3, "loadEffectTabList() tabListParams called with: bizType = [" + i + "], version = [" + i2 + "], tabId = [" + j + "], useCache = [" + z + "], bubbleTabId = [" + str + "], bubbleMaterialId = [" + str2 + "], requestTimeout = [" + j2 + "], callback = [" + aVar + "]");
        f(new b.a().c(i).e(i2).g(j).k(z).m(str).o(str2).q(j2).t(aVar).u());
    }

    public void h(final long j, int i, int i2, final int i3, final com.xunmeng.pinduoduo.effectservice.c.a<com.xunmeng.pinduoduo.effectservice.entity.c> aVar) {
        final HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "sdk_version", String.valueOf(i));
        l.K(hashMap, "page_size", String.valueOf(i3));
        l.K(hashMap, "offset", String.valueOf(i2));
        l.K(hashMap, "tab_id", String.valueOf(j));
        l.K(hashMap, "biz_type", String.valueOf(-1));
        l.K(hashMap, "filter_tab_id", String.valueOf(j));
        final com.xunmeng.pinduoduo.effectservice_cimpl.reporter.a d2 = new com.xunmeng.pinduoduo.effectservice_cimpl.reporter.a().e(hashMap).d("level", String.valueOf(com.xunmeng.pinduoduo.effectservice_cimpl.b.c.a().b(1L)));
        ELogger logger = External.instance.logger();
        String str = f14587a;
        logger.i(str, "loadEffectsList(), params:" + hashMap);
        i.b().d().requestServerData(hashMap, h.a(), J(), new AbstractC0618a<VideoEffectTabResult>() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.11
            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            public void f(int i4, String str2) {
                d2.d(Consts.ERRPR_CODE, String.valueOf(i4)).g();
                ELogger logger2 = External.instance.logger();
                String str3 = a.f14587a;
                logger2.i(str3, "onResponseErr() code = " + i4 + ", errorMsg = " + str2);
                aVar.onResponseError(i4, str2);
            }

            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            /* renamed from: i */
            public void g(int i4, VideoEffectTabResult videoEffectTabResult) {
                if (videoEffectTabResult != null) {
                    com.xunmeng.pinduoduo.effectservice.entity.c cVar = new com.xunmeng.pinduoduo.effectservice.entity.c();
                    com.xunmeng.pinduoduo.effectservice.entity.d dVar = new com.xunmeng.pinduoduo.effectservice.entity.d();
                    if (a.this.b) {
                        a.this.l(videoEffectTabResult, -1);
                    }
                    Iterator V = l.V(videoEffectTabResult.getResult());
                    while (V.hasNext()) {
                        VideoEffectTabData videoEffectTabData = (VideoEffectTabData) V.next();
                        if (videoEffectTabData != null && videoEffectTabData.tabId == j) {
                            dVar.c(videoEffectTabData.hasMore);
                            dVar.b(videoEffectTabData.materials);
                            d2.f("material_count", Float.valueOf(l.u(dVar.a()))).g();
                            cVar.c(i4);
                            cVar.b(dVar);
                            a.this.i(dVar, i3, hashMap);
                            aVar.onResponseSuccess(i4, cVar);
                            return;
                        }
                    }
                }
                f(i4, "no data");
            }
        });
    }

    public void i(com.xunmeng.pinduoduo.effectservice.entity.d dVar, int i, HashMap<String, String> hashMap) {
        try {
            if (this.B) {
                ELogger logger = External.instance.logger();
                String str = f14587a;
                logger.d(str, "checkDataValidation() called with: pageSize = [" + i + "], param = [" + hashMap + "]");
                List<VideoEffectData> a2 = dVar.a();
                if (a2 != null) {
                    if (a2.size() < i) {
                        ELogger logger2 = External.instance.logger();
                        logger2.d(str, "checkDataValidation() data less called with: datas.size() = [" + a2.size() + "], pageSize = [" + i + "]");
                    }
                    HashMap hashMap2 = new HashMap();
                    for (VideoEffectData videoEffectData : a2) {
                        int id = videoEffectData.getId();
                        if (((Integer) l.h(hashMap2, Integer.valueOf(id))) == null) {
                            hashMap2.put(Integer.valueOf(id), 1);
                        } else {
                            ELogger logger3 = External.instance.logger();
                            String str2 = f14587a;
                            logger3.d(str2, "checkDataValidation() repeat data called with: id = [" + id + "], name = [" + videoEffectData.getTitle() + "]");
                        }
                    }
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void j(long j, long j2, int i, final com.xunmeng.pinduoduo.effectservice.c.a<com.xunmeng.pinduoduo.effectservice.entity.c> aVar, final EffectFilterLoadStage effectFilterLoadStage) {
        b bVar = new b();
        bVar.put("sdk_version", String.valueOf(i));
        bVar.put("tab_id", String.valueOf(j));
        bVar.put("material_id", String.valueOf(j2));
        final com.xunmeng.pinduoduo.effectservice_cimpl.reporter.a d2 = new com.xunmeng.pinduoduo.effectservice_cimpl.reporter.a().e((Map) new Gson().fromJson(bVar.toString(), new TypeToken<Map<String, String>>() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a_1$9
        }.getType())).d("level", String.valueOf(com.xunmeng.pinduoduo.effectservice_cimpl.b.c.a().b(1L)));
        i.b().d().requestServerData(bVar.toString(), h.b(), J(), 0L, new AbstractC0618a<com.xunmeng.pinduoduo.effectservice.entity.c>() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.1
            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            /* renamed from: e */
            public void g(int i2, com.xunmeng.pinduoduo.effectservice.entity.c cVar) {
                com.xunmeng.pinduoduo.effectservice.entity.d a2;
                External.instance.logger().i(a.f14587a, "onResponseSuc code: %s , result:%s", Integer.valueOf(i2), External.instance.jsonUtil().toJson(cVar));
                a.this.k(cVar);
                if (cVar != null) {
                    i2 = (int) cVar.d();
                }
                if (cVar != null && (a2 = cVar.a()) != null) {
                    d2.f("material_count", Float.valueOf(l.u(a2.a()))).g();
                }
                EffectFilterLoadStage effectFilterLoadStage2 = effectFilterLoadStage;
                if (effectFilterLoadStage2 != null && effectFilterLoadStage2.fetchOnly) {
                    effectFilterLoadStage.fetchResultTime = System.currentTimeMillis();
                    effectFilterLoadStage.net_error_code = i2;
                    effectFilterLoadStage.status = "SUCCESS";
                    effectFilterLoadStage.reportStage();
                }
                aVar.onResponseSuccess(i2, cVar);
            }

            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            public void f(int i2, String str) {
                d2.d(Consts.ERRPR_CODE, String.valueOf(i2)).g();
                ELogger logger = External.instance.logger();
                String str2 = a.f14587a;
                logger.i(str2, "onResponseErr() code = " + i2 + ", errorMsg = " + str);
                EffectFilterLoadStage effectFilterLoadStage2 = effectFilterLoadStage;
                if (effectFilterLoadStage2 != null && effectFilterLoadStage2.fetchOnly) {
                    effectFilterLoadStage.fetchResultTime = System.currentTimeMillis();
                    effectFilterLoadStage.net_error_code = i2;
                    effectFilterLoadStage.status = "FAIL";
                    effectFilterLoadStage.error_code = EffectFilterLoadStage.ERROR.FETCH_FAILED.errorCode;
                    effectFilterLoadStage.error_message = EffectFilterLoadStage.ERROR.FETCH_FAILED.errorMsg;
                    effectFilterLoadStage.reportStage();
                }
                aVar.onResponseError(i2, str);
            }
        });
    }

    public void k(com.xunmeng.pinduoduo.effectservice.entity.c cVar) {
        if (cVar != null && cVar.a() != null) {
            G(cVar.a().a(), null, -1);
            External.instance.logger().e(f14587a, "addLocalResourcePath new logic ! ");
        }
    }

    public void l(VideoEffectTabResult videoEffectTabResult, int i) {
        if (videoEffectTabResult != null) {
            Iterator V = l.V(videoEffectTabResult.getResult());
            while (V.hasNext()) {
                VideoEffectTabData videoEffectTabData = (VideoEffectTabData) V.next();
                if (videoEffectTabData != null) {
                    E(videoEffectTabData.materials, i);
                    G(videoEffectTabData.materials, videoEffectTabData, i);
                }
            }
        }
    }

    public void p(String str, final String str2, final com.xunmeng.pinduoduo.effectservice.c.d dVar) {
        final HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "biz_id", str);
        l.K(hashMap, "test_id", str2);
        ELogger logger = External.instance.logger();
        String str3 = f14587a;
        logger.i(str3, "fetchDeviceLevel start " + hashMap);
        final Long l = (Long) com.xunmeng.pinduoduo.effect.e_component.c.a.h(new Callable(str2) { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.c

            /* renamed from: a  reason: collision with root package name */
            private final String f14606a;

            @Override // java.util.concurrent.Callable
            public Object call() {
                Long valueOf;
                valueOf = Long.valueOf(Long.parseLong(this.f14606a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14606a = str2;
            }
        }, str3);
        i.b().d().requestServerData(hashMap, h.c(), J(), new AbstractC0618a<WhiteListResponseResult>() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.7
            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            /* renamed from: e */
            public void g(int i, WhiteListResponseResult whiteListResponseResult) {
                long c2;
                Long l2 = l;
                if (l2 == null) {
                    c2 = 0;
                } else {
                    c2 = p.c(l2);
                }
                String v = a.this.v(c2, whiteListResponseResult);
                ELogger logger2 = External.instance.logger();
                String str4 = a.f14587a;
                logger2.i(str4, "fetchDeviceLevel result = " + new Gson().toJson(whiteListResponseResult) + ",errorMsg = " + v);
                if (c2 == a.this.t()) {
                    if (TextUtils.isEmpty(v)) {
                        ELogger logger3 = External.instance.logger();
                        String str5 = a.f14587a;
                        logger3.i(str5, "fetchDeviceLevel " + hashMap + ": HitFail");
                        com.xunmeng.pinduoduo.effectservice.c.d dVar2 = dVar;
                        if (dVar2 != null) {
                            dVar2.onHitFail();
                            return;
                        }
                        return;
                    }
                    ELogger logger4 = External.instance.logger();
                    String str6 = a.f14587a;
                    logger4.i(str6, "fetchDeviceLevel " + hashMap + ": HitSuccess");
                    com.xunmeng.pinduoduo.effectservice.c.d dVar3 = dVar;
                    if (dVar3 != null) {
                        dVar3.onHitSuccess();
                    }
                } else if (TextUtils.isEmpty(v)) {
                    ELogger logger5 = External.instance.logger();
                    String str7 = a.f14587a;
                    logger5.i(str7, "fetchDeviceLevel " + hashMap + ": HitSuccess");
                    com.xunmeng.pinduoduo.effectservice.c.d dVar4 = dVar;
                    if (dVar4 != null) {
                        dVar4.onHitSuccess();
                    }
                } else {
                    ELogger logger6 = External.instance.logger();
                    String str8 = a.f14587a;
                    logger6.i(str8, "fetchDeviceLevel " + hashMap + ": HitFail");
                    com.xunmeng.pinduoduo.effectservice.c.d dVar5 = dVar;
                    if (dVar5 != null) {
                        dVar5.onHitFail();
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            public void f(int i, String str4) {
                ELogger logger2 = External.instance.logger();
                String str5 = a.f14587a;
                logger2.e(str5, "fetchDeviceLevel onResponseErr " + hashMap + ", errorCode = [" + i + "], errorMsg = [" + str4 + "]");
                com.xunmeng.pinduoduo.effectservice.c.d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.onHitFail();
                }
            }
        });
    }

    public int q(String str, String str2) throws InterruptedException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        p(str, str2, new com.xunmeng.pinduoduo.effectservice.c.d() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.8
            @Override // com.xunmeng.pinduoduo.effectservice.c.d
            public void onHitFail() {
                atomicInteger.set(2);
                countDownLatch.countDown();
            }

            @Override // com.xunmeng.pinduoduo.effectservice.c.d
            public void onHitSuccess() {
                atomicInteger.set(1);
                countDownLatch.countDown();
            }
        });
        countDownLatch.await(VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT, TimeUnit.MILLISECONDS);
        return atomicInteger.get();
    }

    public long u() {
        EffectServiceId effectServiceId = this.D;
        if (effectServiceId == null) {
            String configuration = External.instance.configuration().getConfiguration("effect_service.change_face_ab_id", null);
            if (!TextUtils.isEmpty(configuration)) {
                EffectServiceId effectServiceId2 = (EffectServiceId) External.instance.jsonUtil().fromJson(configuration, EffectServiceId.class);
                this.D = effectServiceId2;
                if (effectServiceId2 != null) {
                    ELogger logger = External.instance.logger();
                    String str = f14587a;
                    logger.i(str, "getChangeFaceAbTestId json result: " + configuration);
                    return this.D.test_id;
                }
            }
            return i.b().d().getChangeFaceAuthAbTestId();
        }
        return effectServiceId.test_id;
    }

    public String v(long j, com.xunmeng.pinduoduo.effectservice_cimpl.entity.b<com.xunmeng.pinduoduo.effectservice_cimpl.entity.c> bVar) {
        if (bVar == null) {
            return "checkWhiteList fail response is null";
        }
        if (!bVar.success) {
            return "checkWhiteList fail errorCode:" + bVar.errorCode;
        } else if (bVar.result == null) {
            return "checkWhiteList fail response result is null";
        } else {
            if (!bVar.result.f14586a) {
                return "checkWhiteList fail response result hit is false";
            }
            if (bVar.result.c != null && !bVar.result.c.isEmpty()) {
                if (bVar.result.c.contains(Long.valueOf(j))) {
                    return null;
                }
                return "checkWhiteList fail not in whiteList testId:" + j;
            }
            return "checkWhiteList fail response result hit_exp_id_list is null";
        }
    }

    public List<String> w() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.valueOf(3));
        String a2 = com.xunmeng.effect_core_api.foundation.d.a().CONFIGURATION().a("effect_reporter.report_biztype_list", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(a2)) {
            if (!d && a2 == null) {
                throw new AssertionError();
            }
            arrayList.addAll(Arrays.asList(l.k(a2, ",")));
        }
        return arrayList;
    }

    private a() {
        this.b = External.instance.ab().isFlowControl("ab_open_remove_data_6370", d);
        this.z = External.instance.ab().isFlowControl("ab_effect_enable_device_level_65200", d);
        this.A = External.instance.ab().isFlowControl("ab_effect_enable_magic_tab_hardcode_66400", d);
        this.B = External.instance.ab().isFlowControl("ab_effect_is_open_check_tab_data_67000", d);
        ArrayList arrayList = new ArrayList();
        this.C = arrayList;
        this.c = I();
        if (!com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_3d_resource_component_66100", d)) {
            arrayList.add(new com.xunmeng.pinduoduo.effectservice_cimpl.model.a.b());
        }
        arrayList.add(new com.xunmeng.pinduoduo.effectservice_cimpl.model.a.a());
    }

    private void E(final List<VideoEffectData> list, final int i) {
        com.xunmeng.pinduoduo.effectservice_cimpl.d.f a2 = com.xunmeng.pinduoduo.effectservice_cimpl.d.f.a();
        a2.b(86400000L, "report_materials" + i, new Runnable() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14589a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f14589a, false, 21776).f1422a) {
                    return;
                }
                List<String> w = a.this.w();
                if (!w.contains(String.valueOf(i))) {
                    ELogger logger = External.instance.logger();
                    String str = a.f14587a;
                    logger.i(str, "biz list = " + w + ",bizTYpe:" + i);
                    return;
                }
                ArrayList arrayList = new ArrayList(list);
                int min = Math.min(a.this.c, l.v(arrayList));
                for (int i2 = 0; i2 < min; i2++) {
                    VideoEffectData videoEffectData = (VideoEffectData) l.z(arrayList, i2);
                    if (videoEffectData != null) {
                        new com.xunmeng.pinduoduo.effectservice_cimpl.reporter.a().d("biz_type", String.valueOf(i)).d("material_name", videoEffectData.getTitle()).d("e_sticker_name", videoEffectData.getFileFolder()).d("level", String.valueOf(com.xunmeng.pinduoduo.effectservice_cimpl.b.c.a().b(1L))).d("status", "success").h();
                    }
                }
            }
        });
    }

    private void G(List<VideoEffectData> list, VideoEffectTabData videoEffectTabData, int i) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            VideoEffectData videoEffectData = (VideoEffectData) V.next();
            if (videoEffectData != null) {
                if (videoEffectTabData != null) {
                    if (this.A) {
                        if (videoEffectTabData.tabId != -99) {
                            videoEffectData.setTabId(videoEffectTabData.tabId);
                        }
                    } else {
                        videoEffectData.setTabId(videoEffectTabData.tabId);
                    }
                }
                if (i != -1) {
                    videoEffectData.setEffectMaterialType(F(i));
                }
                videoEffectData.setLocalResourcePath(com.xunmeng.pinduoduo.effectservice_cimpl.b.f.r.p(videoEffectData.getResourceUrl()));
                Iterator V2 = l.V(this.C);
                while (true) {
                    if (V2.hasNext()) {
                        com.xunmeng.pinduoduo.effectservice_cimpl.model.a.c cVar = (com.xunmeng.pinduoduo.effectservice_cimpl.model.a.c) V2.next();
                        if (cVar.a() && cVar.b(videoEffectData)) {
                            V.remove();
                            ELogger logger = External.instance.logger();
                            String str = f14587a;
                            logger.e(str, "checkDataValidation() remove title = " + videoEffectData.getTitle());
                            break;
                        }
                    }
                }
            }
        }
    }

    private int I() {
        String a2 = com.xunmeng.effect_core_api.foundation.d.a().CONFIGURATION().a("effect_reporter.material_name_max_report_count", null);
        if (a2 != null) {
            try {
                return Integer.parseInt(l.l(a2));
            } catch (NumberFormatException e) {
                com.xunmeng.pinduoduo.effect.e_component.c.a.e().g(e);
            }
        }
        return 20;
    }

    private boolean J() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return d;
        }
        return false;
    }

    public void m(int i, final com.xunmeng.pinduoduo.effectservice.c.d dVar) {
        String valueOf = String.valueOf(i.b().d().get240WhiteListBizId());
        String valueOf2 = String.valueOf(s());
        if (this.z) {
            p(valueOf, valueOf2, dVar);
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "biz_id", valueOf);
        l.K(hashMap, "test_id", valueOf2);
        i.b().d().requestServerData(hashMap, h.c(), J(), new AbstractC0618a<WhiteListResponseResult>() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.2
            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            /* renamed from: c */
            public void g(int i2, WhiteListResponseResult whiteListResponseResult) {
                ELogger logger = External.instance.logger();
                String str = a.f14587a;
                logger.i(str, "onResponseSuc() called with: code = [" + i2 + "], whiteListResponseResult = [" + whiteListResponseResult + "]");
                if (dVar != null) {
                    a aVar = a.this;
                    if (TextUtils.isEmpty(aVar.v(aVar.s(), whiteListResponseResult))) {
                        dVar.onHitSuccess();
                    } else {
                        dVar.onHitFail();
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            public void f(int i2, String str) {
                ELogger logger = External.instance.logger();
                String str2 = a.f14587a;
                logger.i(str2, "onResponseErr() called with: errorCode = [" + i2 + "], errorMsg = [" + str + "]");
                com.xunmeng.pinduoduo.effectservice.c.d dVar2 = dVar;
                if (dVar2 != null) {
                    dVar2.onHitFail();
                }
            }
        });
    }

    public int n() {
        String valueOf = String.valueOf(i.b().d().getChangeFaceAuthBizId());
        String valueOf2 = String.valueOf(t());
        if (this.z) {
            p(valueOf, valueOf2, new com.xunmeng.pinduoduo.effectservice.c.d() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.3
                @Override // com.xunmeng.pinduoduo.effectservice.c.d
                public void onHitFail() {
                    i.b().d().cacheChangeFaceResult(2);
                }

                @Override // com.xunmeng.pinduoduo.effectservice.c.d
                public void onHitSuccess() {
                    i.b().d().cacheChangeFaceResult(1);
                }
            });
            int cacheChangeFaceResult = i.b().d().getCacheChangeFaceResult();
            ELogger logger = External.instance.logger();
            String str = f14587a;
            logger.i(str, "requestChangeFaceAuth bizId: " + valueOf + " testId:" + valueOf2 + " result: " + cacheChangeFaceResult);
            return cacheChangeFaceResult;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "biz_id", valueOf);
        l.K(hashMap, "test_id", valueOf2);
        i.b().d().requestServerData(hashMap, h.c(), J(), new AbstractC0618a<WhiteListResponseResult>() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.4
            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            /* renamed from: b */
            public void g(int i, WhiteListResponseResult whiteListResponseResult) {
                a aVar = a.this;
                String v = aVar.v(aVar.t(), whiteListResponseResult);
                ELogger logger2 = External.instance.logger();
                String str2 = a.f14587a;
                logger2.i(str2, "onResponseSuc() called with: code = " + i + ", whiteListResponseResult = " + whiteListResponseResult + ",errorMsg = " + v);
                if (TextUtils.isEmpty(v)) {
                    i.b().d().cacheChangeFaceResult(2);
                } else {
                    i.b().d().cacheChangeFaceResult(1);
                }
            }

            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            public void f(int i, String str2) {
                ELogger logger2 = External.instance.logger();
                String str3 = a.f14587a;
                logger2.i(str3, "onResponseErr() called with: errorCode = [" + i + "], errorMsg = [" + str2 + "]");
            }
        });
        int cacheChangeFaceResult2 = i.b().d().getCacheChangeFaceResult();
        ELogger logger2 = External.instance.logger();
        String str2 = f14587a;
        logger2.i(str2, "requestChangeFaceAuth bizId: " + valueOf + " testId:" + valueOf2 + " result: " + cacheChangeFaceResult2);
        return cacheChangeFaceResult2;
    }

    public int o() {
        String valueOf = String.valueOf(H());
        String valueOf2 = String.valueOf(u());
        if (this.z) {
            p(valueOf, valueOf2, new com.xunmeng.pinduoduo.effectservice.c.d() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.5
                @Override // com.xunmeng.pinduoduo.effectservice.c.d
                public void onHitFail() {
                    i.b().d().cacheChangeFaceAbResult(2);
                }

                @Override // com.xunmeng.pinduoduo.effectservice.c.d
                public void onHitSuccess() {
                    i.b().d().cacheChangeFaceAbResult(1);
                }
            });
            int cacheChangeFaceAbResult = i.b().d().getCacheChangeFaceAbResult();
            ELogger logger = External.instance.logger();
            String str = f14587a;
            logger.i(str, "requestChangeFaceAbAuth bizId: " + valueOf + " testId:" + valueOf2 + " result: " + cacheChangeFaceAbResult);
            return cacheChangeFaceAbResult;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "biz_id", valueOf);
        l.K(hashMap, "test_id", valueOf2);
        i.b().d().requestServerData(hashMap, h.c(), J(), new AbstractC0618a<WhiteListResponseResult>() { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.model.a.6
            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            /* renamed from: b */
            public void g(int i, WhiteListResponseResult whiteListResponseResult) {
                a aVar = a.this;
                String v = aVar.v(aVar.u(), whiteListResponseResult);
                ELogger logger2 = External.instance.logger();
                String str2 = a.f14587a;
                logger2.i(str2, "onResponseSuc() called with: code = " + i + ", whiteListResponseResult = " + whiteListResponseResult + ",errorMsg = " + v);
                if (TextUtils.isEmpty(v)) {
                    i.b().d().cacheChangeFaceAbResult(1);
                } else {
                    i.b().d().cacheChangeFaceAbResult(2);
                }
            }

            @Override // com.xunmeng.pinduoduo.effectservice_cimpl.model.a.AbstractC0618a
            public void f(int i, String str2) {
                ELogger logger2 = External.instance.logger();
                String str3 = a.f14587a;
                logger2.i(str3, "onResponseErr() called with: errorCode = [" + i + "], errorMsg = [" + str2 + "]");
            }
        });
        int cacheChangeFaceAbResult2 = i.b().d().getCacheChangeFaceAbResult();
        ELogger logger2 = External.instance.logger();
        String str2 = f14587a;
        logger2.i(str2, "requestChangeFaceAbAuth bizId: " + valueOf + " testId:" + valueOf2 + " result: " + cacheChangeFaceAbResult2);
        return cacheChangeFaceAbResult2;
    }

    public String r(int i) {
        return i.b().d().getCacheBizTypeResourceMap(i);
    }

    public long t() {
        return i.b().d().getChangeFaceAuthTestId();
    }

    public static a e() {
        return c.f14602a;
    }
}
