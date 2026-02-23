package com.xunmeng.pinduoduo.address.lbs.d;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.address.lbs.c.b;
import com.xunmeng.pinduoduo.address.lbs.d.c;
import com.xunmeng.pinduoduo.address.lbs.i;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.location_api.f;
import com.xunmeng.pinduoduo.location_api.j;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements LocationListener {
    private static c h;
    private long j = -1;
    private Map<Long, a> l = new HashMap();
    private long m = 0;
    private final LocationManager k = (LocationManager) NewBaseApplication.c().getSystemService("location");
    private int i = com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.apollo.a.l().y("location.navigate_report_interval", "30000"), StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT);

    private void p(String str, String str2, Location location) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Rv\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(BaseFragment.EXTRA_KEY_SCENE, "navigation");
            jSONObject.put("payload", jSONObject3);
            jSONObject2.put("navigation_scene", str);
            jSONObject2.put("navigation_id", str2);
            jSONObject.put("extra_info", jSONObject2);
        } catch (Exception unused) {
        }
        new i(f.a.e().n("/api/ptolemeaus/location/report").o(jSONObject).q(new j<JSONObject>() { // from class: com.xunmeng.pinduoduo.address.lbs.d.c.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject4) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qf\u0005\u0007%s", "0", jSONObject4);
            }
        }).E(), "navigation#reportUploadLocation").h(location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public /* synthetic */ void f(Location location, JSONObject jSONObject, int i, com.xunmeng.pinduoduo.location_api.a.a aVar) {
        e(location, jSONObject, i, aVar, false);
    }

    public void c(long j) {
        synchronized (this) {
            this.l.remove(Long.valueOf(j));
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071R1\u0005\u0007%s", "0", Integer.valueOf(l.M(this.l)), Long.valueOf(j));
        if (this.l.isEmpty()) {
            try {
                this.k.removeUpdates(this);
            } catch (Exception unused) {
            }
        }
    }

    public static c a() {
        if (h == null) {
            h = new c();
        }
        return h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public /* synthetic */ void g(a aVar, Location location) {
        p(aVar.f6123a, aVar.d, location);
    }

    public void b(String str, boolean z, long j, int i, String str2, com.xunmeng.pinduoduo.location_api.a.a aVar) {
        if (this.l.isEmpty()) {
            try {
                List<String> providers = this.k.getProviders(true);
                if (providers != null && providers.size() > 0) {
                    for (String str3 : providers) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qp\u0005\u0007%s", "0", str3);
                        com.xunmeng.pinduoduo.address.lbs.location.d.a(this.k, str3, 0L, 0.0f, this, str);
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00071Qq\u0005\u0007%s\u0005\u0007%s", "0", str3, str);
                    }
                }
            } catch (Exception unused) {
            }
        }
        a aVar2 = new a();
        aVar2.f6123a = str;
        aVar2.b = z;
        aVar2.c = i;
        aVar2.d = str2;
        aVar2.e = aVar;
        synchronized (this) {
            l.I(this.l, Long.valueOf(j), aVar2);
        }
        n(i, aVar, str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qx\u0005\u0007%s", "0", Integer.valueOf(l.M(this.l)), Long.valueOf(j));
    }

    public JSONObject d(Location location) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("accuracy", location.getAccuracy());
            jSONObject.put("course", location.getBearing());
            jSONObject.put("provider", location.getProvider());
            jSONObject.put("time", location.getTime());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public void e(Location location, JSONObject jSONObject, int i, com.xunmeng.pinduoduo.location_api.a.a aVar, boolean z) {
        try {
            jSONObject.put("coordinate_type", i);
            int i2 = 0;
            if (i == 3) {
                double[] h2 = com.xunmeng.pinduoduo.address.lbs.location.c.h(location.getLatitude(), location.getLongitude());
                jSONObject.put("latitude", l.e(h2, 0));
                jSONObject.put("longitude", l.e(h2, 1));
            } else {
                jSONObject.put("latitude", location.getLatitude());
                jSONObject.put("longitude", location.getLongitude());
            }
            if (z) {
                i2 = 1;
            }
            jSONObject.put("is_cache", i2);
            aVar.c(1, jSONObject);
        } catch (JSONException e) {
            Logger.logE("Pdd.LocationNavigateLocationMgr", "onSensorChanged json error:" + e, "0");
        }
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(final Location location) {
        boolean z;
        if (this.l.isEmpty()) {
            return;
        }
        location.setTime(p.c(TimeStamp.getRealLocalTime()));
        final JSONObject d = d(location);
        o(h.h("startNavigation lacation size:%s, callback:%s", Integer.valueOf(l.M(this.l)), d));
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.j;
        if (j != -1 && currentTimeMillis - j <= this.i) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.j = currentTimeMillis;
        }
        synchronized (this) {
            for (final a aVar : this.l.values()) {
                final int i = aVar.c;
                if (z && aVar.b) {
                    ThreadPool.getInstance().newWorkerHandler(ThreadBiz.HX).post("NavigateLocationMgr#reportUploadLocation", new Runnable(this, aVar, location) { // from class: com.xunmeng.pinduoduo.address.lbs.d.d

                        /* renamed from: a  reason: collision with root package name */
                        private final c f6124a;
                        private final c.a b;
                        private final Location c;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f6124a.g(this.b, this.c);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f6124a = this;
                            this.b = aVar;
                            this.c = location;
                        }
                    });
                }
                final com.xunmeng.pinduoduo.location_api.a.a aVar2 = aVar.e;
                ThreadPool.getInstance().newWorkerHandler(ThreadBiz.HX).post("NavigateLocationMgr#onLocationChanged", new Runnable(this, location, d, i, aVar2) { // from class: com.xunmeng.pinduoduo.address.lbs.d.e

                    /* renamed from: a  reason: collision with root package name */
                    private final c f6125a;
                    private final Location b;
                    private final JSONObject c;
                    private final int d;
                    private final com.xunmeng.pinduoduo.location_api.a.a e;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f6125a.f(this.b, this.c, this.d, this.e);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6125a = this;
                        this.b = location;
                        this.c = d;
                        this.d = i;
                        this.e = aVar2;
                    }
                });
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071PN\u0005\u0007%s", "0", location);
    }

    private c() {
    }

    private void n(final int i, final com.xunmeng.pinduoduo.location_api.a.a aVar, String str) {
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.apollo.a.l().y("location.navigate_timeout", "1000"));
        int a3 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.apollo.a.l().y("location.navigate_accuracy", "60"));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071QV\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(a2), Integer.valueOf(a3));
        new com.xunmeng.pinduoduo.address.lbs.c.b(f.a.e().l(a2).m(a3).p(false).E(), "navigation", new com.xunmeng.pinduoduo.address.lbs.location.e("navigation#firstGet", str), new b.a() { // from class: com.xunmeng.pinduoduo.address.lbs.d.c.1
            @Override // com.xunmeng.pinduoduo.address.lbs.c.b.a
            public void d(Location location, boolean z, boolean z2, int i2) {
                if (location == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qg", "0");
                    return;
                }
                boolean z3 = !z;
                JSONObject d = c.this.d(location);
                try {
                    d.put("status", i2);
                } catch (Exception unused) {
                }
                c.this.e(location, d, i, aVar, z3);
            }
        }).f();
    }

    private void o(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.m > 5000) {
            Logger.logI("Pdd.LocationNavigateLocationMgr", str, "0");
            this.m = currentTimeMillis;
        }
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f6123a;
        boolean b;
        int c;
        String d;
        com.xunmeng.pinduoduo.location_api.a.a e;

        private a() {
        }
    }
}
