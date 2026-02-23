package com.xunmeng.pinduoduo.app_widget.stub;

import android.app.Application;
import android.app.PddActivityThread;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_widget.interfaces.IWidgetProviderService;
import com.xunmeng.pinduoduo.app_widget.h;
import com.xunmeng.pinduoduo.app_widget.network.Response;
import com.xunmeng.pinduoduo.app_widget.stub.a;
import com.xunmeng.pinduoduo.app_widget.stub.entity.StubClickResponse;
import com.xunmeng.pinduoduo.app_widget.stub.entity.StubCornerMark;
import com.xunmeng.pinduoduo.app_widget.stub.entity.StubItem;
import com.xunmeng.pinduoduo.app_widget.stub.entity.StubItemData;
import com.xunmeng.pinduoduo.app_widget.stub.entity.StubResponse;
import com.xunmeng.pinduoduo.app_widget.stub.entity.TemplateDataWidget;
import com.xunmeng.pinduoduo.app_widget.stub.entity.TemplateEntity;
import com.xunmeng.pinduoduo.app_widget.utils.g;
import com.xunmeng.pinduoduo.app_widget.utils.i;
import com.xunmeng.pinduoduo.app_widget.utils.j;
import com.xunmeng.pinduoduo.app_widget.utils.m;
import com.xunmeng.pinduoduo.app_widget.utils.n;
import com.xunmeng.pinduoduo.app_widget.utils.p;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8047a;
    public static final c b = new c();
    private String B;
    private Runnable E;
    public int c;
    public String d;
    private final Map<Class<?>, ScheduledFuture<?>> x = new HashMap();
    private final Map<Class<?>, a> y = new HashMap();
    private long z = 0;
    private long A = 0;
    private Map<Class, Boolean> C = new ConcurrentHashMap();
    private final Runnable D = new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.stub.c.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8048a;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f8048a, false, 20861).f1422a) {
                return;
            }
            Logger.logI("StubBizManager", "delayRefreshRunnable run, delayRefreshSource == " + c.this.c + ", delayRefreshWidgetId == " + c.this.d, "0");
            c cVar = c.this;
            cVar.f(cVar.c, c.this.d, false);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8056a;
        private RemoteViews c;
        private int d;
        private boolean e;
        private Class f;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f8056a, false, 20869).f1422a) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072jW", "0");
            this.c.setViewVisibility(this.d, 8);
            this.c.removeAllViews(this.d);
            this.c.setViewVisibility(R.id.pdd_res_0x7f090538, 0);
            c.this.i(this.f, this.c, this.e);
        }

        public a(RemoteViews remoteViews, int i, Class cls, boolean z) {
            this.c = remoteViews;
            this.d = i;
            this.f = cls;
            this.e = z;
        }
    }

    private boolean F(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f8047a, false, 20887);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        StubItemData stubItemData = (StubItemData) JSONFormatUtils.fromJson(m.b().U(str), StubItemData.class);
        if (stubItemData != null) {
            Logger.logI("StubBizManager", "refreshLocal " + str, "0");
            u(stubItemData, true);
            return true;
        }
        m.b().p(str, com.pushsdk.a.d);
        Logger.logI("StubBizManager", "refreshLocal failed " + str, "0");
        return false;
    }

    private void G(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f8047a, false, 20901).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.app_widget.network.b.c("/api/blinken/wgt/dwi/query", jSONObject, getClass().getName(), new com.xunmeng.pinduoduo.app_widget.network.a<Response<StubResponse>>() { // from class: com.xunmeng.pinduoduo.app_widget.stub.c.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8049a;

            @Override // com.xunmeng.pinduoduo.app_widget.network.a
            public void b(int i, Response<StubResponse> response) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), response}, this, f8049a, false, 20864).f1422a) {
                    return;
                }
                final StubResponse result = response.getResult();
                ThreadPool.getInstance().ioTask(ThreadBiz.CS, "StubManager#doRefreshRequest", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.stub.c.2.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f8050a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f8050a, false, 20859).f1422a) {
                            return;
                        }
                        c.this.s(result);
                    }
                });
            }

            @Override // com.xunmeng.pinduoduo.app_widget.network.a
            public void c(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f8049a, false, 20870).f1422a) {
                    return;
                }
                Logger.logW("StubBizManager", "onResponseError " + httpError, "0");
            }
        });
    }

    private RemoteViews H(StubItemData stubItemData, Bitmap bitmap, boolean z, boolean z2, TemplateDataWidget templateDataWidget) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{stubItemData, bitmap, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), templateDataWidget}, this, f8047a, false, 20910);
        if (c.f1422a) {
            return (RemoteViews) c.b;
        }
        Application application = PddActivityThread.getApplication();
        stubItemData.getEffectType();
        Logger.logI("StubBizManager", "getRemoteView, no light, effect type:" + stubItemData.getEffectType() + ",enableNotAlignLight:false", "0");
        return new RemoteViews(l.F(application), (int) R.layout.app_widget_stub_layout);
    }

    private void L(int i) {
        HashMap<String, String> j;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f8047a, false, 20939).f1422a) {
            return;
        }
        if ((!i.y() && i == 4) || (j = b.a().j()) == null) {
            return;
        }
        for (Map.Entry<String, String> entry : j.entrySet()) {
            g.b(entry.getValue(), entry.getKey(), i);
        }
    }

    private void N(final StubItemData stubItemData, final boolean z) {
        final boolean z2;
        if (com.android.efix.d.c(new Object[]{stubItemData, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8047a, false, 20965).f1422a) {
            return;
        }
        TemplateEntity templateEntity = stubItemData.getTemplateEntity();
        if (templateEntity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072pi", "0");
            return;
        }
        final List<com.xunmeng.pinduoduo.app_widget.stub.a.b> clickGridAreaList = templateEntity.getClickGridAreaList();
        if (stubItemData.getForbidJump() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nz", "0");
        }
        com.xunmeng.pinduoduo.app_widget.stub.a.f(com.xunmeng.pinduoduo.app_widget.stub.a.c(stubItemData), templateEntity, new a.InterfaceC0439a() { // from class: com.xunmeng.pinduoduo.app_widget.stub.c.6
            public static com.android.efix.a c;

            @Override // com.xunmeng.pinduoduo.app_widget.stub.a.InterfaceC0439a
            public void a(Bitmap bitmap, TemplateDataWidget templateDataWidget) {
                String str;
                List list;
                if (com.android.efix.d.c(new Object[]{bitmap, templateDataWidget}, this, c, false, 20868).f1422a) {
                    return;
                }
                if (!z) {
                    c.this.t(stubItemData);
                }
                StubItemData.a extInfo = stubItemData.getExtInfo();
                if (extInfo != null) {
                    stubItemData.setSkipSplash(extInfo.h);
                    stubItemData.setSpecialJump(extInfo.f);
                    str = extInfo.g;
                } else {
                    str = com.pushsdk.a.d;
                }
                if (stubItemData.getEffectType() > 0 && stubItemData.getEffectType() != 3) {
                    c.this.m(stubItemData, bitmap, z2, z);
                } else if (i.ad() && z2 && (list = clickGridAreaList) != null && !list.isEmpty()) {
                    c.this.n(stubItemData, bitmap, clickGridAreaList, z);
                } else {
                    if (stubItemData.getSpecialJump() == 1 && !TextUtils.isEmpty(str) && i.B()) {
                        c.this.v(str);
                    }
                    c.this.k(stubItemData, bitmap, z2, z, templateDataWidget);
                }
            }

            @Override // com.xunmeng.pinduoduo.app_widget.stub.a.InterfaceC0439a
            public void b() {
                if (com.android.efix.d.c(new Object[0], this, c, false, 20871).f1422a) {
                    return;
                }
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072jY", "0");
            }
        });
    }

    private void O(RemoteViews remoteViews, int i, Class cls, boolean z, int i2) {
        if (com.android.efix.d.c(new Object[]{remoteViews, new Integer(i), cls, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i2)}, this, f8047a, false, 20971).f1422a) {
            return;
        }
        if (i2 < 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072pJ", "0");
            return;
        }
        Logger.logI("StubBizManager", "delayTime == " + i2, "0");
        ScheduledFuture<?> Q = Q(cls);
        if (Q != null) {
            try {
                Q.cancel(true);
            } catch (Exception unused) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072pR", "0");
            }
        }
        P(cls, ThreadPool.getInstance().delayTask(ThreadBiz.CS, "StubBizManagerStubBizManager#delayShowStatic", R(remoteViews, i, cls, z), i2));
    }

    private void P(Class<?> cls, ScheduledFuture<?> scheduledFuture) {
        if (com.android.efix.d.c(new Object[]{cls, scheduledFuture}, this, f8047a, false, 20976).f1422a) {
            return;
        }
        l.I(this.x, cls, scheduledFuture);
    }

    private ScheduledFuture<?> Q(Class<?> cls) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cls}, this, f8047a, false, 20984);
        if (c.f1422a) {
            return (ScheduledFuture) c.b;
        }
        return (ScheduledFuture) l.h(this.x, cls);
    }

    private a R(RemoteViews remoteViews, int i, Class cls, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{remoteViews, new Integer(i), cls, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8047a, false, 20986);
        if (c.f1422a) {
            return (a) c.b;
        }
        a aVar = (a) l.h(this.y, cls);
        if (aVar == null) {
            a aVar2 = new a(remoteViews, i, cls, z);
            l.I(this.y, cls, aVar2);
            return aVar2;
        }
        return aVar;
    }

    private void S(String str, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{str, bundle}, this, f8047a, false, 20996).f1422a) {
            return;
        }
        if (bundle == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072qb", "0");
            return;
        }
        StubItem g = b.a().g(str);
        if (g == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ql", "0");
            return;
        }
        com.xunmeng.pinduoduo.app_widget.stub.a.a aVar = new com.xunmeng.pinduoduo.app_widget.stub.a.a();
        aVar.f8043a = bundle.getInt("click_action_type");
        aVar.b = bundle.getString("click_action_params");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("dynamic_widget_info", new JSONObject(JSONFormatUtils.toJson(g)));
            jSONObject.put("click_action_data", new JSONObject(JSONFormatUtils.toJson(aVar)));
            n.a(jSONObject, 10);
        } catch (Throwable th) {
            Logger.w("StubBizManager", th);
        }
        com.xunmeng.pinduoduo.app_widget.network.b.c("/api/blinken/wgt/ca", jSONObject, getClass().getName() + "_click_refresh", new com.xunmeng.pinduoduo.app_widget.network.a<Response<StubClickResponse>>() { // from class: com.xunmeng.pinduoduo.app_widget.stub.c.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8054a;

            @Override // com.xunmeng.pinduoduo.app_widget.network.a
            public void b(int i, Response<StubClickResponse> response) {
                final StubClickResponse result;
                if (com.android.efix.d.c(new Object[]{new Integer(i), response}, this, f8054a, false, 20865).f1422a || (result = response.getResult()) == null) {
                    return;
                }
                ThreadPool.getInstance().ioTask(ThreadBiz.CS, "StubManager#doClickRefresh", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.stub.c.7.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f8055a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f8055a, false, 20866).f1422a) {
                            return;
                        }
                        c.this.u(result.getStubItemData(), false);
                    }
                });
            }

            @Override // com.xunmeng.pinduoduo.app_widget.network.a
            public void c(int i, HttpError httpError) {
            }
        });
    }

    public void e(int i, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f8047a, false, 20889).f1422a) {
            return;
        }
        f(i, str, true);
    }

    public synchronized void f(int i, String str, boolean z) {
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8047a, false, 20890).f1422a) {
            return;
        }
        boolean ae = m.b().ae();
        boolean ab = i.ab();
        Logger.logI("StubBizManager", "refresh widgetRefreshFlag == " + ae + ", enableRequestRemoveWidget == " + ab, "0");
        if (i == 12 || (ae && ab)) {
            z2 = true;
        }
        if (p.t(str)) {
            p.r(str, i);
            p.s(str, i);
            J(str);
        } else if (p.v("refresh") && i == 13) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kc", "0");
        } else if (!b.a().i()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kB", "0");
        } else if (!z2 && i == 4 && i.x() && !n.f(i)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kM", "0");
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (i == 4) {
                if (i.O() && e.d(str)) {
                    if (com.xunmeng.pinduoduo.app_widget.utils.f.a(str) == null) {
                        f.c().i(str);
                        if (F(str)) {
                            return;
                        }
                    }
                } else {
                    f.c().j(str);
                }
                if (i.r() && elapsedRealtime - this.A <= j.k() && !TextUtils.isEmpty(str) && !TextUtils.equals(str, this.B)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072l9", "0");
                    return;
                } else {
                    this.A = elapsedRealtime;
                    this.B = str;
                }
            } else if (i != 12 && i.m() && elapsedRealtime - this.z <= j.i()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072lj", "0");
                return;
            } else {
                this.z = elapsedRealtime;
            }
            if (!z2 && !f.c().g(i)) {
                Logger.logI("StubBizManager", "stub refresh throttle " + i, "0");
                return;
            }
            m.b().af();
            L(i);
            JSONObject jSONObject = null;
            try {
                jSONObject = k.a(JSONFormatUtils.toJson(b.a().h()));
            } catch (JSONException e) {
                Logger.w("StubBizManager", e);
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            n.b(jSONObject, i, 0L, com.pushsdk.a.d);
            G(jSONObject);
        }
    }

    public boolean g(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f8047a, false, 20896);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Boolean bool = (Boolean) l.h(this.C, e.a(str));
        return bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
    }

    public void h(String str, boolean z) {
        RemoteViews remoteViews;
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8047a, false, 20902).f1422a) {
            return;
        }
        Logger.logI("StubBizManager", "resetStubWidget " + str, "0");
        Application application = PddActivityThread.getApplication();
        Class a2 = e.a(str);
        if (a2 == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072lH", "0");
            return;
        }
        boolean j = p.j(str);
        if (i.af() && RomOsUtil.c() && !j && com.xunmeng.pinduoduo.app_widget.utils.b.b(com.xunmeng.pinduoduo.app_widget.utils.b.c()) >= com.xunmeng.pinduoduo.app_widget.utils.l.e()) {
            remoteViews = new RemoteViews(l.F(application), (int) R.layout.pdd_res_0x7f0c004e);
        } else {
            remoteViews = new RemoteViews(l.F(application), (int) R.layout.app_widget_stub_layout);
            remoteViews.setImageViewBitmap(R.id.stub_image, null);
            remoteViews.setOnClickPendingIntent(R.id.widget_root, null);
        }
        i(a2, remoteViews, z);
        l.I(this.C, a2, true);
        if (this.E != null) {
            ThreadPool.getInstance().removeUiTask(this.E);
            this.E = null;
        }
    }

    public void i(Class cls, RemoteViews remoteViews, boolean z) {
        if (com.android.efix.d.c(new Object[]{cls, remoteViews, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8047a, false, 20905).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072lV", "0");
        com.xunmeng.pinduoduo.api_widget.b bVar = new com.xunmeng.pinduoduo.api_widget.b();
        bVar.f6469a = R.id.api_widget_watermark_root;
        bVar.b = z;
        ((IWidgetProviderService) Router.build("app_widget_provider_service").getGlobalService(IWidgetProviderService.class)).onUpdateWidget(cls, remoteViews, bVar);
        this.C.remove(cls);
    }

    public void j(final int i, final Class cls) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), cls}, this, f8047a, false, 20909).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.CS, "StubManager#doRefresh", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.stub.c.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8051a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f8051a, false, 20860).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072k0", "0");
                c.this.e(i, e.f(cls));
            }
        });
    }

    public void k(StubItemData stubItemData, Bitmap bitmap, boolean z, boolean z2, TemplateDataWidget templateDataWidget) {
        if (com.android.efix.d.c(new Object[]{stubItemData, bitmap, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), templateDataWidget}, this, f8047a, false, 20921).f1422a) {
            return;
        }
        I(stubItemData, bitmap, z, z2, H(stubItemData, bitmap, z, z2, templateDataWidget));
    }

    public void n(final StubItemData stubItemData, Bitmap bitmap, List<com.xunmeng.pinduoduo.app_widget.stub.a.b> list, boolean z) {
        Class a2;
        if (com.android.efix.d.c(new Object[]{stubItemData, bitmap, list, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8047a, false, 20935).f1422a || (a2 = e.a(stubItemData.getWidgetId())) == null) {
            return;
        }
        Logger.logI("StubBizManager", "updateGridClick: bitmap " + bitmap + " widgetId " + stubItemData.getWidgetId() + " url " + stubItemData.getJumpUrl(), "0");
        i(a2, com.xunmeng.pinduoduo.app_widget.stub.a.d.a(list, 2, stubItemData.getJumpUrl(), stubItemData.getClickAction(), bitmap, stubItemData.getWidgetId(), new com.xunmeng.pinduoduo.app_widget.stub.a.c() { // from class: com.xunmeng.pinduoduo.app_widget.stub.c.5

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8053a;

            @Override // com.xunmeng.pinduoduo.app_widget.stub.a.c
            public PendingIntent d(String str, com.xunmeng.pinduoduo.app_widget.stub.a.a aVar, String str2, String str3) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str, aVar, str2, str3}, this, f8053a, false, 20862);
                if (c.f1422a) {
                    return (PendingIntent) c.b;
                }
                return p.c(stubItemData.getWidgetId(), str2, str, stubItemData.getSpecialJump(), stubItemData.getSkipSplash(), stubItemData.isHideAfterClick(), aVar, str3);
            }
        }), z);
    }

    public void o(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f8047a, false, 20936).f1422a) {
            return;
        }
        Logger.logI("StubBizManager", "refreshAll " + i, "0");
        if (!i.s() && !h.a().b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072o9", "0");
        } else {
            j(i, null);
        }
    }

    public void p(Class cls) {
        if (com.android.efix.d.c(new Object[]{cls}, this, f8047a, false, 20941).f1422a) {
            return;
        }
        String f = e.f(cls);
        Logger.logI("StubBizManager", "onWidgetAdd " + f, "0");
        b.a().l(f);
    }

    public void q(Class cls) {
        if (com.android.efix.d.c(new Object[]{cls}, this, f8047a, false, 20946).f1422a) {
            return;
        }
        String f = e.f(cls);
        Logger.logI("StubBizManager", "onWidgetRemove " + f, "0");
        g.f(f, b.a().e(f, false));
        b.a().m(f);
        m.b().f(f, com.pushsdk.a.d);
        m.b().h(f, com.pushsdk.a.d);
        m.b().l(f, com.pushsdk.a.d);
        m.b().n(f, com.pushsdk.a.d);
        m.b().j(f, com.pushsdk.a.d);
        m.b().T(f, null);
        m.b().p(f, com.pushsdk.a.d);
        this.C.remove(cls);
        p.u(f);
    }

    public boolean r(String str) {
        Class a2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f8047a, false, 20950);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str) || (a2 = e.a(str)) == null) {
            return false;
        }
        return p.w(NewBaseApplication.getContext(), a2.getName());
    }

    public void s(StubResponse stubResponse) {
        List<StubItemData> stubRefreshList;
        if (com.android.efix.d.c(new Object[]{stubResponse}, this, f8047a, false, 20952).f1422a || stubResponse == null || (stubRefreshList = stubResponse.getStubRefreshList()) == null) {
            return;
        }
        Iterator V = l.V(stubRefreshList);
        while (V.hasNext()) {
            u((StubItemData) V.next(), false);
        }
    }

    public void t(StubItemData stubItemData) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (com.android.efix.d.c(new Object[]{stubItemData}, this, f8047a, false, 20954).f1422a || stubItemData == null) {
            return;
        }
        StubItemData.a extInfo = stubItemData.getExtInfo();
        String widgetId = stubItemData.getWidgetId();
        String str6 = com.pushsdk.a.d;
        if (extInfo != null) {
            str2 = extInfo.f8057a;
            str3 = extInfo.e;
            str4 = extInfo.d;
            str5 = extInfo.c;
            String str7 = extInfo.b;
            if (extInfo.i != null) {
                str6 = JSONFormatUtils.toJson(extInfo.i);
            }
            str = str6;
            str6 = str7;
        } else {
            str = com.pushsdk.a.d;
            str2 = str;
            str3 = str2;
            str4 = str3;
            str5 = str4;
        }
        m.b().h(widgetId, str6);
        m.b().f(widgetId, str5);
        m.b().n(widgetId, str4);
        m.b().j(widgetId, str2);
        m.b().l(widgetId, str3);
        m.b().p(widgetId, str);
    }

    public synchronized void u(StubItemData stubItemData, boolean z) {
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{stubItemData, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8047a, false, 20957).f1422a) {
            return;
        }
        if (stubItemData == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072oy", "0");
        } else if (p.t(stubItemData.getWidgetId())) {
            Logger.logI("StubBizManager.ManualDeal", "id == " + stubItemData.getWidgetId() + ", return by pAdd", "0");
        } else if (l.R("transparent", stubItemData.getOp())) {
            com.xunmeng.pinduoduo.app_widget.stub.a.e(com.xunmeng.pinduoduo.app_widget.stub.a.c(stubItemData));
            h(stubItemData.getWidgetId(), z);
            if (!z) {
                t(stubItemData);
                if (i.O()) {
                    m.b().T(stubItemData.getWidgetId(), stubItemData);
                }
            }
        } else if (l.R("keep", stubItemData.getOp()) && !z) {
            if (com.xunmeng.pinduoduo.app_widget.utils.f.a(stubItemData.getWidgetId()) == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072oG", "0");
                F(stubItemData.getWidgetId());
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072oH", "0");
                f.c().k(stubItemData.getWidgetId(), z);
            }
        } else if (!l.R("refresh", stubItemData.getOp())) {
            Logger.logI("StubBizManager", "op not refresh " + stubItemData.getOp(), "0");
            f.c().k(stubItemData.getWidgetId(), z);
            if (i.O() && !z) {
                m.b().T(stubItemData.getWidgetId(), stubItemData);
            }
        } else {
            if (i.O() && !z) {
                m.b().T(stubItemData.getWidgetId(), stubItemData);
            }
            M(stubItemData);
            StringBuilder sb = new StringBuilder();
            sb.append("show type");
            if (stubItemData.getCarouselType() == 0) {
                z2 = true;
            }
            sb.append(z2);
            Logger.logI("StubBizManager", sb.toString(), "0");
            N(stubItemData, z);
        }
    }

    public void v(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f8047a, false, 20988).f1422a) {
            return;
        }
        Logger.logI("StubBizManager", "doLegoPreload " + str, "0");
    }

    public void w(String str, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{str, bundle}, this, f8047a, false, 20990).f1422a) {
            return;
        }
        Logger.logI("StubBizManager", "afterClick " + str, "0");
        b.a().f(str, bundle);
        S(str, bundle);
    }

    private void I(final StubItemData stubItemData, Bitmap bitmap, final boolean z, final boolean z2, final RemoteViews remoteViews) {
        if (com.android.efix.d.c(new Object[]{stubItemData, bitmap, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), remoteViews}, this, f8047a, false, 20915).f1422a) {
            return;
        }
        Logger.logI("StubBizManager", "update: bitmap " + bitmap + " widgetId == " + stubItemData.getWidgetId() + " url == " + stubItemData.getJumpUrl() + " specialJump " + stubItemData.getSpecialJump(), "0");
        final Class a2 = e.a(stubItemData.getWidgetId());
        if (a2 == null) {
            return;
        }
        final Application application = PddActivityThread.getApplication();
        remoteViews.setImageViewBitmap(R.id.stub_image, bitmap);
        int padding = stubItemData.getPadding();
        if (padding > 0 && Build.VERSION.SDK_INT >= 16) {
            int dip2px = ScreenUtil.dip2px(padding);
            remoteViews.setViewPadding(R.id.stub_image, dip2px, dip2px, dip2px, dip2px);
        }
        StubCornerMark stubCornerMark = stubItemData.getStubCornerMark();
        if (stubCornerMark != null && stubCornerMark.isShake()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072mt", "0");
            GlideUtils.with(PddActivityThread.getApplication()).diskCacheStrategy(DiskCacheStrategy.SOURCE).load(stubCornerMark.getCornerMarkPic()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).asBitmap().into(new com.bumptech.glide.request.target.h<Bitmap>() { // from class: com.xunmeng.pinduoduo.app_widget.stub.c.4

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8052a;

                @Override // com.bumptech.glide.request.target.Target
                /* renamed from: i */
                public void onResourceReady(Bitmap bitmap2, com.bumptech.glide.request.a.e<? super Bitmap> eVar) {
                    if (com.android.efix.d.c(new Object[]{bitmap2, eVar}, this, f8052a, false, 20867).f1422a) {
                        return;
                    }
                    Logger.logI("StubBizManager", "will show anim icon onResourceReady, bitmap == " + bitmap2, "0");
                    remoteViews.setImageViewBitmap(R.id.child_red_dot, bitmap2);
                    remoteViews.setViewVisibility(R.id.vf_red_dot, 0);
                    c.this.l(application, stubItemData.getWidgetId(), stubItemData.getJumpUrl(), z, stubItemData.getSpecialJump(), stubItemData.getSkipSplash(), remoteViews, a2, stubItemData.isHideAfterClick(), z2);
                }
            });
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072mu", "0");
        remoteViews.setViewVisibility(R.id.vf_red_dot, 8);
        l(application, stubItemData.getWidgetId(), stubItemData.getJumpUrl(), z, stubItemData.getSpecialJump(), stubItemData.getSkipSplash(), remoteViews, a2, stubItemData.isHideAfterClick(), z2);
    }

    private void J(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f8047a, false, 20923).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072mV", "0");
        Class a2 = e.a(str);
        if (a2 == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072mW", "0");
            return;
        }
        Application application = PddActivityThread.getApplication();
        boolean p = com.xunmeng.pinduoduo.app_widget.utils.l.p();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072n4\u0005\u0007%b", "0", Boolean.valueOf(p));
        RemoteViews a3 = new d().a(str, p);
        Logger.logI("StubBizManager", "111" + a3, "0");
        String i = com.xunmeng.pinduoduo.app_widget.utils.l.i();
        Logger.logI("StubBizManager", "112", "0");
        K(application, str, i, true, 0, com.pushsdk.a.d, a3, a2, false, false, p ^ true);
    }

    private void M(StubItemData stubItemData) {
        JsonObject dynamicExtraData;
        boolean z = true;
        if (!com.android.efix.d.c(new Object[]{stubItemData}, this, f8047a, false, 20961).f1422a && (dynamicExtraData = stubItemData.getDynamicExtraData()) != null) {
            JsonElement jsonElement = dynamicExtraData.get("effect_type");
            JsonElement jsonElement2 = dynamicExtraData.get("carousel");
            JsonElement jsonElement3 = dynamicExtraData.get("hide_after_click");
            JsonElement jsonElement4 = dynamicExtraData.get("carousel_duration");
            JsonElement jsonElement5 = dynamicExtraData.get("corner_mark");
            JsonElement jsonElement6 = dynamicExtraData.get("padding");
            JsonElement jsonElement7 = dynamicExtraData.get("effect_frequency");
            JsonElement jsonElement8 = dynamicExtraData.get("effect_times");
            JsonElement jsonElement9 = dynamicExtraData.get("corner_dynamic_effect");
            boolean I = i.I();
            Logger.logI("StubBizManager", "enableDynamicCornerAnima == " + I, "0");
            if (I) {
                StubCornerMark stubCornerMark = (StubCornerMark) JSONFormatUtils.fromJson(jsonElement5, StubCornerMark.class);
                stubItemData.setStubCornerMark(stubCornerMark);
                if (stubCornerMark != null && stubCornerMark.isShake()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072p8", "0");
                    GlideUtils.with(PddActivityThread.getApplication()).diskCacheStrategy(DiskCacheStrategy.SOURCE).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(stubCornerMark.getCornerMarkPic());
                }
            }
            if (jsonElement2 != null) {
                stubItemData.setCarouselType(jsonElement2.getAsInt());
                Logger.logI("StubBizManager", "carouselType = " + stubItemData.getCarouselType(), "0");
            }
            if (jsonElement != null) {
                stubItemData.setEffectType(jsonElement.getAsInt());
                Logger.logI("StubBizManager", "effectType == " + stubItemData.getEffectType(), "0");
            }
            if (jsonElement3 != null) {
                stubItemData.setHideAfterClick((i.G() && jsonElement3.getAsInt() == 1) ? false : false);
                Logger.logI("StubBizManager", "hak = " + stubItemData.isHideAfterClick(), "0");
            }
            if (jsonElement4 != null) {
                stubItemData.setScrollDuration(jsonElement4.getAsInt());
                Logger.logI("StubBizManager", "scrollDuration = " + stubItemData.getScrollDuration(), "0");
            }
            if (jsonElement6 != null) {
                stubItemData.setPadding(jsonElement6.getAsInt());
                Logger.logI("StubBizManager", "padding == " + stubItemData.getPadding(), "0");
            }
            if (jsonElement7 != null) {
                stubItemData.setEffectFrequency(jsonElement7.getAsInt());
                Logger.logI("StubBizManager", "effectFrequency == " + stubItemData.getEffectFrequency(), "0");
            }
            if (jsonElement8 != null) {
                stubItemData.setEffectTimes(jsonElement8.getAsInt());
                Logger.logI("StubBizManager", "effectTimes == " + stubItemData.getEffectTimes(), "0");
            }
            if (jsonElement9 != null) {
                stubItemData.setCornerEffect(jsonElement9.getAsString());
                Logger.logI("StubBizManager", "cornerEffect == " + stubItemData.getCornerEffect(), "0");
            }
        }
    }

    public void l(Context context, String str, String str2, boolean z, int i, String str3, RemoteViews remoteViews, Class cls, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{context, str, str2, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), str3, remoteViews, cls, new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f8047a, false, 20925).f1422a) {
            return;
        }
        K(context, str, str2, z, i, str3, remoteViews, cls, z2, z3, false);
    }

    public void m(StubItemData stubItemData, Bitmap bitmap, boolean z, boolean z2) {
        int i;
        RemoteViews remoteViews;
        RemoteViews remoteViews2;
        if (com.android.efix.d.c(new Object[]{stubItemData, bitmap, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f8047a, false, 20930).f1422a) {
            return;
        }
        Logger.logI("StubBizManager", "update with anim: bitmap == " + bitmap + " widgetId == " + stubItemData.getWidgetId() + " url == " + stubItemData.getJumpUrl(), "0");
        Class a2 = e.a(stubItemData.getWidgetId());
        if (a2 == null) {
            return;
        }
        Application application = PddActivityThread.getApplication();
        int effectType = stubItemData.getEffectType();
        int i2 = R.id.pdd_res_0x7f090528;
        if (effectType != 2) {
            remoteViews = new RemoteViews(l.F(application), (int) R.layout.pdd_res_0x7f0c0702);
            remoteViews2 = new RemoteViews(l.F(application), (int) R.layout.pdd_res_0x7f0c0703);
        } else {
            RemoteViews remoteViews3 = new RemoteViews(l.F(application), (int) R.layout.app_widget_stub_widget_new_anim_layout);
            RemoteViews remoteViews4 = new RemoteViews(l.F(application), (int) R.layout.app_widget_stub_widget_new_anim_item_layout);
            remoteViews3.setViewVisibility(R.id.pdd_res_0x7f090538, 8);
            if (stubItemData.getEffectFrequency() == 5) {
                i = stubItemData.getEffectFrequency();
            } else {
                i = 3;
            }
            Logger.logI("StubBizManager", "frequency == " + i, "0");
            if (i == 5) {
                remoteViews3.setViewVisibility(R.id.pdd_res_0x7f090528, 8);
                remoteViews3.setViewVisibility(R.id.pdd_res_0x7f090529, 0);
                i2 = R.id.pdd_res_0x7f090529;
            } else {
                remoteViews3.setViewVisibility(R.id.pdd_res_0x7f090529, 8);
                remoteViews3.setViewVisibility(R.id.pdd_res_0x7f090528, 0);
            }
            if (i.W() && stubItemData.getEffectTimes() > 0) {
                Logger.logI("StubBizManager", "times == " + stubItemData.getEffectTimes(), "0");
                remoteViews4.setImageViewBitmap(R.id.stub_image, bitmap);
                remoteViews3.removeAllViews(R.id.pdd_res_0x7f090538);
                remoteViews3.addView(R.id.pdd_res_0x7f090538, remoteViews4);
                O(remoteViews3, i2, a2, z2, stubItemData.getEffectTimes() * i * 1000);
            }
            remoteViews = remoteViews3;
            remoteViews2 = remoteViews4;
        }
        int padding = stubItemData.getPadding();
        if (padding > 0 && Build.VERSION.SDK_INT >= 16) {
            int dip2px = ScreenUtil.dip2px(padding);
            remoteViews2.setViewPadding(R.id.stub_image, dip2px, dip2px, dip2px, dip2px);
        }
        remoteViews2.setImageViewBitmap(R.id.stub_image, bitmap);
        remoteViews.removeAllViews(i2);
        remoteViews.addView(i2, remoteViews2);
        PendingIntent pendingIntent = null;
        if (z) {
            pendingIntent = p.d(stubItemData.getWidgetId(), stubItemData.getJumpUrl(), stubItemData.getSpecialJump(), stubItemData.getSkipSplash(), stubItemData.isHideAfterClick());
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nU", "0");
        }
        remoteViews.setOnClickPendingIntent(R.id.widget_root, pendingIntent);
        i(a2, remoteViews, z2);
    }

    private c() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072k2", "0");
    }

    private void K(Context context, String str, String str2, boolean z, int i, String str3, RemoteViews remoteViews, Class cls, boolean z2, boolean z3, boolean z4) {
        if (com.android.efix.d.c(new Object[]{context, str, str2, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), str3, remoteViews, cls, new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0), new Byte(z4 ? (byte) 1 : (byte) 0)}, this, f8047a, false, 20929).f1422a) {
            return;
        }
        PendingIntent pendingIntent = null;
        if (z) {
            pendingIntent = p.d(str, str2, i, str3, z2);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nz", "0");
        }
        if (z4) {
            remoteViews.setOnClickPendingIntent(R.id.stub_image, pendingIntent);
        } else {
            remoteViews.setOnClickPendingIntent(R.id.widget_root, pendingIntent);
        }
        i(cls, remoteViews, z3);
    }
}
