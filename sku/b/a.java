package com.xunmeng.pinduoduo.sku.b;

import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20877a;
    private ViewTreeObserver.OnDrawListener C;
    private View.OnLayoutChangeListener D;
    private long w;
    private long r = 10003;
    private final String s = "pageName";
    private Map<String, String> t = new HashMap();
    private Map<String, Float> u = new HashMap();
    private Map<String, Float> v = new HashMap();
    private boolean x = false;
    private boolean y = false;
    private boolean z = false;
    private boolean A = false;
    private boolean B = false;
    public boolean b = false;

    private ViewTreeObserver.OnDrawListener E() {
        e c = d.c(new Object[0], this, f20877a, false, 12091);
        if (c.f1422a) {
            return (ViewTreeObserver.OnDrawListener) c.b;
        }
        if (this.C == null) {
            this.C = new ViewTreeObserver.OnDrawListener(this) { // from class: com.xunmeng.pinduoduo.sku.b.b

                /* renamed from: a  reason: collision with root package name */
                private final a f20878a;

                @Override // android.view.ViewTreeObserver.OnDrawListener
                public void onDraw() {
                    this.f20878a.q();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20878a = this;
                }
            };
        }
        return this.C;
    }

    private View.OnLayoutChangeListener F() {
        e c = d.c(new Object[0], this, f20877a, false, 12092);
        if (c.f1422a) {
            return (View.OnLayoutChangeListener) c.b;
        }
        if (this.D == null) {
            this.D = new View.OnLayoutChangeListener(this) { // from class: com.xunmeng.pinduoduo.sku.b.c

                /* renamed from: a  reason: collision with root package name */
                private final a f20879a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20879a = this;
                }

                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    this.f20879a.p(view, i, i2, i3, i4, i5, i6, i7, i8);
                }
            };
        }
        return this.D;
    }

    public void c(String str) {
        if (d.c(new Object[]{str}, this, f20877a, false, 12070).f1422a) {
            return;
        }
        l.I(this.t, "pageName", str);
    }

    public a d() {
        e c = d.c(new Object[0], this, f20877a, false, 12072);
        if (c.f1422a) {
            return (a) c.b;
        }
        this.w = SystemClock.elapsedRealtime();
        l.I(this.u, "start_try_2_show", Float.valueOf(0.0f));
        l.I(this.v, "unified_router", Float.valueOf(0.0f));
        return this;
    }

    public a e() {
        e c = d.c(new Object[0], this, f20877a, false, 12074);
        if (c.f1422a) {
            return (a) c.b;
        }
        l.I(this.u, "start_init_windows", Float.valueOf((float) (SystemClock.elapsedRealtime() - this.w)));
        return this;
    }

    public a f() {
        e c = d.c(new Object[0], this, f20877a, false, 12076);
        if (c.f1422a) {
            return (a) c.b;
        }
        l.I(this.u, "end_init_windows", Float.valueOf((float) (SystemClock.elapsedRealtime() - this.w)));
        return this;
    }

    public a g() {
        e c = d.c(new Object[0], this, f20877a, false, 12078);
        if (c.f1422a) {
            return (a) c.b;
        }
        l.I(this.u, "start_show_time", Float.valueOf((float) (SystemClock.elapsedRealtime() - this.w)));
        return this;
    }

    public a h() {
        e c = d.c(new Object[0], this, f20877a, false, 12079);
        if (c.f1422a) {
            return (a) c.b;
        }
        Float f = (Float) l.h(this.u, "start_request");
        if (f == null || p.d(f) == 0.0f) {
            l.I(this.u, "start_request", Float.valueOf((float) (SystemClock.elapsedRealtime() - this.w)));
        }
        return this;
    }

    public a i() {
        e c = d.c(new Object[0], this, f20877a, false, 12081);
        if (c.f1422a) {
            return (a) c.b;
        }
        Float f = (Float) l.h(this.u, "end_request");
        if (f == null || p.d(f) == 0.0f) {
            l.I(this.u, "end_request", Float.valueOf((float) (SystemClock.elapsedRealtime() - this.w)));
        }
        return this;
    }

    public a j() {
        e c = d.c(new Object[0], this, f20877a, false, 12083);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (this.B) {
            return this;
        }
        this.B = true;
        l.I(this.u, "no_pic_v2", Float.valueOf((float) (SystemClock.elapsedRealtime() - this.w)));
        return this;
    }

    public a k() {
        e c = d.c(new Object[0], this, f20877a, false, 12085);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (this.A) {
            return this;
        }
        this.A = true;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        l.I(this.u, "no_pic", Float.valueOf((float) (elapsedRealtime - this.w)));
        l.I(this.v, "end_render_without_image", Float.valueOf((float) (elapsedRealtime - this.w)));
        return this;
    }

    public a l() {
        e c = d.c(new Object[0], this, f20877a, false, 12086);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (this.y) {
            return this;
        }
        this.y = true;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        l.I(this.u, "has_pic", Float.valueOf((float) (elapsedRealtime - this.w)));
        l.I(this.v, "end_render_with_image", Float.valueOf((float) (elapsedRealtime - this.w)));
        return this;
    }

    public a m(long j) {
        e c = d.c(new Object[]{new Long(j)}, this, f20877a, false, 22859);
        if (c.f1422a) {
            return (a) c.b;
        }
        l.I(this.u, "server_cost", Float.valueOf((float) j));
        return this;
    }

    public void n() {
        Object obj;
        if (!d.c(new Object[0], this, f20877a, false, 12087).f1422a && com.xunmeng.pinduoduo.sku.a.a.d() && !this.x && com.xunmeng.pinduoduo.sku.a.a.g() && this.y && this.z && this.B) {
            this.x = true;
            Map<String, String> map = this.t;
            String str = "1";
            if (this.b) {
                obj = "1";
            } else {
                obj = "0";
            }
            l.I(map, "no_pic_occasion_update", obj);
            Map<String, String> map2 = this.t;
            if (!com.xunmeng.pinduoduo.sku_service.util.a.i()) {
                str = "0";
            }
            l.I(map2, "preload", str);
            if (com.xunmeng.pinduoduo.sku_service.util.a.h()) {
                ITracker.PMMReport().customReport(new c.a().l(this.t).q(this.r).p(this.u).v());
            } else {
                com.aimi.android.common.cmt.a.a().C(this.r, this.t, this.u);
            }
            com.xunmeng.pinduoduo.app_apm_page.apm.page.d.d("10014", this.v, "goods_sku");
        }
    }

    public void o(View view, boolean z) {
        if (!d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, f20877a, false, 12090).f1422a && !this.z) {
            this.z = true;
            this.b = z;
            view.addOnLayoutChangeListener(F());
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    viewTreeObserver.addOnDrawListener(E());
                    return;
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074UQ", "0");
                    return;
                }
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074UR", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        k().n();
        view.removeOnLayoutChangeListener(this.D);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q() {
        j().n();
    }
}
