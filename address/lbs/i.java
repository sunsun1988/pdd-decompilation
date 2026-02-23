package com.xunmeng.pinduoduo.address.lbs;

import android.app.Activity;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.address.lbs.a.b;
import com.xunmeng.pinduoduo.address.lbs.c.b;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.location_api.f f6132a;
    public boolean b;
    private boolean o;
    private final com.xunmeng.pinduoduo.address.lbs.location.e q;
    private com.xunmeng.pinduoduo.address.lbs.a.b p = new com.xunmeng.pinduoduo.address.lbs.a.b();
    long c = 0;

    public void e() {
        f(false);
    }

    public void h(Location location) {
        i(location, 0);
    }

    public static void j(final CMTCallback<JSONObject> cMTCallback, final Exception exc) {
        if (cMTCallback != null) {
            ThreadPool.getInstance().uiTask(ThreadBiz.HX, "LocationModel#callbackFail", new Runnable(cMTCallback, exc) { // from class: com.xunmeng.pinduoduo.address.lbs.l

                /* renamed from: a  reason: collision with root package name */
                private final CMTCallback f6144a;
                private final Exception b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6144a.onFailure(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6144a = cMTCallback;
                    this.b = exc;
                }
            });
        }
    }

    private void s(Location location, JSONObject jSONObject, int i) throws JSONException {
        boolean z;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("lng", String.valueOf(location.getLongitude()));
        jSONObject2.put("lat", String.valueOf(location.getLatitude()));
        jSONObject2.put("coordinate_type", 1);
        jSONObject2.put("accuracy", String.valueOf(location.getAccuracy()));
        jSONObject.put("location", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("app_version", com.aimi.android.common.build.a.g);
        jSONObject3.put("os_version", Build.VERSION.SDK_INT);
        jSONObject3.put("model", Build.MODEL);
        jSONObject3.put("platform", "Android");
        jSONObject3.put("longitude", location.getLongitude());
        jSONObject3.put("latitude", location.getLatitude());
        jSONObject3.put("horizontal_accuracy", location.getAccuracy());
        if (Build.VERSION.SDK_INT >= 26) {
            jSONObject3.put("vertical_accuracy", location.getVerticalAccuracyMeters());
        }
        jSONObject3.put("altitude", location.getAltitude());
        jSONObject3.put("speed", location.getSpeed());
        jSONObject3.put("provider", location.getProvider());
        jSONObject3.put("location_time", location.getTime());
        if (i != 3 && i != 5) {
            z = true;
        } else {
            z = false;
        }
        jSONObject3.put("is_cache", z);
        jSONObject.put("location_extra_info", jSONObject3);
        if (h.p() && com.xunmeng.pinduoduo.aop_defensor.l.R("/api/ptolemeaus/location/report", this.f6132a.b())) {
            jSONObject.put("station_info", com.xunmeng.pinduoduo.address.lbs.location_net_service.a.b(true, 100, this.q));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public /* synthetic */ void m() {
        this.f6132a.E().onResponseSuccess(0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public /* synthetic */ void l() {
        this.f6132a.E().g();
    }

    public void d() {
        com.xunmeng.pinduoduo.address.lbs.b.c.c(0, this.f6132a, k());
        if (TextUtils.isEmpty(this.f6132a.b())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Ob", "0");
            com.xunmeng.pinduoduo.address.lbs.b.c.c(1, this.f6132a, k());
            this.f6132a.E().i();
        } else if (!r(this.f6132a.b())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071OD", "0");
            if (!this.f6132a.j()) {
                ThreadPool.getInstance().computeTask(ThreadBiz.HX, "LocationModel#checkUrl", new Runnable() { // from class: com.xunmeng.pinduoduo.address.lbs.i.1
                    @Override // java.lang.Runnable
                    public void run() {
                        i.this.h(null);
                    }
                });
                return;
            }
            this.f6132a.E().i();
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071OE", "0");
            com.xunmeng.pinduoduo.address.lbs.b.c.c(1, this.f6132a, k());
            if (h.c()) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "url_path", this.f6132a.b());
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "bus_payload", String.valueOf(this.f6132a.C()));
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "location_required", String.valueOf(this.f6132a.j()));
                a.C0599a g = com.xunmeng.pinduoduo.common.track.a.a().e(30119).b(true).d(1).f("url path not config").g(hashMap);
                if (g != null) {
                    g.l();
                }
            }
        } else {
            f(true);
        }
    }

    public void f(boolean z) {
        if (!z) {
            com.xunmeng.pinduoduo.address.lbs.b.c.c(0, this.f6132a, k());
        }
        Object d = this.f6132a.d("quietMode");
        if ((d instanceof Boolean) && p.g((Boolean) d)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071OF", "0");
            if (com.xunmeng.pinduoduo.address.lbs.location.a.k(k())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071OG", "0");
                g();
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071OH", "0");
            this.f6132a.E().e();
            com.xunmeng.pinduoduo.address.lbs.b.c.c(4, this.f6132a, k());
            return;
        }
        this.p.p(this.f6132a.l()).y(this.f6132a.k()).x(this.f6132a.i()).q(this.f6132a.t()).r(this.f6132a.u()).s(this.f6132a.v()).t(this.f6132a.w()).u(this.f6132a.x()).v(this.f6132a.y()).w(this.f6132a.z()).z(this.f6132a.h()).o(k()).B(this.f6132a.A()).A(new b.a() { // from class: com.xunmeng.pinduoduo.address.lbs.i.2
            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void e(boolean z2, boolean z3, boolean z4, int i) {
                if (z3) {
                    i.this.b = true;
                    ThreadPool.getInstance().computeTask(ThreadBiz.HX, "LocationModel#requestPermission_grant_succ", new Runnable() { // from class: com.xunmeng.pinduoduo.address.lbs.i.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            i.this.g();
                        }
                    });
                    return;
                }
                if (!z4) {
                    ThreadPool.getInstance().computeTask(ThreadBiz.HX, "LocationModel#requestPermission_grant_failed", new Runnable() { // from class: com.xunmeng.pinduoduo.address.lbs.i.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            i.this.h(null);
                        }
                    });
                } else {
                    i.j(i.this.f6132a.E(), null);
                }
                com.xunmeng.pinduoduo.address.lbs.b.c.c(i, i.this.f6132a, i.this.k());
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void f() {
                i.this.f6132a.E().f(3);
                com.xunmeng.pinduoduo.address.lbs.b.c.c(3, i.this.f6132a, i.this.k());
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void g() {
                i.this.f6132a.E().e();
                com.xunmeng.pinduoduo.address.lbs.b.c.c(4, i.this.f6132a, i.this.k());
            }

            @Override // com.xunmeng.pinduoduo.address.lbs.a.b.a
            public void h() {
                i.this.f6132a.E().h(3);
                com.xunmeng.pinduoduo.address.lbs.b.c.c(5, i.this.f6132a, i.this.k());
            }
        });
        this.p.C();
    }

    public void i(Location location, int i) {
        JSONObject jSONObject;
        if (this.c > 0) {
            com.xunmeng.pinduoduo.address.lbs.b.c.j(100, p.c(TimeStamp.getRealLocalTime()) - this.c, location, this.f6132a, k());
        }
        if (this.o) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071P5", "0");
            return;
        }
        this.o = true;
        if (location == null && this.f6132a.j()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071P6", "0");
            ThreadPool.getInstance().uiTask(ThreadBiz.HX, "LocationModel#requestApi#locationNull", new Runnable(this) { // from class: com.xunmeng.pinduoduo.address.lbs.j

                /* renamed from: a  reason: collision with root package name */
                private final i f6142a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6142a.l();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6142a = this;
                }
            });
        } else if (this.f6132a.a() == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071P7", "0");
            ThreadPool.getInstance().uiTask(ThreadBiz.HX, "LocationModel#requestApi#perfetch", new Runnable(this) { // from class: com.xunmeng.pinduoduo.address.lbs.k

                /* renamed from: a  reason: collision with root package name */
                private final i f6143a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6143a.m();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6143a = this;
                }
            });
        } else {
            JSONObject C = this.f6132a.C();
            if (C == null) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(C.toString());
                } catch (Exception e) {
                    Logger.e("Pdd.LocationModel", e);
                    jSONObject = new JSONObject();
                }
            }
            if (location != null) {
                try {
                    s(location, jSONObject, i);
                } catch (JSONException e2) {
                    Logger.e("Pdd.LocationModel", e2);
                    j(this.f6132a.E(), new Exception("requestApi handle json exception"));
                    return;
                }
            }
            try {
                String jSONObject2 = jSONObject.toString();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Pu\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.m(jSONObject2)));
                HttpCall.Builder header = HttpCall.get().method("post").header(com.xunmeng.pinduoduo.aj.c.b());
                HttpCall.Builder params = header.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b) + this.f6132a.b()).params(jSONObject2);
                if (h.u() && this.f6132a.s() > 0) {
                    params.requestTimeout(this.f6132a.s());
                }
                params.callback(this.f6132a.E()).build().execute();
            } catch (Exception e3) {
                Logger.e("Pdd.LocationModel", e3);
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "exception", Log.getStackTraceString(e3));
                a.C0599a g = com.xunmeng.pinduoduo.common.track.a.a().e(30119).b(true).d(4).f("request api param exception").g(hashMap);
                if (g != null) {
                    g.l();
                }
                com.xunmeng.pinduoduo.address.lbs.b.c.c(2, this.f6132a, k());
                j(this.f6132a.E(), new Exception("requestApi params.toString exception"));
            }
        }
    }

    public String k() {
        String str;
        JSONObject optJSONObject;
        JSONObject C = this.f6132a.C();
        if (C != null && (optJSONObject = C.optJSONObject("payload")) != null) {
            str = optJSONObject.optString(BaseFragment.EXTRA_KEY_SCENE);
            if (TextUtils.isEmpty(str)) {
                str = optJSONObject.optString("pageSn");
            }
        } else {
            str = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str)) {
            Activity g = com.xunmeng.pinduoduo.util.a.f().g();
            if (g instanceof com.aimi.android.common.interfaces.c) {
                return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(((com.aimi.android.common.interfaces.c) g).getPageContext(), "page_sn");
            }
            return str;
        }
        return str;
    }

    public i(com.xunmeng.pinduoduo.location_api.f fVar, String str) {
        this.f6132a = fVar;
        this.q = new com.xunmeng.pinduoduo.address.lbs.location.e(str, k());
        Logger.logI("Pdd.LocationModel", "LocationModel.location config:" + this.f6132a.toString(), "0");
    }

    private boolean r(String str) {
        String a2 = h.a();
        Logger.logI("Pdd.LocationModel", "urlEnable.url_white_list:" + a2, "0");
        if (TextUtils.isEmpty(a2)) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(JSONFormatUtils.fromJson2List(a2, String.class));
        while (V.hasNext()) {
            if (str.contains((String) V.next())) {
                return true;
            }
        }
        return false;
    }

    public void g() {
        this.c = p.c(TimeStamp.getRealLocalTime());
        new com.xunmeng.pinduoduo.address.lbs.c.b(this.f6132a, k(), this.q, new b.a() { // from class: com.xunmeng.pinduoduo.address.lbs.i.3
            @Override // com.xunmeng.pinduoduo.address.lbs.c.b.a
            public void d(final Location location, boolean z, boolean z2, final int i) {
                ThreadPool.getInstance().computeTask(ThreadBiz.HX, "LocationModel#requestLocation", new Runnable() { // from class: com.xunmeng.pinduoduo.address.lbs.i.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        i.this.i(location, i);
                    }
                });
            }
        }).f();
    }
}
