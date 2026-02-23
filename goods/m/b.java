package com.xunmeng.pinduoduo.goods.m;

import android.app.Activity;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.b.h;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.util.page_time.f;
import com.xunmeng.pinduoduo.util.page_time.g;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16044a;
    private final WeakReference<Activity> C;
    private final com.xunmeng.pinduoduo.util.page_time.d D;
    private final Map<String, String> E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private long M;
    private long N;
    public long b;

    private void O() {
        if (!com.android.efix.d.c(new Object[0], this, f16044a, false, 7930).f1422a && !this.F && this.J && this.G && this.H && this.I) {
            this.F = true;
            this.D.i(this.E);
            this.D.A("goods_detail_scene");
            this.D.C();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073E1", "0");
            GoodsViewModel fromContext = GoodsViewModel.fromContext(this.C.get());
            if (fromContext != null) {
                fromContext.onSceneEvent(13);
            }
        }
    }

    public void A(String str, long j) {
        if (!com.android.efix.d.c(new Object[]{str, new Long(j)}, this, f16044a, false, 7928).f1422a && !this.F && !TextUtils.isEmpty(str) && j > 0) {
            this.D.z(str, j);
        }
    }

    public void B(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, f16044a, false, 7929).f1422a && !this.F && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            l.I(this.E, str, str2);
        }
    }

    public void d() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7897).f1422a) {
            return;
        }
        this.D.e();
    }

    public void e() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7899).f1422a) {
            return;
        }
        this.D.f();
    }

    public void f() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7900).f1422a) {
            return;
        }
        this.D.g();
    }

    public void g() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7901).f1422a) {
            return;
        }
        this.D.h();
    }

    public void h() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7902).f1422a) {
            return;
        }
        this.D.j();
    }

    public void i() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7903).f1422a) {
            return;
        }
        this.D.k();
    }

    public void j() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7904).f1422a) {
            return;
        }
        this.D.l();
    }

    public void k() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7906).f1422a) {
            return;
        }
        this.D.m();
    }

    public void l() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7907).f1422a || this.F) {
            return;
        }
        this.D.b();
    }

    public void m() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7908).f1422a || this.F) {
            return;
        }
        this.D.n();
    }

    public void n(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f16044a, false, 7910).f1422a || this.F) {
            return;
        }
        this.D.r(j);
    }

    public void o(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f16044a, false, 7911).f1422a || this.F) {
            return;
        }
        this.D.t(j);
    }

    public void p(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f16044a, false, 7913).f1422a || this.F) {
            return;
        }
        this.D.u(j);
    }

    public void q(Map<String, Long> map) {
        if (!com.android.efix.d.c(new Object[]{map}, this, f16044a, false, 7914).f1422a && !this.F && map != null) {
            this.D.w(map);
        }
    }

    public void r() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7915).f1422a || this.F) {
            return;
        }
        this.M = SystemClock.elapsedRealtime();
        this.D.c();
    }

    public void s() {
        if (com.android.efix.d.c(new Object[0], this, f16044a, false, 7916).f1422a || this.F) {
            return;
        }
        this.D.d();
    }

    public void t() {
        if (!com.android.efix.d.c(new Object[0], this, f16044a, false, 7918).f1422a && !this.J) {
            this.J = true;
            this.N = SystemClock.elapsedRealtime();
            this.D.o();
            O();
        }
    }

    public void u() {
        h hVar;
        long j;
        if (!com.android.efix.d.c(new Object[0], this, f16044a, false, 7919).f1422a && !this.G) {
            this.G = true;
            this.D.p();
            O();
            Activity activity = this.C.get();
            if (j.cF() && (activity instanceof BaseActivity)) {
                Fragment currentFragment = ((BaseActivity) activity).currentFragment();
                if (currentFragment instanceof ProductDetailFragment) {
                    hVar = ((ProductDetailFragment) currentFragment).Z();
                } else {
                    hVar = null;
                }
                if (hVar != null) {
                    Map<String, Long> o = hVar.o();
                    l.I(o, "base_line", Long.valueOf(this.b));
                    l.I(o, "request_end", Long.valueOf(this.M - this.b));
                    l.I(o, "render_end", Long.valueOf(this.N - this.b));
                    l.I(o, "no_pic", Long.valueOf(SystemClock.elapsedRealtime() - this.b));
                    if (j.cE()) {
                        j = 1;
                    } else {
                        j = 0;
                    }
                    l.I(o, "opt_group", Long.valueOf(j));
                    com.xunmeng.pinduoduo.goods.m.a.b.d("record section", o);
                    hVar.j = true;
                }
            }
        }
    }

    public void v() {
        if (!com.android.efix.d.c(new Object[0], this, f16044a, false, 7921).f1422a && !this.H) {
            this.H = true;
            this.D.q();
            O();
        }
    }

    public void w() {
        if (!com.android.efix.d.c(new Object[0], this, f16044a, false, 7922).f1422a && !this.I) {
            this.I = true;
            this.D.y("has_pic_draw_end");
            O();
        }
    }

    public void x(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f16044a, false, 7924).f1422a && view != null && !this.K) {
            this.K = true;
            this.D.y("banner_bind_image");
            f.a(view, new f.a(this) { // from class: com.xunmeng.pinduoduo.goods.m.c

                /* renamed from: a  reason: collision with root package name */
                private final b f16045a;

                @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                public void b() {
                    this.f16045a.u();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16045a = this;
                }
            });
        }
    }

    public void y(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f16044a, false, 7926).f1422a || view == null) {
            return;
        }
        v();
        if (!this.L) {
            this.L = true;
            f.a(view, new f.a(this) { // from class: com.xunmeng.pinduoduo.goods.m.d

                /* renamed from: a  reason: collision with root package name */
                private final b f16046a;

                @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                public void b() {
                    this.f16046a.w();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16046a = this;
                }
            });
        }
    }

    public void z(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f16044a, false, 7927).f1422a && !this.F && !TextUtils.isEmpty(str)) {
            this.D.y(str);
        }
    }

    public b(Activity activity) {
        Object obj;
        this.C = new WeakReference<>(activity);
        this.D = g.d(activity);
        HashMap hashMap = new HashMap(16);
        this.E = hashMap;
        l.I(hashMap, "no_pic_v2", "1");
        if (com.xunmeng.pinduoduo.goods.a.b.b()) {
            obj = "1";
        } else {
            obj = "0";
        }
        l.I(hashMap, "data_parse_opt", obj);
        l.I(hashMap, "no_pic_opt", j.bS() ? "1" : "0");
    }

    public boolean c() {
        return this.F;
    }
}
