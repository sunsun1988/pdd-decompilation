package com.xunmeng.pinduoduo.app_widget.subscribe;

import android.app.PddActivityThread;
import android.appwidget.AppWidgetProvider;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_widget.BaseWidgetProvider;
import com.xunmeng.pinduoduo.app_widget.j;
import com.xunmeng.pinduoduo.app_widget.network.Response;
import com.xunmeng.pinduoduo.app_widget.subscribe.d;
import com.xunmeng.pinduoduo.app_widget.utils.l;
import com.xunmeng.pinduoduo.app_widget.utils.m;
import com.xunmeng.pinduoduo.app_widget.utils.p;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static volatile b h;

    /* renamed from: a  reason: collision with root package name */
    public List<d.a> f8063a = new ArrayList();

    public static b b() {
        if (h == null) {
            synchronized (b.class) {
                if (h == null) {
                    h = new b();
                }
            }
        }
        return h;
    }

    public void c() {
        long w;
        JSONObject jSONObject;
        Logger.logI("wjt_SsHelper", "doSs", "0");
        if (!l.u("wjt_SsHelper")) {
            return;
        }
        if (p.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kx", "0");
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        if (NewAppConfig.debuggable()) {
            w = 5000;
        } else {
            w = l.w("wjt_SsHelper");
        }
        if (currentTimeMillis - m.b().u() < w) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kR", "0");
            return;
        }
        m.b().v();
        List<String> u = j.a().u(false);
        JSONArray jSONArray = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(u);
        while (V.hasNext()) {
            String str = (String) V.next();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("widget_id", str);
                jSONArray.put(jSONObject2);
            } catch (Exception e) {
                Logger.e("wjt_SsHelper", e);
            }
        }
        String json = JSONFormatUtils.toJson(com.xunmeng.pinduoduo.app_widget.stub.b.a().n());
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject = new JSONObject(json);
            try {
                jSONObject.put("installed_widget_list", jSONArray);
            } catch (Exception e2) {
                e = e2;
                jSONObject3 = jSONObject;
                Logger.e("wjt_SsHelper", e);
                jSONObject = jSONObject3;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072l3", "0");
                com.xunmeng.pinduoduo.app_widget.network.b.c("/api/blinken/wgt/sa/query", jSONObject, "wjt_SsHelper", new com.xunmeng.pinduoduo.app_widget.network.a<Response<d>>() { // from class: com.xunmeng.pinduoduo.app_widget.subscribe.b.1
                    @Override // com.xunmeng.pinduoduo.app_widget.network.a
                    public void b(int i, Response<d> response) {
                        b.this.d(currentTimeMillis, response);
                    }

                    @Override // com.xunmeng.pinduoduo.app_widget.network.a
                    public void c(int i, HttpError httpError) {
                        Logger.logI("wjt_SsHelper", "onResponseError " + httpError, "0");
                    }
                });
            }
        } catch (Exception e3) {
            e = e3;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072l3", "0");
        com.xunmeng.pinduoduo.app_widget.network.b.c("/api/blinken/wgt/sa/query", jSONObject, "wjt_SsHelper", new com.xunmeng.pinduoduo.app_widget.network.a<Response<d>>() { // from class: com.xunmeng.pinduoduo.app_widget.subscribe.b.1
            @Override // com.xunmeng.pinduoduo.app_widget.network.a
            public void b(int i, Response<d> response) {
                b.this.d(currentTimeMillis, response);
            }

            @Override // com.xunmeng.pinduoduo.app_widget.network.a
            public void c(int i, HttpError httpError) {
                Logger.logI("wjt_SsHelper", "onResponseError " + httpError, "0");
            }
        });
    }

    public void d(long j, Response<d> response) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072l4", "0");
        d result = response.getResult();
        long currentTimeMillis = System.currentTimeMillis();
        if (result == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072lo", "0");
            return;
        }
        long v = l.v("wjt_SsHelper");
        if (currentTimeMillis - j > v) {
            Logger.logI("wjt_SsHelper", "timeout " + v, "0");
            return;
        }
        List<d.a> a2 = result.a();
        if (a2 != null && !a2.isEmpty()) {
            this.f8063a = a2;
            m.b().t(true);
            ThreadPool.getInstance().computeTask(ThreadBiz.CS, "SsHelper#SsResponseSuccess", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.subscribe.b.2
                @Override // java.lang.Runnable
                public void run() {
                    b.this.e();
                }
            });
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072lp", "0");
    }

    public void e() {
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072lB", "0");
        List<d.a> list = this.f8063a;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f8063a);
            while (V.hasNext()) {
                d.a aVar = (d.a) V.next();
                String str2 = aVar.f8068a;
                m.b().c(str2);
                if (aVar.c != null) {
                    str = aVar.c.toString();
                } else {
                    str = com.pushsdk.a.d;
                }
                m.b().q(str2, JSONFormatUtils.toJson(str));
                j.a().p(str2, 1, str);
            }
            ThreadPool.getInstance().delayTask(ThreadBiz.CS, "SsHelper#doOneByOne", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.subscribe.b.3
                @Override // java.lang.Runnable
                public void run() {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(b.this.f8063a);
                    boolean z = false;
                    while (V2.hasNext()) {
                        String str3 = ((d.a) V2.next()).f8068a;
                        boolean f = b.this.f(str3);
                        Logger.logI("wjt_SsHelper", "id == " + str3 + ", still == " + f, "0");
                        if (!f) {
                            z = true;
                            Class<? extends AppWidgetProvider> b = com.xunmeng.pinduoduo.api_widget.d.b(str3);
                            if (b == null) {
                                b = com.xunmeng.pinduoduo.app_widget.stub.e.a(str3);
                            }
                            Logger.logW("wjt_SsHelper", "id " + str3 + " class is " + b, "0");
                            if (b != null && BaseWidgetProvider.class.isAssignableFrom(b)) {
                                try {
                                    ((BaseWidgetProvider) b.newInstance()).onDisabled(PddActivityThread.getApplication());
                                } catch (Throwable th) {
                                    Logger.w("wjt_SsHelper", th);
                                }
                            } else {
                                Logger.logW("wjt_SsHelper", "r id " + str3 + " class is " + b, "0");
                            }
                        }
                    }
                    if (z && RomOsUtil.d() && l.C("wjt_SsHelper")) {
                        p.g();
                    }
                    b.this.g();
                }
            }, l.D("wjt_SsHelper"));
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072lC", "0");
        g();
    }

    public void g() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072m1", "0");
        m.b().t(false);
    }

    private b() {
    }

    public boolean f(String str) {
        if (!j.a().s(str) && !com.xunmeng.pinduoduo.app_widget.stub.c.b.r(str)) {
            return false;
        }
        return true;
    }
}
