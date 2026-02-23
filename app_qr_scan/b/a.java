package com.xunmeng.pinduoduo.app_qr_scan.b;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_qr_scan.c.o;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.pddxing.reader.MultiFormatReader;
import com.xunmeng.pinduoduo.qrcode.api.QRCodeService;
import com.xunmeng.pinduoduo.qrcode.api.b;
import com.xunmeng.pinduoduo.qrcode.api.d;
import com.xunmeng.router.Router;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f7736a;
    private static boolean p;
    private final b n;
    private static final boolean q = o.c();
    static boolean b = false;
    private final String l = "Pdd.DecodeManager";
    private final String o = "pxing_android";
    private final QRCodeService m = (QRCodeService) Router.build("router_qrcode_service").getModuleService(QRCodeService.class);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_qr_scan.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    static class C0417a {
        private long b = System.currentTimeMillis();
        private long c;

        C0417a() {
        }

        public void a(boolean z) {
            long j;
            long currentTimeMillis = System.currentTimeMillis();
            this.c = currentTimeMillis;
            long j2 = currentTimeMillis - this.b;
            HashMap hashMap = new HashMap();
            l.I(hashMap, "ts_so_fetch", Long.valueOf(j2));
            if (z) {
                j = 1;
            } else {
                j = 0;
            }
            l.I(hashMap, "so_fetch_result", Long.valueOf(j));
            ITracker.PMMReport().customReport(new c.a().q(10184L).o(hashMap).v());
        }
    }

    public void c(Bitmap bitmap) {
        if (q) {
            d(bitmap);
        } else {
            f(bitmap);
        }
    }

    public d g(Bitmap bitmap) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072fQ", "0");
        j();
        if (k()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072fV", "0");
            return this.m.scanImage(((b.C0801b) new b.C0801b().a(bitmap)).b());
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072gt", "0");
        return null;
    }

    public void i() {
        long j;
        HashMap hashMap = new HashMap();
        long j2 = 1;
        if (p) {
            j = 1;
        } else {
            j = 0;
        }
        l.I(hashMap, "loaded_on_destroy", Long.valueOf(j));
        if (!f7736a) {
            j2 = 0;
        }
        l.I(hashMap, "tryLoading_on_destroy", Long.valueOf(j2));
        ITracker.PMMReport().customReport(new c.a().q(10184L).o(hashMap).v());
    }

    protected void j() {
        if (!p && !f7736a) {
            try {
                f7736a = true;
                com.xunmeng.pinduoduo.dynamic_so.d.k(Arrays.asList("pxing_android"), new d.a() { // from class: com.xunmeng.pinduoduo.app_qr_scan.b.a.1

                    /* renamed from: a  reason: collision with root package name */
                    C0417a f7737a = new C0417a();

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onFailed(String str, String str2) {
                        a.f7736a = false;
                        this.f7737a.a(false);
                        Logger.logE("Pdd.DecodeManager", str + " " + str2, "0");
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onReady(String str) {
                        a.f7736a = false;
                        this.f7737a.a(true);
                        Logger.logI("Pdd.DecodeManager", "ready " + str, "0");
                        a.this.k();
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onLocalSoCheckEnd(boolean z, List list) {
                        v.a(this, z, list);
                    }
                }, "image_search", true, true);
            } catch (Throwable th) {
                Logger.e("Pdd.DecodeManager", th);
            }
        }
    }

    protected boolean k() {
        long j;
        if (p) {
            return true;
        }
        try {
            aa.a("c++_shared");
            aa.a("pxing_android");
            p = true;
        } catch (Throwable th) {
            Logger.e("Pdd.DecodeManager", th);
            p = false;
        }
        if (!b) {
            b = true;
            HashMap hashMap = new HashMap();
            if (p) {
                j = 1;
            } else {
                j = 0;
            }
            l.I(hashMap, "first_load_result", Long.valueOf(j));
            ITracker.PMMReport().customReport(new c.a().q(10184L).o(hashMap).v());
        }
        return p;
    }

    public a(b bVar) {
        this.n = bVar;
        if (q) {
            com.xunmeng.pinduoduo.pddxing.a.b.b();
        } else {
            j();
        }
    }

    public void d(Bitmap bitmap) {
        h(e(bitmap), bitmap);
    }

    public com.xunmeng.pinduoduo.qrcode.api.d e(Bitmap bitmap) {
        com.xunmeng.pinduoduo.pddxing.a.b.b();
        if (o.c() && com.xunmeng.pinduoduo.pddxing.a.b.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072fe", "0");
            try {
                List<Integer> a2 = com.xunmeng.pinduoduo.qrcode.api.a.a();
                a2.add(11);
                return new MultiFormatReader().a(bitmap, com.xunmeng.pinduoduo.pddxing.a.a.b(a2));
            } catch (Throwable unused) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072fP", "0");
                return g(bitmap);
            }
        }
        return g(bitmap);
    }

    public void f(Bitmap bitmap) {
        h(g(bitmap), bitmap);
    }

    public void h(com.xunmeng.pinduoduo.qrcode.api.d dVar, Bitmap bitmap) {
        com.xunmeng.pinduoduo.basekit.util.d.j(bitmap);
        if (dVar != null && !TextUtils.isEmpty(dVar.b)) {
            Log.i("Pdd.DecodeManager", "Scan decode succeed " + dVar.b);
            this.n.b(dVar, false);
            return;
        }
        Log.i("Pdd.DecodeManager", "Scan decode failed.");
        this.n.c();
    }
}
