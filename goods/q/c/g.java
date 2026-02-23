package com.xunmeng.pinduoduo.goods.q.c;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.l.q;
import com.xunmeng.pinduoduo.util.x;
import java.util.concurrent.atomic.AtomicBoolean;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g implements q, com.xunmeng.pinduoduo.goods.o.b<com.xunmeng.pinduoduo.goods.o.a> {
    public static com.android.efix.a A;
    protected PopupWindow B;
    public Context C;
    public View D;
    public GoodsViewModel E;
    public View F;
    public boolean I = false;
    public AtomicBoolean J = new AtomicBoolean(false);
    protected boolean K = true;
    public long G = com.xunmeng.basiccomponent.titan.util.a.b(com.xunmeng.pinduoduo.apollo.a.l().y("goods.moments_delay_show_time", "100"), 100);
    public long H = com.xunmeng.basiccomponent.titan.util.a.b(com.xunmeng.pinduoduo.apollo.a.l().y("goods.moments_dismiss_time", "3000"), 3000);

    public void L(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, A, false, 21993).f1422a && x.a(this.C) && this.D != null) {
            GoodsViewModel fromContext = GoodsViewModel.fromContext(this.C);
            this.E = fromContext;
            if (fromContext == null || b() || this.I) {
                return;
            }
            View k = k(this.C);
            this.F = k;
            if (k == null) {
                return;
            }
            if (com.aimi.android.hybrid.j.a.a().checkFloatPermission(this.C) && this.K) {
                d(str);
            } else {
                e(str);
            }
        }
    }

    public int M(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, A, false, 22005);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return -((ScreenUtil.getDisplayWidth(this.C) - i) - ScreenUtil.dip2px(26.0f));
    }

    @Override // com.xunmeng.pinduoduo.goods.o.b
    /* renamed from: N */
    public void update(com.xunmeng.pinduoduo.goods.o.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, A, false, 22017).f1422a) {
            return;
        }
        if (this.I && 12 == aVar.f16111a) {
            m();
        }
        if (3 == aVar.f16111a || 4 == aVar.f16111a || 11 == aVar.f16111a) {
            Logger.logI("GoodsDetail.GoodsTip", "[Tip]" + aVar.f16111a, "0");
            this.J.set(true);
            m();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.l.q
    public void g() {
        this.I = false;
    }

    public View k(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, A, false, 22002);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (!x.a(context)) {
            return null;
        }
        return LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c07bf, (ViewGroup) null);
    }

    public int l(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, A, false, 22003);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return i + ScreenUtil.dip2px(42.0f);
    }

    public void m() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 22015).f1422a) {
            return;
        }
        this.I = false;
        if (com.aimi.android.hybrid.j.a.a().checkFloatPermission(this.C) && this.K) {
            f();
        } else {
            h();
        }
        this.J.set(false);
    }

    public g(Context context, View view) {
        this.C = context;
        this.D = view;
    }

    public void d(String str) {
    }

    public void e(String str) {
    }

    public void a() {
    }

    public boolean b() {
        return false;
    }

    public void c() {
    }

    public void f() {
    }

    public void h() {
    }
}
