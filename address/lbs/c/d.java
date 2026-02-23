package com.xunmeng.pinduoduo.address.lbs.c;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.address.lbs.c.d;
import com.xunmeng.pinduoduo.address.lbs.location.c_1;
import com.xunmeng.pinduoduo.address.lbs.location_net_service.b;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static final PddHandler f6109a = ThreadPool.getInstance().newHandler(ThreadBiz.HX, ThreadPool.getInstance().obtainSubBizHandlerThread(SubThreadBiz.Location).getLooper());
    public String b;
    public Location c;
    public Map<String, String> d;
    public Map<String, String> e;
    public boolean f;
    private LocationManager q;
    private a r;
    private double s;
    private int t;
    private Location u;
    private final com.xunmeng.pinduoduo.address.lbs.location.e v;
    private boolean w;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.address.lbs.c.d$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass3 implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f6111a;

        AnonymousClass3(long j) {
            this.f6111a = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public /* synthetic */ void e(Location location) {
            d.this.k(location);
        }

        @Override // com.xunmeng.pinduoduo.address.lbs.location_net_service.b.a
        public void c(final Location location) {
            com.xunmeng.pinduoduo.address.lbs.b.c.a(306, d.this.b);
            if (d.this.f) {
                d dVar = d.this;
                dVar.j(this.f6111a, location, dVar.e);
            }
            d.f6109a.post("LocationMgr#requestNetLocation", new Runnable(this, location) { // from class: com.xunmeng.pinduoduo.address.lbs.c.j

                /* renamed from: a  reason: collision with root package name */
                private final d.AnonymousClass3 f6117a;
                private final Location b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6117a.e(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6117a = this;
                    this.b = location;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.address.lbs.location_net_service.b.a
        public void d() {
            com.xunmeng.pinduoduo.address.lbs.b.c.a(307, d.this.b);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void d(Location location, Map<String, String> map);

        void e(int i, Map<String, String> map);
    }

    public static void g(final long j, final double d, final String str, final int i, final com.xunmeng.pinduoduo.address.lbs.location.e eVar, final a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071PO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Double.valueOf(d), str);
        f6109a.post("LocationMgr#getLocation", new Runnable(d, str, aVar, i, eVar, j) { // from class: com.xunmeng.pinduoduo.address.lbs.c.e

            /* renamed from: a  reason: collision with root package name */
            private final double f6112a;
            private final String b;
            private final d.a c;
            private final int d;
            private final com.xunmeng.pinduoduo.address.lbs.location.e e;
            private final long f;

            @Override // java.lang.Runnable
            public void run() {
                d.E(this.f6112a, this.b, this.c, this.d, this.e, this.f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6112a = d;
                this.b = str;
                this.c = aVar;
                this.d = i;
                this.e = eVar;
                this.f = j;
            }
        });
    }

    private void z(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Sf\u0005\u0007%s\u0005\u0007%s", "0", this.c, this.u);
        com.xunmeng.pinduoduo.address.lbs.location_net_service.a.a(this.c, str, this.v);
        if (this.u != null) {
            com.xunmeng.pinduoduo.address.lbs.c.a.b().d(new c_1(this.u, com.xunmeng.pinduoduo.address.lbs.location.a.e(this.d), this.v, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public /* synthetic */ void m(LocationListener locationListener) {
        boolean z;
        try {
            c.b(this.q, locationListener);
        } catch (Exception e) {
            Logger.logI("Pdd.LocationMgr", "removeUpdates err:" + e, "0");
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder();
        sb.append(com.pushsdk.a.d);
        if (this.c != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        l.I(hashMap, "has_location", sb.toString());
        z(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public /* synthetic */ void l() {
        if (this.r == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Sq", "0");
        } else {
            y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public /* synthetic */ void n() {
        int i;
        if (this.r == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071SU", "0");
            return;
        }
        Location location = this.u;
        if (location != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071SV\u0005\u0007%s", "0", location);
            this.r.d(this.u, this.d);
            if (this.f) {
                com.xunmeng.pinduoduo.address.lbs.b.c.b(this.u, this.e);
            }
            if (com.xunmeng.pinduoduo.address.lbs.location_net_service.b.d(this.u)) {
                i = 204;
            } else {
                i = 203;
            }
            com.xunmeng.pinduoduo.address.lbs.b.c.a(i, this.b);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Tb", "0");
            this.r.e(-2, this.d);
        }
        this.r = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D(com.xunmeng.pinduoduo.address.lbs.location.e eVar) {
        new d(eVar).x(VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void E(double d, String str, a aVar, int i, com.xunmeng.pinduoduo.address.lbs.location.e eVar, long j) {
        new d(d, str, aVar, i, eVar).x(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void x(long r21) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.address.lbs.c.d.x(long):void");
    }

    private void y() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071RP", "0");
        com.xunmeng.pinduoduo.address.lbs.b.c.a(305, this.b);
        com.xunmeng.pinduoduo.address.lbs.location_net_service.b.a(new AnonymousClass3(p.c(TimeStamp.getRealLocalTime())), this.b, this.v);
    }

    public void j(long j, Location location, Map<String, String> map) {
        if (this.w && !TextUtils.isEmpty(location.getProvider())) {
            String provider = location.getProvider();
            String str = provider + "_accuracy";
            if (((String) l.h(map, str)) == null) {
                l.I(map, provider + "_accuracy", Long.toString(Float.valueOf(location.getAccuracy()).longValue()));
                l.I(map, provider + "_ll", location.getLongitude() + "," + location.getLatitude());
                StringBuilder sb = new StringBuilder();
                sb.append(provider);
                sb.append("_cost");
                l.I(map, sb.toString(), Long.toString(p.c(TimeStamp.getRealLocalTime()) - j));
            } else {
                float c = com.xunmeng.pinduoduo.basekit.commonutil.b.c((String) l.h(map, str));
                if (location.getAccuracy() != 0.0f && location.getAccuracy() <= c) {
                    l.I(map, provider + "_accuracy", Float.toString(location.getAccuracy()));
                    l.I(map, provider + "_ll", location.getLongitude() + "," + location.getLatitude());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(provider);
                    sb2.append("_cost");
                    l.I(map, sb2.toString(), Long.toString(p.c(TimeStamp.getRealLocalTime()) - j));
                }
            }
            l.I(map, provider + "_succeed", "1");
        }
    }

    public void k(Location location) {
        int i;
        if (this.u == null || com.xunmeng.pinduoduo.address.lbs.location.a.m(location.getAccuracy(), this.u.getAccuracy())) {
            this.u = location;
            com.xunmeng.pinduoduo.address.lbs.c.a.b().e(this.u);
        }
        synchronized (this) {
            if (this.f && location.getAccuracy() <= this.s) {
                com.xunmeng.pinduoduo.address.lbs.b.c.b(location, this.e);
            }
            if (this.r != null && location.getAccuracy() <= this.s) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071S0\u0005\u0007%s", "0", location);
                this.r.d(location, this.d);
                this.r = null;
                if (com.xunmeng.pinduoduo.address.lbs.location_net_service.b.d(this.u)) {
                    i = 202;
                } else {
                    i = 201;
                }
                com.xunmeng.pinduoduo.address.lbs.b.c.a(i, this.b);
            }
        }
    }

    private d(double d, String str, a aVar, int i, com.xunmeng.pinduoduo.address.lbs.location.e eVar) {
        this(eVar);
        this.b = str;
        this.s = d;
        this.r = aVar;
        if (i <= -1) {
            this.t = com.xunmeng.pinduoduo.address.lbs.h.k();
        } else {
            this.t = i;
        }
    }

    private d(com.xunmeng.pinduoduo.address.lbs.location.e eVar) {
        this.d = new HashMap();
        this.e = new ConcurrentHashMap();
        this.w = com.xunmeng.pinduoduo.address.lbs.h.J();
        this.f = com.xunmeng.pinduoduo.address.lbs.h.O();
        this.v = eVar;
        try {
            this.q = (LocationManager) NewBaseApplication.c().getSystemService("location");
        } catch (Exception e) {
            Logger.logE("Pdd.LocationMgr", "LocationMgr init err:" + e.toString(), "0");
        }
    }

    public static void h(String str) {
        JSONArray d;
        if (com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            long g = com.xunmeng.pinduoduo.address.lbs.c.a.b().g();
            long g2 = com.xunmeng.pinduoduo.address.lbs.h.g();
            long c = p.c(TimeStamp.getRealLocalTime()) - g;
            Object[] objArr = new Object[3];
            boolean z = false;
            objArr[0] = Long.valueOf(c);
            objArr[1] = Long.valueOf(g2);
            if (c <= g2) {
                z = true;
            }
            objArr[2] = Boolean.valueOf(z);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Q1\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            if (c > g2) {
                i(new com.xunmeng.pinduoduo.address.lbs.location.e("OnAppFront#" + str, str));
            }
            if (com.xunmeng.pinduoduo.address.lbs.h.M()) {
                ThreadPool.getInstance().delayTask(ThreadBiz.HX, "getLocationOnAppFront#scanWifi", new Runnable() { // from class: com.xunmeng.pinduoduo.address.lbs.c.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        JSONArray d2;
                        if (com.xunmeng.pinduoduo.address.lbs.h.z() && com.xunmeng.pinduoduo.address.lbs.location.a.d == 0 && (d2 = com.xunmeng.pinduoduo.secure.a.a().d()) != null && d2.length() == 0) {
                            com.xunmeng.pinduoduo.address.lbs.location.a.g(NewBaseApplication.getContext(), null, "report_scene");
                        }
                    }
                }, 12000L);
            } else if (com.xunmeng.pinduoduo.address.lbs.h.z() && com.xunmeng.pinduoduo.address.lbs.location.a.d == 0 && (d = com.xunmeng.pinduoduo.secure.a.a().d()) != null && d.length() == 0) {
                com.xunmeng.pinduoduo.address.lbs.location.a.g(NewBaseApplication.getContext(), null, "report_scene");
            }
        }
    }

    public static void i(final com.xunmeng.pinduoduo.address.lbs.location.e eVar) {
        if (com.xunmeng.pinduoduo.address.lbs.h.P()) {
            if (!com.xunmeng.pinduoduo.address.lbs.e.c(eVar.f6152a, 3)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Qm", "0");
                return;
            }
        } else if (PmmCheckPermission.needRequestPermissionPmm(NewBaseApplication.c(), "com.xunmeng.pinduoduo.address.lbs.location_internal.d_1", "a", "android.permission.ACCESS_FINE_LOCATION") && PmmCheckPermission.needRequestPermissionPmm(NewBaseApplication.c(), "com.xunmeng.pinduoduo.address.lbs.location_internal.d_1", "a", "android.permission.ACCESS_COARSE_LOCATION")) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Qz", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071QA", "0");
        f6109a.post("LocationMgr#getLocation#changeToFront", new Runnable(eVar) { // from class: com.xunmeng.pinduoduo.address.lbs.c.f

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.address.lbs.location.e f6113a;

            @Override // java.lang.Runnable
            public void run() {
                d.D(this.f6113a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6113a = eVar;
            }
        });
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static abstract class b implements LocationListener {
        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        private b() {
        }
    }
}
