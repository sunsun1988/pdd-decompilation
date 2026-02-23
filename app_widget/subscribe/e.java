package com.xunmeng.pinduoduo.app_widget.subscribe;

import android.app.Application;
import android.app.PddActivityThread;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_widget.j;
import com.xunmeng.pinduoduo.app_widget.network.Response;
import com.xunmeng.pinduoduo.app_widget.stub.entity.StubInfo;
import com.xunmeng.pinduoduo.app_widget.subscribe.StOpResponse;
import com.xunmeng.pinduoduo.app_widget.utils.l;
import com.xunmeng.pinduoduo.app_widget.utils.m;
import com.xunmeng.pinduoduo.app_widget.utils.n;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    public static synchronized void b() {
        long z;
        synchronized (e.class) {
            Logger.logI("wjt_StatusManager", "doOp", "0");
            if (!l.x("wjt_StatusManager")) {
                return;
            }
            if (m.b().s()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072kC", "0");
            } else if (l.y("wjt_StatusManager") && com.aimi.android.common.build.a.s) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072kD", "0");
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                long w = m.b().w();
                if (NewAppConfig.debuggable()) {
                    z = VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT;
                } else {
                    z = l.z() * 60 * 1000;
                }
                if (currentTimeMillis - w < z) {
                    Logger.logI("wjt_StatusManager", "in cd return " + z, "0");
                } else if (l.B("wjt_StatusManager") && !n.e()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072kL", "0");
                } else if (com.xunmeng.pinduoduo.app_widget.subscribe.a.a("wjt_StatusManager")) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072la", "0");
                } else {
                    List<a> d = d();
                    if (d == null) {
                        d = Collections.EMPTY_LIST;
                    }
                    JSONArray jSONArray = new JSONArray();
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
                    while (V.hasNext()) {
                        a aVar = (a) V.next();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("widget_status", aVar.c());
                            jSONObject.put("widget_id", aVar.b());
                            jSONObject.put("dynamic_widget", aVar.d());
                            jSONObject.put("disable_reason", aVar.h());
                            jSONObject.put("disable_time", aVar.j());
                            jSONArray.put(jSONObject);
                        } catch (Exception e) {
                            Logger.e("wjt_StatusManager", e);
                        }
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("widget_status_list", jSONArray);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072li", "0");
                    com.xunmeng.pinduoduo.app_widget.network.b.c("/api/blinken/wgt/pm/query", jSONObject2, "StOp", new com.xunmeng.pinduoduo.app_widget.network.a<Response<StOpResponse>>() { // from class: com.xunmeng.pinduoduo.app_widget.subscribe.e.2
                        @Override // com.xunmeng.pinduoduo.app_widget.network.a
                        public void b(int i, Response<StOpResponse> response) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072k9", "0");
                            m.b().x(System.currentTimeMillis());
                            StOpResponse result = response.getResult();
                            if (result == null) {
                                return;
                            }
                            e.c(result.getAtEntityList());
                        }

                        @Override // com.xunmeng.pinduoduo.app_widget.network.a
                        public void c(int i, HttpError httpError) {
                            Logger.logI("wjt_StatusManager", "onResponseError " + httpError, "0");
                        }
                    });
                }
            }
        }
    }

    public static void c(List<StOpResponse.OpEntity> list) {
        if (list != null && !list.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072lJ", "0");
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                StOpResponse.OpEntity opEntity = (StOpResponse.OpEntity) V.next();
                if (opEntity != null) {
                    String widgetId = opEntity.getWidgetId();
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("enable", opEntity.getAction())) {
                        Logger.logI("wjt_StatusManager", "enable " + widgetId, "0");
                        j.a().n(widgetId);
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("disable", opEntity.getAction())) {
                        Logger.logI("wjt_StatusManager", "disable " + widgetId, "0");
                        j.a().o(widgetId, 2);
                    }
                }
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072lI", "0");
    }

    private static synchronized List<a> f() {
        LinkedList linkedList;
        synchronized (e.class) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072lT", "0");
            linkedList = new LinkedList();
            for (String str : com.xunmeng.pinduoduo.app_widget.stub.e.b()) {
                String g = g(com.xunmeng.pinduoduo.app_widget.stub.e.a(str));
                if (!TextUtils.isEmpty(g)) {
                    a aVar = new a();
                    aVar.g(true);
                    aVar.e(str);
                    aVar.f(g);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("disable", g)) {
                        aVar.i(m.b().y(str));
                        aVar.k(m.b().z(str));
                    }
                    linkedList.add(aVar);
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072lU", "0");
        }
        return linkedList;
    }

    private static String g(Class cls) {
        if (cls == null) {
            return com.pushsdk.a.d;
        }
        Application application = PddActivityThread.getApplication();
        boolean z = false;
        try {
            int[] appWidgetIds = AppWidgetManager.getInstance(application).getAppWidgetIds(new ComponentName(application, cls));
            if (appWidgetIds != null) {
                if (appWidgetIds.length > 0) {
                    z = true;
                }
            }
        } catch (Exception e) {
            Logger.e("wjt_StatusManager", e);
        }
        if (z) {
            return "installed";
        }
        int componentEnabledSetting = application.getPackageManager().getComponentEnabledSetting(new ComponentName(application, cls.getName()));
        if (componentEnabledSetting != 1 && componentEnabledSetting != 0) {
            return "disable";
        }
        return "enable";
    }

    public static void a() {
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "StatusManager#widgetOp", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.subscribe.e.1
            @Override // java.lang.Runnable
            public void run() {
                e.b();
            }
        });
    }

    static List<a> d() {
        return f();
    }

    public static b e() {
        Collection<StubInfo> c = com.xunmeng.pinduoduo.app_widget.stub.e.c();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        for (StubInfo stubInfo : c) {
            if (stubInfo != null && stubInfo.getClz() != null) {
                String g = g(stubInfo.getClz());
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("installed", g)) {
                    linkedList.add(stubInfo);
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("enable", g)) {
                    linkedList2.add(stubInfo);
                }
            }
        }
        if (linkedList2.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072mm", "0");
        }
        b bVar = new b();
        bVar.d(linkedList2);
        bVar.b(linkedList);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f8069a;
        private String l;
        private String m;
        private int n;
        private long o;

        public void e(String str) {
            this.l = str;
        }

        public void f(String str) {
            this.m = str;
        }

        public void g(boolean z) {
            this.f8069a = z;
        }

        public void i(int i) {
            this.n = i;
        }

        public void k(long j) {
            this.o = j;
        }

        a() {
        }

        public String b() {
            return this.l;
        }

        public String c() {
            return this.m;
        }

        public boolean d() {
            return this.f8069a;
        }

        public int h() {
            return this.n;
        }

        public long j() {
            return this.o;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b {
        private List<StubInfo> e;
        private List<StubInfo> f;

        public void b(List<StubInfo> list) {
            this.e = list;
        }

        public void d(List<StubInfo> list) {
            this.f = list;
        }

        public List<StubInfo> a() {
            return this.e;
        }

        public List<StubInfo> c() {
            return this.f;
        }
    }
}
